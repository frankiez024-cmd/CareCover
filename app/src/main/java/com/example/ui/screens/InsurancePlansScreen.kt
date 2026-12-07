package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AgeGroupFilter
import com.example.data.InsurancePlanEntity
import com.example.data.NetworkTier
import com.example.ui.CareCoverMainUiState
import com.example.ui.components.TierBadge
import com.example.ui.theme.LocalCareCoverColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InsurancePlansScreen(
    state: CareCoverMainUiState,
    onUpdatePlanQuery: (String) -> Unit,
    onSelectPlan: (InsurancePlanEntity?) -> Unit,
    onSelectTierFilter: (NetworkTier) -> Unit,
    onFindProvidersWithPlan: (InsurancePlanEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val semantic = LocalCareCoverColors.current
    var selectedCarrierTab by remember { mutableStateOf<String?>(null) }
    var selectedAgeFilter by remember { mutableStateOf(AgeGroupFilter.ALL) }

    val displayedPlans = remember(
        state.filteredPlans,
        selectedCarrierTab,
        selectedAgeFilter,
        state.preferences.selectedTier
    ) {
        state.filteredPlans.filter { plan ->
            val carrierOk = selectedCarrierTab == null || plan.carrierName == selectedCarrierTab
            val tierOk = state.preferences.selectedTier == NetworkTier.ALL ||
                plan.networkTier == state.preferences.selectedTier.name
            val ageOk = selectedAgeFilter.matches(plan.ageGroupEligibility)
            carrierOk && tierOk && ageOk
        }
    }

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
        ) {
            item(key = "plans_header") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Insurance Plans & Network Tiers",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.semantics { heading() }
                    )
                    Text(
                        text = "Search all ${state.allPlans.size} medical insurance plans and network tiers offline or online. Select a plan to filter nearby providers.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "plans_search_field") {
                OutlinedTextField(
                    value = state.filters.planSearchQuery,
                    onValueChange = onUpdatePlanQuery,
                    label = { Text("Search plans, carriers, codes, or tiers") },
                    placeholder = { Text(stringResource(R.string.search_plans_placeholder)) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (state.filters.planSearchQuery.isNotEmpty()) {
                            IconButton(onClick = { onUpdatePlanQuery("") }) {
                                Icon(
                                    imageVector = Icons.Filled.Clear,
                                    contentDescription = stringResource(R.string.cd_clear_search)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("plan_directory_search_field")
                )
            }

            item(key = "plans_carrier_chips") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCarrierTab == null,
                            onClick = { selectedCarrierTab = null },
                            label = { Text("All Carriers") },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                    items(state.carriers, key = { it }) { carrier ->
                        FilterChip(
                            selected = selectedCarrierTab == carrier,
                            onClick = { selectedCarrierTab = if (selectedCarrierTab == carrier) null else carrier },
                            label = { Text(carrier) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }
            }

            item(key = "plans_tier_chips") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(NetworkTier.entries, key = { it.name }) { tier ->
                        FilterChip(
                            selected = state.preferences.selectedTier == tier,
                            onClick = { onSelectTierFilter(tier) },
                            label = { Text(tier.displayName) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }
            }

            item(key = "plans_age_chips") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(AgeGroupFilter.entries, key = { it.name }) { ageGroup ->
                        FilterChip(
                            selected = selectedAgeFilter == ageGroup,
                            onClick = { selectedAgeFilter = ageGroup },
                            label = { Text(ageGroup.displayName) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("plan_age_chip_${ageGroup.name.lowercase()}")
                        )
                    }
                }
            }

            if (displayedPlans.isEmpty()) {
                item(key = "plans_empty") {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(semantic.cardBorderWidth, MaterialTheme.colorScheme.outlineVariant),
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.no_plans_title),
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = stringResource(R.string.no_plans_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = {
                                    onUpdatePlanQuery("")
                                    selectedCarrierTab = null
                                    selectedAgeFilter = AgeGroupFilter.ALL
                                    onSelectTierFilter(NetworkTier.ALL)
                                },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Text("Show All Plans")
                            }
                        }
                    }
                }
            } else {
                items(displayedPlans, key = { it.id }) { plan ->
                    val isSelected = state.preferences.selectedPlanId == plan.id
                    val tier = NetworkTier.fromKey(plan.networkTier)
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else semantic.cardBorderWidth,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("plan_card_${plan.id}")
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.padding(16.dp)
                        ) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                TierBadge(tier = tier)
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = "${plan.planType} • ${plan.metalLevel}",
                                        style = MaterialTheme.typography.labelMedium,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    contentColor = MaterialTheme.colorScheme.onSurface,
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = plan.planCode,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.People,
                                            contentDescription = null,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(Modifier.width(5.dp))
                                        Text(
                                            text = plan.ageGroupEligibility,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = plan.carrierName,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = plan.planName,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = plan.networkTierLabel,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = MaterialTheme.shapes.medium,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.padding(12.dp)
                                ) {
                                    Text(
                                        text = "Primary Care: ${plan.typicalPrimaryCopay}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "Urgent Care: ${plan.typicalUrgentCopay} • Deductible: ${plan.deductibleSummary}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = plan.notes,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Phone,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Member Support: ${plan.memberSupportPhone}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { onFindProvidersWithPlan(plan) },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("find_providers_plan_${plan.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.VerifiedUser,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text("Find Local Providers")
                                }

                                if (isSelected) {
                                    OutlinedButton(
                                        onClick = { onSelectPlan(null) },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text("Active Plan (Clear)")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(72.dp)) }
        }
    }
}
