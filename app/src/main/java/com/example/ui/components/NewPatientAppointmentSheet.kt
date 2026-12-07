package com.example.ui.components

import android.content.Intent
import android.net.Uri
import android.provider.CalendarContract
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AgeGroupFilter
import com.example.data.AppointmentRequestEntity
import com.example.data.PreAuthStatus
import com.example.data.ProviderSearchResult
import com.example.data.ProviderType
import com.example.ui.theme.LocalCareCoverColors

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NewPatientAppointmentSheet(
    result: ProviderSearchResult,
    activeAgeFilter: AgeGroupFilter,
    existingRequest: AppointmentRequestEntity?,
    onSaveRequest: (ageGroup: String, visitType: String, preferredWindow: String, notes: String) -> AppointmentRequestEntity,
    onCancelRequest: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val semantic = LocalCareCoverColors.current
    val provider = result.provider
    val providerType = ProviderType.fromKey(provider.providerType)

    val ageOptions = remember(provider.ageGroupsServed) {
        buildList {
            if (AgeGroupFilter.CHILDREN.matches(provider.ageGroupsServed)) add("Children & Youth")
            if (AgeGroupFilter.ADULTS.matches(provider.ageGroupsServed)) add("Adults")
            if (AgeGroupFilter.SENIORS.matches(provider.ageGroupsServed)) add("Seniors (65+)")
            if (isEmpty()) add("Adults")
        }
    }

    val defaultAge = remember(activeAgeFilter, ageOptions) {
        when (activeAgeFilter) {
            AgeGroupFilter.CHILDREN -> ageOptions.firstOrNull { it.contains("Children") }
            AgeGroupFilter.ADULTS -> ageOptions.firstOrNull { it.contains("Adult") }
            AgeGroupFilter.SENIORS -> ageOptions.firstOrNull { it.contains("Senior") }
            AgeGroupFilter.ALL -> null
        } ?: ageOptions.first()
    }

    val visitOptions = remember(providerType) {
        when (providerType) {
            ProviderType.DENTAL -> listOf("New Patient Cleaning & Exam", "Pediatric Dental Checkup", "Toothache / Urgent Dental", "Denture / Senior Restorative")
            ProviderType.VISION -> listOf("Comprehensive Eye Exam", "Glasses / Contact Fitting", "Low-Vision & Senior Exam", "Diabetic / Medical Eye Check")
            ProviderType.MENTAL_HEALTH -> listOf("New Patient Therapy Intake", "Psychiatry Evaluation", "Telehealth Counseling Intake")
            ProviderType.URGENT_CARE -> listOf("Same-Day Walk-In Slot", "Illness / Injury Urgent Visit")
            ProviderType.PHARMACY -> listOf("Walk-In MinuteClinic Visit", "Vaccine / Immunization Slot")
            else -> listOf("New Patient Wellness Exam", "Primary Care Establish Care", "Specialist Consultation")
        }
    }

    val timeWindows = listOf(
        "Next Available",
        "Morning (8 AM – 12 PM)",
        "Afternoon (12 PM – 5 PM)",
        "Weekend / Evening"
    )

    var selectedAge by remember(provider.id) { mutableStateOf(existingRequest?.ageGroup ?: defaultAge) }
    var selectedVisit by remember(provider.id) { mutableStateOf(existingRequest?.visitType ?: visitOptions.first()) }
    var selectedWindow by remember(provider.id) { mutableStateOf(existingRequest?.preferredWindow ?: timeWindows.first()) }
    var notes by remember(provider.id) { mutableStateOf(existingRequest?.patientNotes ?: "") }
    var savedRequest by remember(provider.id, existingRequest) { mutableStateOf(existingRequest) }

    fun openBookingLink() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(provider.resolvedBookingUrl()))
        runCatching { context.startActivity(intent) }
    }

    fun dialClinic() {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${provider.phone}"))
        runCatching { context.startActivity(intent) }
    }

    fun addCalendarReminder(req: AppointmentRequestEntity?) {
        val calIntent = Intent(Intent.ACTION_INSERT).apply {
            data = CalendarContract.Events.CONTENT_URI
            putExtra(CalendarContract.Events.TITLE, "New Patient Appt: ${provider.name}")
            putExtra(
                CalendarContract.Events.EVENT_LOCATION,
                "${provider.address}, ${provider.city}, ${provider.state} ${provider.zipCode}"
            )
            val desc = buildString {
                append("Visit: ${req?.visitType ?: selectedVisit}\n")
                append("Patient: ${req?.ageGroup ?: selectedAge}\n")
                append("Preferred Time: ${req?.preferredWindow ?: selectedWindow}\n")
                append("Insurance: ${req?.planName ?: (result.matchedPlan?.planName ?: "Verify at check-in")}\n")
                append("Phone: ${provider.phone}")
            }
            putExtra(CalendarContract.Events.DESCRIPTION, desc)
        }
        runCatching { context.startActivity(calIntent) }
    }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Text(
                text = "New Patient Appointment",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(semantic.cardBorderWidth, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(14.dp)
                ) {
                    Text(
                        text = provider.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${provider.specialty} • Serves: ${provider.ageGroupsServed}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    result.matchedCoverage?.let { cov ->
                        val preAuth = PreAuthStatus.fromKey(cov.preAuthStatus)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            PreAuthBadge(status = preAuth)
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                shape = MaterialTheme.shapes.small
                            ) {
                                Text(
                                    text = result.matchedPlan?.planName ?: "In-Network",
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                        Text(
                            text = cov.preAuthNotes,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Quick direct booking link & phone bar
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = ::openBookingLink,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("sheet_booking_link_button")
                ) {
                    Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Online Booking Link")
                }

                OutlinedButton(
                    onClick = ::dialClinic,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("sheet_call_clinic_button")
                ) {
                    Icon(Icons.Filled.Phone, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Call ${provider.phone}")
                }
            }

            if (savedRequest != null) {
                val activeReq = savedRequest!!
                Surface(
                    color = semantic.tier1Container,
                    contentColor = semantic.tier1Content,
                    shape = MaterialTheme.shapes.medium,
                    border = BorderStroke(1.5.dp, semantic.tier1Content),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("appointment_saved_confirmation")
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "New Patient Request Saved",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "${activeReq.visitType} • ${activeReq.ageGroup}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Preferred: ${activeReq.preferredWindow} • Plan: ${activeReq.planName}",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = "Use Online Booking Link or Call Scheduling above to lock in your exact date, or add a calendar reminder below.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Button(
                                onClick = { addCalendarReminder(activeReq) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("sheet_add_calendar_button")
                            ) {
                                Icon(Icons.Filled.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Add to Calendar")
                            }
                            TextButton(
                                onClick = {
                                    onCancelRequest(activeReq.id)
                                    savedRequest = null
                                },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Text("Remove Request")
                            }
                        }
                    }
                }
            } else {
                Text(
                    text = "Patient Age Group",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ageOptions.forEach { age ->
                        FilterChip(
                            selected = selectedAge == age,
                            onClick = { selectedAge = age },
                            label = { Text(age) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }

                Text(
                    text = "Appointment Type",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    visitOptions.forEach { visit ->
                        FilterChip(
                            selected = selectedVisit == visit,
                            onClick = { selectedVisit = visit },
                            label = { Text(visit) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }

                Text(
                    text = "Preferred Time Window",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    timeWindows.forEach { win ->
                        FilterChip(
                            selected = selectedWindow == win,
                            onClick = { selectedWindow = win },
                            label = { Text(win) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Optional notes (interpreter, doctor preference, symptoms)") },
                    maxLines = 2,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("appointment_notes_field")
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            savedRequest = onSaveRequest(selectedAge, selectedVisit, selectedWindow, notes)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("save_new_patient_request_button")
                    ) {
                        Text("Save New Patient Request")
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}
