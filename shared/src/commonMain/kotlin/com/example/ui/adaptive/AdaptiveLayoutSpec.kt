/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.adaptive

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/**
 * Width classification tiers aligned with Material 3 canonical adaptive breakpoints so the UI
 * upgrades itself from phone layout to multi-column/two-pane layouts without bothering the user
 * with a manual toggle in Settings.
 */
enum class AdaptiveWidthTier {
    COMPACT,
    MEDIUM,
    EXPANDED
}

/**
 * Physical foldable posture derived from real hardware folding features (or [FLAT] when running
 * on slabs, desktops, or fully unfolded displays with no separating crease).
 */
enum class FoldPosture {
    FLAT,
    BOOK_VERTICAL,
    TABLETOP_HORIZONTAL
}

/**
 * Immutable layout specification describing the active container width tier, fold posture, and
 * exact pane/hinge bounds in [Dp].
 *
 * Computed dynamically from container size (`BoxWithConstraints`) rather than static screen width,
 * which means split-screen, freeform desktop windows, and folding transitions all recalculate on
 * the fly instead of guessing what hardware the app thinks it owns.
 */
@Immutable
data class AdaptiveWindowSpec(
    val containerWidthDp: Dp = 400.dp,
    val containerHeightDp: Dp = 800.dp,
    val widthTier: AdaptiveWidthTier = AdaptiveWidthTier.COMPACT,
    val posture: FoldPosture = FoldPosture.FLAT,
    val isSeparatingHinge: Boolean = false,
    val hingeStartPaneDp: Dp = 0.dp,
    val hingeGapDp: Dp = 0.dp,
    val hingeEndPaneDp: Dp = 0.dp,
    val hingeTopPaneDp: Dp = 0.dp,
    val hingeBottomPaneDp: Dp = 0.dp
) {
    /** True on Medium (`>= 600dp`) and Expanded (`>= 840dp`) windows where single-column cards start looking stretched. */
    val isWideScreen: Boolean
        get() = widthTier != AdaptiveWidthTier.COMPACT

    /** True when Plants Fleet and Light Tracker should live side by side instead of playing tab ping-pong. */
    val showDualPaneFleetTracker: Boolean
        get() = widthTier == AdaptiveWidthTier.EXPANDED || posture == FoldPosture.BOOK_VERTICAL

    /** True when Settings groups have enough breathing room to split into two balanced columns. */
    val showTwoColumnSettings: Boolean
        get() = widthTier != AdaptiveWidthTier.COMPACT || posture == FoldPosture.BOOK_VERTICAL

    /** Number of milestone photo columns for the Photo Vault gallery across breakpoints. */
    val vaultGridColumns: Int
        get() = when {
            posture == FoldPosture.BOOK_VERTICAL -> 1 // End pane hosts a clean single/paired list beside the Start overview pane
            widthTier == AdaptiveWidthTier.EXPANDED -> 3
            widthTier == AdaptiveWidthTier.MEDIUM -> 2
            else -> 1
        }

    /** Number of cultivar columns on standalone Home (dual-pane keeps Fleet at 1 column beside Tracker). */
    val fleetGridColumns: Int
        get() = when {
            showDualPaneFleetTracker -> 1
            widthTier == AdaptiveWidthTier.MEDIUM -> 2
            else -> 1
        }

    /** Number of columns for the Language Selector grid on wider displays. */
    val languageGridColumns: Int
        get() = when {
            posture == FoldPosture.BOOK_VERTICAL -> 2
            widthTier == AdaptiveWidthTier.EXPANDED -> 3
            widthTier == AdaptiveWidthTier.MEDIUM -> 2
            else -> 1
        }
}

/**
 * Pure KMP helper that classifies width tier and computes hinge-safe pane metrics from raw
 * container dimensions and optional hinge bounds in container-local [Dp].
 *
 * Handles RTL Start/End flipping mathematically so Arabic/Persian/Hebrew/Urdu UIs put the Start
 * pane on the physical right of a vertical hinge instead of splitting cards backwards across hardware.
 */
