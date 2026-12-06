/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.ui.theme.LocalAccessibilitySuite

/**
 * Immutable descriptor for one option inside [M3ConnectedButtonGroup].
 *
 * Apparently a plain Pair<T, String> wasn't enterprise enough, so we wrapped value, label,
 * optional vector icon, and an automated UI testTag into a tidy data class that nobody can misuse.
 */
data class ConnectedButtonItem<T>(
    val value: T,
    val label: String,
    val icon: ImageVector? = null,
    val testTag: String? = null
)

/**
 * Barrier-free full-pill Material 3 Expressive segmented control modeled after [FloatingBottomBar].
 *
 * Renders selectable [CircleShape] pills directly in a clean [Row] with no outer capsule border
 * box so Settings cards avoid double-nested outlines. The active selection pops forward with the same
 * bouncy spring physics (`Spring.DampingRatioMediumBouncy`) and non-bouncy container/ink color morph
 * (`primaryContainer` / `onPrimaryContainer`) as the bottom floating navigation bar.
 *
 * Also honors [LocalAccessibilitySuite] high-contrast and color-correction states with a crisp
 * primary selection outline, while respecting minimum 48dp interactive touch targets.
 */
@Composable
fun <T> M3ConnectedButtonGroup(
    items: List<ConnectedButtonItem<T>>,
    selectedValue: T,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            ConnectedButtonSegment(
                item = item,
                isSelected = item.value == selectedValue,
                onClick = { onItemSelected(item.value) }
            )
        }
    }
}

/**
 * Individual selectable pill inside [M3ConnectedButtonGroup].
 *
 * Uses spring-driven scale bounce on press/selection and [CircleShape] clipping so corners stay
 * 100% rounded at all times rather than awkwardly squaring off when selected.
 */
@Composable
private fun <T> RowScope.ConnectedButtonSegment(
    item: ConnectedButtonItem<T>,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val a11y = LocalAccessibilitySuite.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Spatial spring for tactile pop: mirrors FloatingBottomBar without overflowing horizontal neighbors
    val bounceScale by animateFloatAsState(
        targetValue = when {
            isPressed -> 0.96f
            isSelected -> 1.05f
            else -> 1.0f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "m3_pill_bounce"
    )

    // Effects spring for smooth color transitions without overshoot artifacts
    val containerColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            Color.Transparent
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "m3_pill_container_color"
    )

    val contentColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "m3_pill_content_color"
    )

    val segmentModifier = Modifier
        .weight(1f)
        .zIndex(if (isSelected) 1f else 0f)
        .minimumInteractiveComponentSize()
        .heightIn(min = 40.dp)
        .scale(bounceScale)
        .clip(CircleShape)
        .background(containerColor)
        .then(
            if (isSelected && (a11y.state.highContrastText || a11y.isColorCorrectionActive)) {
                Modifier.border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
            } else {
                Modifier
            }
        )
        .clickable(
            interactionSource = interactionSource,
            indication = ripple(
                bounded = true,
                color = MaterialTheme.colorScheme.primary
            ),
            role = Role.RadioButton,
            onClick = onClick
        )
        .semantics {
            selected = isSelected
        }
        .then(if (item.testTag != null) Modifier.testTag(item.testTag) else Modifier)

    Box(
        modifier = segmentModifier,
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (item.icon != null) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(16.dp)
                )
                Box(modifier = Modifier.size(5.dp))
            }
            Text(
                text = item.label,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
