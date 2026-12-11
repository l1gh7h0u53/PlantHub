/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
@file:Suppress("UnusedBoxWithConstraintsScope")

package com.example.ui.adaptive

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import androidx.window.layout.WindowLayoutInfo

/**
 * Observes Jetpack WindowManager's real hardware [FoldingFeature] stream alongside live
 * [BoxWithConstraints] container bounds, then publishes an up-to-date [AdaptiveWindowSpec] via
 * [LocalAdaptiveWindowSpec].
 *
 * Because folding state, multi-window splits, and freeform desktop resizing all mutate window
 * geometry without asking permission, this provider sits at the root shell and ensures every
 * downstream screen adapts automatically with zero manual user switches.
 */
@Composable
fun ProvideAndroidAdaptiveWindowSpec(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }
    val density = LocalDensity.current
    val layoutDirection = LocalLayoutDirection.current

    val windowLayoutInfo by produceState<WindowLayoutInfo?>(initialValue = null, key1 = activity) {
        if (activity != null) {
            WindowInfoTracker.getOrCreate(activity)
                .windowLayoutInfo(activity)
                .collect { info -> value = info }
        }
    }

    var containerBoundsInWindow by remember { mutableStateOf<Rect?>(null) }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { coords ->
                val bounds = coords.boundsInWindow()
                if (containerBoundsInWindow != bounds) {
                    containerBoundsInWindow = bounds
                }
            }
    ) {
        val activeFold = remember(windowLayoutInfo) {
            windowLayoutInfo?.displayFeatures
                ?.filterIsInstance<FoldingFeature>()
                ?.firstOrNull { feature ->
                    feature.state == FoldingFeature.State.HALF_OPENED || feature.isSeparating
                }
        }

        val containerRect = containerBoundsInWindow
        var vLeftDp: Dp? = null
        var vRightDp: Dp? = null
        var hTopDp: Dp? = null
        var hBottomDp: Dp? = null

        if (activeFold != null && containerRect != null && containerRect.width > 0f && containerRect.height > 0f) {
            val fBounds = activeFold.bounds
            when (activeFold.orientation) {
                FoldingFeature.Orientation.VERTICAL -> {
                    if (fBounds.left >= containerRect.left && fBounds.right <= containerRect.right) {
                        with(density) {
                            vLeftDp = (fBounds.left - containerRect.left).toDp()
                            vRightDp = (fBounds.right - containerRect.left).toDp()
                        }
                    }
                }
                FoldingFeature.Orientation.HORIZONTAL -> {
                    if (fBounds.top >= containerRect.top && fBounds.bottom <= containerRect.bottom) {
                        with(density) {
                            hTopDp = (fBounds.top - containerRect.top).toDp()
                            hBottomDp = (fBounds.bottom - containerRect.top).toDp()
                        }
                    }
                }
            }
        }

        val adaptiveSpec = remember(
            maxWidth,
            maxHeight,
            layoutDirection,
            vLeftDp,
            vRightDp,
            hTopDp,
            hBottomDp,
            activeFold?.isSeparating
        ) {
            computeAdaptiveWindowSpec(
                containerWidthDp = maxWidth,
                containerHeightDp = maxHeight,
                layoutDirection = layoutDirection,
                verticalHingeLeftDp = vLeftDp,
                verticalHingeRightDp = vRightDp,
                horizontalHingeTopDp = hTopDp,
                horizontalHingeBottomDp = hBottomDp,
                isSeparatingHinge = activeFold?.isSeparating == true
            )
        }

        CompositionLocalProvider(LocalAdaptiveWindowSpec provides adaptiveSpec) {
            Box(modifier = Modifier.fillMaxSize()) {
                content()
            }
        }
    }
}

/**
 * Unwraps nested [ContextWrapper] layers until the hosting [Activity] surfaces, returning null
 * cleanly inside Compose previews or non-Activity contexts.
 */
private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
