/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.Plant
import com.example.i18n.LocalAppStrings
import com.example.ui.adaptive.FoldPosture
import com.example.ui.adaptive.LocalAdaptiveWindowSpec
import com.example.ui.viewmodel.PlantViewModel

/**
 * Automatic side-by-side Fleet + Light Tracker workspace activated on Expanded displays
 * (`>= 840dp`) and Book-posture foldables without requiring any manual toggle.
 *
 * Keeps [HomeScreen] anchored on the Start pane and [PlantDetailScreen] synced live on the End
 * pane—separated by the exact physical hinge width when running across a vertical fold so zero
 * cultivar cards or photoperiod gauges ever land in no-man's-land.
 */
@Composable
fun AdaptiveFleetTrackerWorkspace(
    viewModel: PlantViewModel,
    plants: List<Plant>,
    selectedPlant: Plant?,
    modifier: Modifier = Modifier
) {
    val adaptiveSpec = LocalAdaptiveWindowSpec.current
    val strings = LocalAppStrings.current
    val isBookHinge = adaptiveSpec.posture == FoldPosture.BOOK_VERTICAL
    val activePlant = selectedPlant ?: plants.firstOrNull()

    Row(
        modifier = modifier
            .fillMaxSize()
            .testTag("adaptive_fleet_tracker_workspace")
    ) {
        // Start Pane: Plants Fleet + Quick Care + Add Cultivar CTA
        Box(
            modifier = (if (isBookHinge) {
                Modifier.width(adaptiveSpec.hingeStartPaneDp)
            } else {
                Modifier.weight(0.42f)
            }).fillMaxHeight()
        ) {
            HomeScreen(
                viewModel = viewModel,
                plants = plants,
                selectedPlantId = activePlant?.id,
                isDualPaneMode = true,
                onSelectPlant = { plant ->
                    viewModel.selectPlant(plant.id)
                }
            )
        }

        // Physical hinge gutter (in Book posture) or subtle M3 divider (on flat tablets)
        if (isBookHinge) {
            Box(
                modifier = Modifier
                    .width(adaptiveSpec.hingeGapDp)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                if (!adaptiveSpec.isSeparatingHinge) {
                    VerticalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f),
                        modifier = Modifier.padding(vertical = 24.dp)
                    )
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .width(12.dp)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                VerticalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f),
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            }
        }

        // End Pane: Live Light Tracker & Care Timeline synced to activePlant
        Box(
            modifier = (if (isBookHinge) {
                Modifier.width(adaptiveSpec.hingeEndPaneDp)
            } else {
                Modifier.weight(0.58f)
            }).fillMaxHeight()
        ) {
            if (activePlant == null) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(28.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.size(56.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.DateRange,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Text(
                                text = strings.tracker.noCultivarSelected,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = strings.tracker.noCultivarHint,
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                PlantDetailScreen(
                    viewModel = viewModel,
                    plants = plants,
                    selectedPlant = activePlant,
                    isDualPaneMode = true
                )
            }
        }
    }
}