fun computeAdaptiveWindowSpec(
    containerWidthDp: Dp,
    containerHeightDp: Dp,
    layoutDirection: LayoutDirection,
    verticalHingeLeftDp: Dp? = null,
    verticalHingeRightDp: Dp? = null,
    horizontalHingeTopDp: Dp? = null,
    horizontalHingeBottomDp: Dp? = null,
    isSeparatingHinge: Boolean = false
): AdaptiveWindowSpec {
    val widthTier = when {
        containerWidthDp >= 840.dp -> AdaptiveWidthTier.EXPANDED
        containerWidthDp >= 600.dp -> AdaptiveWidthTier.MEDIUM
        else -> AdaptiveWidthTier.COMPACT
    }

    // Check active vertical hinge (Book posture or dual-screen vertical hinge)
    if (verticalHingeLeftDp != null && verticalHingeRightDp != null) {
        val rawLeft = verticalHingeLeftDp.coerceIn(0.dp, containerWidthDp)
        val rawRight = verticalHingeRightDp.coerceIn(rawLeft, containerWidthDp)
        val rawGap = (rawRight - rawLeft).coerceAtLeast(0.dp)
        // Even zero-width seamless OLED folds deserve a safe gutter so buttons don't kiss the crease
        val effectiveGap = maxOf(rawGap, 24.dp)
        val extraHalf = (effectiveGap - rawGap) / 2f
        val leftPane = (rawLeft - extraHalf).coerceAtLeast(0.dp)
        val rightPane = (containerWidthDp - rawRight - extraHalf).coerceAtLeast(0.dp)

        if (leftPane >= 220.dp && rightPane >= 220.dp) {
            val isRtl = layoutDirection == LayoutDirection.Rtl
            return AdaptiveWindowSpec(
                containerWidthDp = containerWidthDp,
                containerHeightDp = containerHeightDp,
                widthTier = widthTier,
                posture = FoldPosture.BOOK_VERTICAL,
                isSeparatingHinge = isSeparatingHinge,
                hingeStartPaneDp = if (isRtl) rightPane else leftPane,
                hingeGapDp = effectiveGap,
                hingeEndPaneDp = if (isRtl) leftPane else rightPane
            )
        }
    }

    // Check active horizontal hinge (Tabletop posture)
    if (horizontalHingeTopDp != null && horizontalHingeBottomDp != null) {
        val rawTop = horizontalHingeTopDp.coerceIn(0.dp, containerHeightDp)
        val rawBottom = horizontalHingeBottomDp.coerceIn(rawTop, containerHeightDp)
        val rawGap = (rawBottom - rawTop).coerceAtLeast(0.dp)
        val effectiveGap = maxOf(rawGap, 20.dp)
        val extraHalf = (effectiveGap - rawGap) / 2f
        val topPane = (rawTop - extraHalf).coerceAtLeast(0.dp)
        val bottomPane = (containerHeightDp - rawBottom - extraHalf).coerceAtLeast(0.dp)

        if (topPane >= 180.dp && bottomPane >= 180.dp) {
            return AdaptiveWindowSpec(
                containerWidthDp = containerWidthDp,
                containerHeightDp = containerHeightDp,
                widthTier = widthTier,
                posture = FoldPosture.TABLETOP_HORIZONTAL,
                isSeparatingHinge = isSeparatingHinge,
                hingeGapDp = effectiveGap,
                hingeTopPaneDp = topPane,
                hingeBottomPaneDp = bottomPane
            )
        }
    }

    return AdaptiveWindowSpec(
        containerWidthDp = containerWidthDp,
        containerHeightDp = containerHeightDp,
        widthTier = widthTier,
        posture = FoldPosture.FLAT,
        isSeparatingHinge = false
    )
}

/**
 * Ambient provider delivering the current [AdaptiveWindowSpec] down the Compose tree.
 * Defaults to a safe phone-sized Compact profile for previews and standalone callers.
 */
val LocalAdaptiveWindowSpec = compositionLocalOf { AdaptiveWindowSpec() }

/**
 * Wraps child content inside a pure KMP container-aware [BoxWithConstraints] scope for multiplatform
 * targets (Desktop, iOS, or unit previews) where hardware hinge sensors aren't attached.
 */
@Composable
fun ProvideStaticAdaptiveWindowSpec(
    maxWidth: Dp,
    maxHeight: Dp,
    layoutDirection: LayoutDirection,
    content: @Composable () -> Unit
) {
    val spec = computeAdaptiveWindowSpec(
        containerWidthDp = maxWidth,
        containerHeightDp = maxHeight,
        layoutDirection = layoutDirection
    )
    androidx.compose.runtime.CompositionLocalProvider(LocalAdaptiveWindowSpec provides spec) {
        content()
    }
}
