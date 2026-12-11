/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.FolderZip
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.SyncAlt
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.i18n.LocalAppStrings
import com.example.i18n.LocalizedReleaseStrings
import com.example.i18n.ReleaseBadgeKind

/** Maps each release version to a vaguely flattering hero icon so patch notes feel celebratory. */
private fun heroIconForVersion(version: String): ImageVector = when (version) {
    "v2.0.1" -> Icons.Filled.AutoAwesome
    "v2.0.0" -> Icons.Filled.AutoAwesome
    "v1.9.0" -> Icons.Filled.Speed
    "v1.8.0" -> Icons.Filled.Code
    "v1.7" -> Icons.Filled.Spa
    "v1.6.1" -> Icons.Filled.FileUpload
    "v1.6" -> Icons.Filled.Tune
    "v1.5" -> Icons.Filled.Waves
    "v1.4" -> Icons.Filled.Storage
    "v1.3" -> Icons.Filled.CameraAlt
    "v1.2" -> Icons.Filled.AutoAwesome
    "v1.0" -> Icons.Filled.AutoAwesome
    "v0.9" -> Icons.Filled.Schedule
    "v0.8" -> Icons.Filled.Code
    else -> Icons.Filled.Eco
}

private val highlightIconsByVersion: Map<String, List<ImageVector>> = mapOf(
    "v2.0.1" to listOf(
        Icons.Filled.Tune,
        Icons.Filled.GridOn,
        Icons.Filled.PhotoLibrary,
        Icons.Filled.SyncAlt,
        Icons.Filled.Build
    ),
    "v2.0.0" to listOf(
        Icons.Filled.Language,
        Icons.Filled.Translate,
        Icons.Filled.Fingerprint,
        Icons.Filled.Palette,
        Icons.Filled.NotificationsActive,
        Icons.Filled.AutoAwesome
    ),
    "v1.9.0" to listOf(
        Icons.Filled.Edit,
        Icons.Filled.Storage,
        Icons.Filled.Timer,
        Icons.Filled.PhotoLibrary,
        Icons.Filled.AutoAwesome,
        Icons.Filled.Build
    ),
    "v1.8.0" to listOf(
        Icons.Filled.Storage,
        Icons.Filled.Spa,
        Icons.Filled.Code,
        Icons.Filled.Lock,
        Icons.Filled.Palette
    ),
    "v1.7" to listOf(
        Icons.Filled.FolderZip,
        Icons.Filled.TableChart,
        Icons.Filled.Spa,
        Icons.Filled.Eco,
        Icons.Filled.SyncAlt,
        Icons.Filled.Tune,
        Icons.Filled.Palette
    ),
    "v1.6.1" to listOf(
        Icons.Filled.FileUpload,
        Icons.Filled.TableChart,
        Icons.Filled.Description,
        Icons.Filled.Storage,
        Icons.Filled.PhotoLibrary,
        Icons.Filled.CheckCircle,
        Icons.Filled.History
    ),
    "v1.6" to listOf(
        Icons.Filled.Tune,
        Icons.Filled.Timer,
        Icons.Filled.NotificationsActive,
        Icons.Filled.Eco,
        Icons.Filled.WaterDrop,
        Icons.Filled.CheckCircle
    ),
    "v1.5" to listOf(
        Icons.Filled.Waves,
        Icons.Filled.Palette,
        Icons.Filled.CheckCircle,
        Icons.Filled.Timer,
        Icons.Filled.Alarm,
        Icons.Filled.WaterDrop
    ),
    "v1.4" to listOf(
        Icons.Filled.Timer,
        Icons.Filled.Storage,
        Icons.Filled.Build,
        Icons.Filled.NotificationsActive,
        Icons.Filled.CheckCircle,
        Icons.Filled.Eco,
        Icons.Filled.AutoAwesome,
        Icons.Filled.Schedule,
        Icons.Filled.Speed
    ),
    "v1.3" to listOf(
        Icons.Filled.Lock,
        Icons.Filled.Storage,
        Icons.Filled.CheckCircle,
        Icons.Filled.Palette,
        Icons.Filled.Eco,
        Icons.Filled.Speed,
        Icons.Filled.Code
    ),
    "v1.2" to listOf(
        Icons.Filled.Eco,
        Icons.Filled.Speed,
        Icons.Filled.CameraAlt,
        Icons.Filled.Schedule,
        Icons.Filled.Code,
        Icons.Filled.NotificationsActive
    ),
    "v1.0" to listOf(
        Icons.Filled.CameraAlt,
        Icons.Filled.Timer,
        Icons.Filled.GridOn,
        Icons.Filled.Eco
    ),
    "v0.9" to listOf(
        Icons.Filled.Eco,
        Icons.Filled.NotificationsActive
    ),
    "v0.8" to listOf(
        Icons.Filled.Eco,
        Icons.Filled.AutoAwesome
    )
)

/** Looks up the bullet icon for a highlight index, falling back to a leaf when we forgot to update the map. */
private fun highlightIconFor(version: String, index: Int): ImageVector {
    val icons = highlightIconsByVersion[version]
    return icons?.getOrNull(index) ?: Icons.Filled.Eco
}

/** Displays the localized release chronicle so users can verify what actually changed in this update. */
@Composable
fun ChangelogScreen(
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val releases = strings.changelog.releases

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("changelog_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Expressive Screen Header
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Eco,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = strings.changelog.screenTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = strings.changelog.screenSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Localized Release Cards
        items(releases, key = { it.version }) { release ->
            ExpressiveReleaseCard(release = release)
        }
    }
}

/** Card presenting one localized version release, its pill-shaped status badge, and bullet highlights. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExpressiveReleaseCard(release: LocalizedReleaseStrings) {
    val strings = LocalAppStrings.current
    val isCurrent = release.badgeKind == ReleaseBadgeKind.CURRENT
    val statusText = strings.releaseStatusLabel(release.badgeKind)

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Header Row: Version Pill + Status Pill + Date
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = heroIconForVersion(release.version),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Text(
                        text = release.version,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isCurrent) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = statusText,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isCurrent) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Text(
                    text = release.date,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = release.releaseTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Feature Highlight Rows
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                release.highlights.forEachIndexed { index, item ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = highlightIconFor(release.version, index),
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Architecture Footer
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = release.architecturalSummary,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/** Modal dialog wrapper hosting the full localized release history from inside Settings. */
@Composable
fun ChangelogDialog(
    onDismiss: () -> Unit
) {
    val strings = LocalAppStrings.current
    val releases = strings.changelog.releases

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.88f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f).padding(end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Eco,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = strings.changelog.dialogTitle,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.changelog.dialogSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = strings.common.close,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(releases, key = { it.version }) { release ->
                        ExpressiveReleaseCard(release = release)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onDismiss,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(strings.changelog.closeButton, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
