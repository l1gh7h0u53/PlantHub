/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Plant
import com.example.i18n.LocalAppStrings
import com.example.i18n.fmt
import com.example.ui.theme.LocalAccessibilitySuite

/**
 * One-tap ModalBottomSheet offering quick watering, misting, and feeding shortcuts alongside
 * the full custom log modal — because typing out "250 mL" by hand gets old after week two.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickCareBottomSheet(
    plant: Plant,
    onDismiss: () -> Unit,
    onWaterClick: (Int) -> Unit,
    onMistClick: () -> Unit,
    onFertilizeClick: () -> Unit,
    onOpenCustomDialog: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val a11y = LocalAccessibilitySuite.current
    val strings = LocalAppStrings.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.testTag("quick_care_bottom_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = strings.tracker.careOptionsTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = fmt(strings.tracker.careOptionsSubtitleFormat, plant.name),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = strings.common.close,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Grid Tiles
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // Row 1: Water 250mL & Water 500mL
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CareTile(
                        icon = Icons.Filled.WaterDrop,
                        iconTint = a11y.waterAccent,
                        iconBg = a11y.waterBg,
                        title = strings.tracker.water250Title,
                        subtitle = strings.tracker.water250Subtitle,
                        onClick = {
                            onWaterClick(250)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    )

                    CareTile(
                        icon = Icons.Filled.WaterDrop,
                        iconTint = a11y.waterAccent,
                        iconBg = a11y.waterBg,
                        title = strings.tracker.water500Title,
                        subtitle = strings.tracker.water500Subtitle,
                        onClick = {
                            onWaterClick(500)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                // Row 2: Foliar Mist & NPK Feed
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CareTile(
                        icon = Icons.Filled.Waves,
                        iconTint = a11y.mistAccent,
                        iconBg = a11y.mistBg,
                        title = strings.tracker.foliarMist,
                        subtitle = strings.tracker.mistSubtitle,
                        onClick = {
                            onMistClick()
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    )

                    CareTile(
                        icon = Icons.Filled.Science,
                        iconTint = a11y.fertilizeAccent,
                        iconBg = a11y.fertilizeBg,
                        title = strings.tracker.feedNpk,
                        subtitle = strings.tracker.feedSubtitle,
                        onClick = {
                            onFertilizeClick()
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                // Custom Detailed Log Button Tile with fully rounded pill shape
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(26.dp))
                        .clickable {
                            onDismiss()
                            onOpenCustomDialog()
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = strings.tracker.detailedCareTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = strings.tracker.detailedCareSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Reusable tactile quick-action tile inside [QuickCareBottomSheet] with A11y-safe borders. */
@Composable
private fun CareTile(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilitySuite.current
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .semantics(mergeDescendants = true) {
                contentDescription = "$title. $subtitle"
            }
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = iconBg,
                border = if (a11y.useNonColorPatterns || a11y.state.highContrastText) {
                    androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, iconTint.copy(alpha = 0.7f))
                } else null,
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
