/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CareActionType
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.fmt
import com.example.i18n.formatNativeDecimal

/**
 * Material 3 dialog for logging agronomic maintenance events with exact measurements (mL, pH,
 * EC/PPM) so "I swear I watered it yesterday" stops being an empirical guess.
 */
@Composable
fun AddCareLogDialog(
    plantName: String,
    onDismiss: () -> Unit,
    onSave: (
        actionType: CareActionType,
        waterMl: Int?,
        ph: Double?,
        fertName: String?,
        fertDose: String?,
        ecPpm: Int?,
        notes: String
    ) -> Unit
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current

    var selectedAction by remember { mutableStateOf(CareActionType.WATER) }
    var waterAmountInput by remember { mutableStateOf("1000") }
    var phInput by remember(activeLanguage) { mutableStateOf(formatNativeDecimal(6.4, 1, activeLanguage)) }
    var fertNameInput by remember { mutableStateOf("BioBizz Bloom") }
    var fertDoseInput by remember(activeLanguage, strings) {
        mutableStateOf("${formatNativeDecimal(2.5, 1, activeLanguage)} ${strings.common.mlUnit}/${strings.common.litersUnit}")
    }
    var ecPpmInput by remember { mutableStateOf("750") }
    var notesInput by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        title = {
            Text(
                text = strings.tracker.logCultivationCareTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = fmt(strings.tracker.careActionForFormat, plantName),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold
                )

                // Action chips with fully rounded CircleShape
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    CareActionType.entries.take(3).forEach { action ->
                        FilterChip(
                            selected = selectedAction == action,
                            onClick = { selectedAction = action },
                            shape = CircleShape,
                            label = {
                                Text(
                                    strings.careActionDisplayName(action),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    CareActionType.entries.drop(3).forEach { action ->
                        FilterChip(
                            selected = selectedAction == action,
                            onClick = { selectedAction = action },
                            shape = CircleShape,
                            label = {
                                Text(
                                    strings.careActionDisplayName(action),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }

                when (selectedAction) {
                    CareActionType.WATER -> {
                        OutlinedTextField(
                            value = waterAmountInput,
                            onValueChange = { waterAmountInput = it },
                            label = { Text(strings.tracker.waterVolumeLabel) },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_water_ml")
                        )
                        OutlinedTextField(
                            value = phInput,
                            onValueChange = { phInput = it },
                            label = { Text(strings.tracker.waterPhLabel) },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_water_ph")
                        )
                    }
                    CareActionType.FERTILIZE -> {
                        OutlinedTextField(
                            value = fertNameInput,
                            onValueChange = { fertNameInput = it },
                            label = { Text(strings.tracker.fertilizerFormulaLabel) },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_fert_name")
                        )
                        OutlinedTextField(
                            value = fertDoseInput,
                            onValueChange = { fertDoseInput = it },
                            label = { Text(strings.tracker.dosageLabel) },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_fert_dose")
                        )
                        OutlinedTextField(
                            value = ecPpmInput,
                            onValueChange = { ecPpmInput = it },
                            label = { Text(strings.tracker.ecPpmLabel) },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_fert_ec")
                        )
                    }
                    else -> {}
                }

                OutlinedTextField(
                    value = notesInput,
                    onValueChange = { notesInput = it },
                    label = { Text(strings.tracker.observationNotesLabel) },
                    minLines = 2,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_care_notes")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val water = waterAmountInput.trim().toIntOrNull()
                    val ph = phInput.trim().replace(',', '.').toDoubleOrNull()
                    val ec = ecPpmInput.trim().toIntOrNull()
                    onSave(
                        selectedAction,
                        if (selectedAction == CareActionType.WATER) water else null,
                        if (selectedAction == CareActionType.WATER) ph else null,
                        if (selectedAction == CareActionType.FERTILIZE) fertNameInput else null,
                        if (selectedAction == CareActionType.FERTILIZE) fertDoseInput else null,
                        if (selectedAction == CareActionType.FERTILIZE) ec else null,
                        notesInput
                    )
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                shape = CircleShape,
                modifier = Modifier.testTag("btn_save_care_log")
            ) {
                Text(strings.tracker.saveLog, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                shape = CircleShape
            ) {
                Text(strings.common.cancel)
            }
        }
    )
}
