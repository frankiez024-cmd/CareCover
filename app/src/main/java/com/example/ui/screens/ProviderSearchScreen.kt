package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterAltOff
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.data.AgeGroupFilter
import com.example.data.LocationAnchor
import com.example.data.NetworkTier
import com.example.data.ProviderSearchResult
import com.example.data.ProviderType
import com.example.data.SeedData
import com.example.ui.CareCoverMainUiState
import com.example.ui.components.AccessibilityQuickBar
import com.example.ui.components.ProviderResultCard
import com.example.ui.components.providerTypeIcon
import com.example.ui.theme.LocalCareCoverColors
import com.example.ui.theme.TextScaleMode

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProviderSearchScreen(
    state: CareCoverMainUiState,
    onUpdateProviderQuery: (String) -> Unit,
    onUpdateLocationInput: (String) -> Unit,
    onApplyManualLocation: () -> Unit,
    onDetectCurrentLocation: () -> Unit,
    onSelectQuickLocation: (LocationAnchor) -> Unit,
    onSelectCarrier: (String?) -> Unit,
    onSelectTier: (NetworkTier) -> Unit,
    onSelectProviderType: (ProviderType) -> Unit,
    onSelectAgeGroup: (AgeGroupFilter) -> Unit,
    onToggleAcceptingOnly: () -> Unit,
    onToggleNoPreAuthOnly: () -> Unit,
    onClearFilters: () -> Unit,
    onOpenPlansTab: () -> Unit,
    onOpenProviderDetail: (String) -> Unit,
    onBookNewPatient: (ProviderSearchResult) -> Unit,
    onReadTopResults: () -> Unit,
    onReadSingleProvider: (ProviderSearchResult) -> Unit,
    onOpenVoiceSheet: () -> Unit,
    onSelectTextScale: (TextScaleMode) -> Unit,
    onToggleHighContrast: () -> Unit,
    onDismissSyncBanner: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val semantic = LocalCareCoverColors.current
    var showLocationRationale by remember { mutableStateOf(false) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            showLocationRationale = false
            onDetectCurrentLocation()
        } else {
            showLocationRationale = true
        }
    }

    val selectedPlan = state.allPlans.firstOrNull { it.id == state.preferences.selectedPlanId }

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
        ) {
            // 1. Always-visible Accessibility & Voice Quick Bar
            item(key = "quick_bar") {
                AccessibilityQuickBar(
                    textScaleMode = state.preferences.textScaleMode,
                    highContrast = state.preferences.highContrast,
                    offlineMode = state.preferences.offlineMode,
                    onSelectTextScale = onSelectTextScale,
                    onToggleHighContrast = onToggleHighContrast,
                    onOpenVoiceCommand = onOpenVoiceSheet
                )
            }

            // 2. Daily Insurance Sync Update Banner
            if (!state.filters.syncStatusBanner.isNullOrBlank()) {
                item(key = "sync_banner") {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        shape = MaterialTheme.shapes.medium,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Sync,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = state.filters.syncStatusBanner,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(
                                onClick = onDismissSyncBanner,
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Text("OK")
                            }
                        }
                    }
                }
            }

            // 3. Hero Banner with Custom Artwork
            item(key = "hero_banner") {
                Card(
                    shape = MaterialTheme.shapes.extraLarge,
                    border = BorderStroke(semantic.cardBorderWidth, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_coverage_hero),
                            contentDescription = stringResource(R.string.cd_hero_illustration),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .matchParentSize()
                                .clip(MaterialTheme.shapes.extraLarge)
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.86f),
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.94f)
                                        )
                                    )
                                )
                        )
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.hero_title),
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.semantics { heading() }
                            )
                            Text(
                                text = stringResource(R.string.hero_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.94f)
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.16f),
                                    contentColor = MaterialTheme.colorScheme.onPrimary,
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = if (state.preferences.offlineMode) {
                                            "Offline Directory Active"
                                        } else {
                                            "Synced ${state.preferences.lastDailySyncDate.ifBlank { "Today" }}"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                                Surface(
                                    onClick = onReadTopResults,
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    shape = MaterialTheme.shapes.small,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("hero_read_aloud_button")
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = stringResource(R.string.cd_read_aloud),
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            text = "Read Top Results",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Location Search Architecture Card (Current GPS + Manual City/ZIP)
            item(key = "location_card") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(semantic.cardBorderWidth, MaterialTheme.colorScheme.outlineVariant),
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocationOn,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Your Location (${state.locationAnchor.source.label})",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = state.locationAnchor.label,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = state.filters.locationInputText,
                            onValueChange = onUpdateLocationInput,
                            label = { Text("City or ZIP code") },
                            placeholder = { Text(stringResource(R.string.location_placeholder)) },
                            singleLine = true,
                            trailingIcon = {
                                if (state.filters.locationInputText.isNotEmpty()) {
                                    IconButton(onClick = { onUpdateLocationInput("") }) {
                                        Icon(
                                            imageVector = Icons.Filled.Clear,
                                            contentDescription = stringResource(R.string.cd_clear_search)
                                        )
                                    }
                                }
                            },
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { onApplyManualLocation() }),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("location_input_field")
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = onApplyManualLocation,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("location_apply_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Search,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Search Location")
                            }

                            OutlinedButton(
                                onClick = {
                                    val hasPerm = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (hasPerm) {
                                        onDetectCurrentLocation()
                                    } else {
                                        locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                                    }
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("use_gps_button")
                            ) {
                                if (state.filters.isLocating) {
                                    CircularProgressIndicator(
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(18.dp)
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Filled.GpsFixed,
                                        contentDescription = stringResource(R.string.cd_use_gps),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(Modifier.width(6.dp))
                                Text("Use My GPS")
                            }
                        }

                        if (showLocationRationale) {
                            Text(
                                text = stringResource(R.string.permission_location_rationale),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        state.filters.locationStatusMessage?.let { msg ->
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Quick city presets (also work 100% offline)
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(SeedData.offlineGazetteer, key = { it.label }) { anchor ->
                                val active = anchor.label == state.locationAnchor.label
                                FilterChip(
                                    selected = active,
                                    onClick = { onSelectQuickLocation(anchor) },
                                    label = { Text(anchor.label) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }
                }
            }

            // 5. Insurance Carrier, Specific Plan & Network Tier Selector Card
            item(key = "insurance_selector_card") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(semantic.cardBorderWidth, MaterialTheme.colorScheme.outlineVariant),
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.HealthAndSafety,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Insurance Plan & Network Tier",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            TextButton(
                                onClick = onOpenPlansTab,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("browse_all_plans_button")
                            ) {
                                Text("Browse All Plans")
                            }
                        }

                        // Active Plan Banner
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(
                                    text = when {
                                        selectedPlan != null -> "${selectedPlan.carrierName} — ${selectedPlan.planName}"
                                        !state.preferences.selectedCarrier.isNullOrBlank() ->
                                            "Carrier: ${state.preferences.selectedCarrier} (All Plans)"
                                        else -> "All Insurance Carriers & Plans"
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (selectedPlan != null) {
                                        "${selectedPlan.planType} • ${selectedPlan.networkTierLabel} • Primary ${selectedPlan.typicalPrimaryCopay}"
                                    } else {
                                        "Filter by carrier, specific plan, or network tier below."
                                    },
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        // Carrier quick chips
                        Text(
                            text = "Insurance Carrier",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            item {
                                FilterChip(
                                    selected = state.preferences.selectedCarrier.isNullOrBlank(),
                                    onClick = { onSelectCarrier(null) },
                                    label = { Text("All Carriers") },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                            items(state.carriers, key = { it }) { carrier ->
                                val selected = state.preferences.selectedCarrier.equals(carrier, ignoreCase = true)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectCarrier(if (selected) null else carrier) },
                                    label = { Text(carrier) },
                                    leadingIcon = if (selected) {
                                        { Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                                    } else null,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("carrier_chip_${carrier.lowercase().replace(" ", "_")}")
                                )
                            }
                        }

                        // Network Tier chips
                        Text(
                            text = "Specific Network Tier",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(NetworkTier.entries, key = { it.name }) { tier ->
                                val selected = state.preferences.selectedTier == tier
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectTier(tier) },
                                    label = { Text(tier.displayName) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("tier_chip_${tier.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }

            // 6. Keyword Search + Voice Mic + Provider Type Filters
            item(key = "provider_filters_section") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = state.filters.providerQuery,
                        onValueChange = onUpdateProviderQuery,
                        label = { Text("Search providers, specialties, or plans") },
                        placeholder = { Text(stringResource(R.string.search_providers_placeholder)) },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null)
                        },
                        trailingIcon = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (state.filters.providerQuery.isNotEmpty()) {
                                    IconButton(onClick = { onUpdateProviderQuery("") }) {
                                        Icon(
                                            imageVector = Icons.Filled.Clear,
                                            contentDescription = stringResource(R.string.cd_clear_search)
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = onOpenVoiceSheet,
                                    modifier = Modifier.testTag("search_voice_mic_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Mic,
                                        contentDescription = stringResource(R.string.cd_voice_command),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("provider_search_field")
                    )

                    Text(
                        text = "Filter by Provider Type",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(ProviderType.entries, key = { it.name }) { type ->
                            val selected = state.filters.selectedProviderType == type
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectProviderType(type) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = providerTypeIcon(type),
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                label = { Text(type.displayName) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("provider_type_chip_${type.name.lowercase()}")
                            )
                        }
                    }

                    Text(
                        text = "Care For (Age Group Eligibility)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(AgeGroupFilter.entries, key = { it.name }) { ageGroup ->
                            val selected = state.filters.selectedAgeGroup == ageGroup
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectAgeGroup(ageGroup) },
                                label = { Text(ageGroup.displayName) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("age_group_chip_${ageGroup.name.lowercase()}")
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        FilterChip(
                            selected = state.filters.acceptingNewPatientsOnly,
                            onClick = onToggleAcceptingOnly,
                            label = { Text("Accepting New Patients") },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("accepting_new_patients_chip")
                        )

                        FilterChip(
                            selected = state.filters.noPreAuthOnly,
                            onClick = onToggleNoPreAuthOnly,
                            label = { Text("No Pre-Auth Needed") },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("no_pre_auth_only_chip")
                        )

                        if (state.filters.providerQuery.isNotBlank() ||
                            state.filters.selectedProviderType != ProviderType.ALL ||
                            state.filters.selectedAgeGroup != AgeGroupFilter.ALL ||
                            !state.preferences.selectedPlanId.isNullOrBlank() ||
                            !state.preferences.selectedCarrier.isNullOrBlank() ||
                            state.preferences.selectedTier != NetworkTier.ALL ||
                            state.filters.noPreAuthOnly ||
                            state.filters.acceptingNewPatientsOnly
                        ) {
                            OutlinedButton(
                                onClick = onClearFilters,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("clear_all_filters_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.FilterAltOff,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Reset Filters")
                            }
                        }
                    }
                }
            }

            // 7. Results Header
            item(key = "results_header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (state.appointmentRequests.isNotEmpty()) {
                        Surface(
                            color = semantic.tier1Container,
                            contentColor = semantic.tier1Content,
                            shape = MaterialTheme.shapes.medium,
                            border = BorderStroke(1.dp, semantic.tier1Content),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(
                                    text = "${state.appointmentRequests.size} Saved New Patient Appointment Request(s)",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                val latest = state.appointmentRequests.first()
                                Text(
                                    text = "Latest: ${latest.providerName} (${latest.visitType} • ${latest.preferredWindow})",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${state.rankedProviders.size} Nearby Providers (Closest First)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.semantics { heading() }
                        )
                    }
                }
            }

            // 8. Empty State or Provider Results List
            if (state.rankedProviders.isEmpty()) {
                item(key = "empty_providers") {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(semantic.cardBorderWidth, MaterialTheme.colorScheme.outlineVariant),
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = stringResource(R.string.no_providers_title),
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = stringResource(R.string.no_providers_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(
                                onClick = onClearFilters,
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Text("Show All Nearby Providers")
                            }
                        }
                    }
                }
            } else {
                items(
                    items = state.rankedProviders,
                    key = { it.provider.id }
                ) { result ->
                    val hasSaved = state.appointmentRequests.any { it.providerId == result.provider.id }
                    ProviderResultCard(
                        result = result,
                        onClick = { onOpenProviderDetail(result.provider.id) },
                        onReadAloud = { onReadSingleProvider(result) },
                        onBookAppointment = { onBookNewPatient(result) },
                        hasSavedAppointment = hasSaved
                    )
                }
            }

            item { Spacer(Modifier.height(72.dp)) }
        }
    }
}
