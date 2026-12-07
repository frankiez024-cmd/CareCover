package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.ProviderSearchResult
import com.example.ui.CareCoverViewModel
import com.example.ui.components.NewPatientAppointmentSheet
import com.example.ui.components.VoiceCommandSheet
import com.example.ui.screens.AccessibilityAndVoiceScreen
import com.example.ui.screens.InsurancePlansScreen
import com.example.ui.screens.OfflineAndUpdatesScreen
import com.example.ui.screens.ProviderDetailScreen
import com.example.ui.screens.ProviderSearchScreen
import com.example.ui.theme.CareCoverTheme

const val ROUTE_PROVIDERS = "providers"
const val ROUTE_PLANS = "plans"
const val ROUTE_OFFLINE = "offline"
const val ROUTE_ACCESSIBILITY = "accessibility"
const val ROUTE_PROVIDER_DETAIL = "provider_detail/{providerId}"

data class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: CareCoverViewModel = viewModel()
            CareCoverAppRoot(viewModel = viewModel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CareCoverAppRoot(viewModel: CareCoverViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_PROVIDERS
    var showVoiceSheet by remember { mutableStateOf(false) }
    var appointmentTarget by remember { mutableStateOf<ProviderSearchResult?>(null) }

    val destinations = listOf(
        TopLevelDestination(
            route = ROUTE_PROVIDERS,
            label = stringResource(R.string.nav_providers),
            selectedIcon = Icons.Filled.LocalHospital,
            unselectedIcon = Icons.Outlined.LocalHospital
        ),
        TopLevelDestination(
            route = ROUTE_PLANS,
            label = stringResource(R.string.nav_plans),
            selectedIcon = Icons.Filled.HealthAndSafety,
            unselectedIcon = Icons.Outlined.HealthAndSafety
        ),
        TopLevelDestination(
            route = ROUTE_OFFLINE,
            label = stringResource(R.string.nav_offline),
            selectedIcon = Icons.Filled.CloudOff,
            unselectedIcon = Icons.Outlined.CloudOff
        ),
        TopLevelDestination(
            route = ROUTE_ACCESSIBILITY,
            label = stringResource(R.string.nav_accessibility),
            selectedIcon = Icons.Filled.AccessibilityNew,
            unselectedIcon = Icons.Outlined.AccessibilityNew
        )
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    LaunchedEffect(Unit) {
        viewModel.navigationEvents.collect { targetRoute ->
            if (targetRoute in listOf(ROUTE_PROVIDERS, ROUTE_PLANS, ROUTE_OFFLINE, ROUTE_ACCESSIBILITY)) {
                navigateTopLevel(targetRoute)
            }
        }
    }

    val isDetailScreen = currentRoute.startsWith("provider_detail")

    CareCoverTheme(
        highContrast = uiState.preferences.highContrast,
        textScaleMode = uiState.preferences.textScaleMode
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                topBar = {
                    if (!isDetailScreen) {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                titleContentColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                },
                bottomBar = {
                    if (!isDetailScreen && !useNavRail) {
                        NavigationBar {
                            destinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("nav_tab_${dest.route}")
                                )
                            }
                        }
                    }
                },
                floatingActionButton = {
                    if (!isDetailScreen) {
                        FloatingActionButton(
                            onClick = { showVoiceSheet = true },
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("fab_voice_navigation")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Mic,
                                contentDescription = stringResource(R.string.cd_voice_command)
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (!isDetailScreen && useNavRail) {
                        NavigationRail(modifier = Modifier.fillMaxHeight()) {
                            destinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label, maxLines = 1) },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("rail_tab_${dest.route}")
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_PROVIDERS,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(ROUTE_PROVIDERS) {
                            ProviderSearchScreen(
                                state = uiState,
                                onUpdateProviderQuery = viewModel::updateProviderQuery,
                                onUpdateLocationInput = viewModel::updateLocationInputText,
                                onApplyManualLocation = { viewModel.applyManualLocation() },
                                onDetectCurrentLocation = viewModel::detectCurrentLocation,
                                onSelectQuickLocation = viewModel::selectQuickLocationAnchor,
                                onSelectCarrier = viewModel::selectCarrier,
                                onSelectTier = viewModel::selectNetworkTier,
                                onSelectProviderType = viewModel::selectProviderType,
                                onSelectAgeGroup = viewModel::selectAgeGroup,
                                onToggleAcceptingOnly = viewModel::toggleAcceptingNewPatientsOnly,
                                onToggleNoPreAuthOnly = viewModel::toggleNoPreAuthOnly,
                                onClearFilters = viewModel::clearAllFilters,
                                onOpenPlansTab = { navigateTopLevel(ROUTE_PLANS) },
                                onOpenProviderDetail = { providerId ->
                                    navController.navigate("provider_detail/$providerId")
                                },
                                onBookNewPatient = { target ->
                                    appointmentTarget = target
                                },
                                onReadTopResults = viewModel::readTopProvidersAloud,
                                onReadSingleProvider = viewModel::readProviderDetailAloud,
                                onOpenVoiceSheet = { showVoiceSheet = true },
                                onSelectTextScale = viewModel::setTextScaleMode,
                                onToggleHighContrast = {
                                    viewModel.setHighContrast(!uiState.preferences.highContrast)
                                },
                                onDismissSyncBanner = viewModel::dismissSyncBanner
                            )
                        }

                        composable(ROUTE_PLANS) {
                            InsurancePlansScreen(
                                state = uiState,
                                onUpdatePlanQuery = viewModel::updatePlanSearchQuery,
                                onSelectPlan = viewModel::selectPlan,
                                onSelectTierFilter = viewModel::selectNetworkTier,
                                onFindProvidersWithPlan = { plan ->
                                    viewModel.selectPlan(plan)
                                    navigateTopLevel(ROUTE_PROVIDERS)
                                }
                            )
                        }

                        composable(ROUTE_OFFLINE) {
                            OfflineAndUpdatesScreen(
                                state = uiState,
                                onToggleOfflineMode = viewModel::setOfflineMode,
                                onToggleAutoDailyUpdate = viewModel::setAutoDailyUpdate,
                                onTriggerDailySync = viewModel::triggerDailyInsuranceSync,
                                onTogglePack = viewModel::toggleOfflinePack
                            )
                        }

                        composable(ROUTE_ACCESSIBILITY) {
                            AccessibilityAndVoiceScreen(
                                state = uiState,
                                onSelectTextScale = viewModel::setTextScaleMode,
                                onToggleHighContrast = viewModel::setHighContrast,
                                onToggleVoiceReadAloud = viewModel::setVoiceReadAloud,
                                onOpenVoiceSheet = { showVoiceSheet = true },
                                onReadTopResults = viewModel::readTopProvidersAloud,
                                onStopSpeaking = { viewModel.voiceManager.stopSpeaking() },
                                onExecuteSampleCommand = viewModel::executeVoiceCommand
                            )
                        }

                        composable(
                            route = ROUTE_PROVIDER_DETAIL,
                            arguments = listOf(navArgument("providerId") { type = NavType.StringType })
                        ) { entry ->
                            val providerId = entry.arguments?.getString("providerId")
                            val detailResult = uiState.rankedProviders.firstOrNull {
                                it.provider.id == providerId
                            }
                            val savedAppt = uiState.appointmentRequests.firstOrNull {
                                it.providerId == providerId
                            }
                            ProviderDetailScreen(
                                result = detailResult,
                                savedAppointment = savedAppt,
                                onBack = { navController.popBackStack() },
                                onReadAloud = viewModel::readProviderDetailAloud,
                                onBookAppointment = { target ->
                                    appointmentTarget = target
                                }
                            )
                        }
                    }
                }
            }

            if (showVoiceSheet) {
                VoiceCommandSheet(
                    voiceState = uiState.voiceState,
                    onStartListening = viewModel::startVoiceCommandListening,
                    onStopListening = viewModel::stopVoiceListening,
                    onExecuteCommand = viewModel::executeVoiceCommand,
                    onReadTopResults = viewModel::readTopProvidersAloud,
                    onDismiss = { showVoiceSheet = false }
                )
            }

            appointmentTarget?.let { target ->
                val existing = uiState.appointmentRequests.firstOrNull {
                    it.providerId == target.provider.id
                }
                NewPatientAppointmentSheet(
                    result = target,
                    activeAgeFilter = uiState.filters.selectedAgeGroup,
                    existingRequest = existing,
                    onSaveRequest = { age, visit, window, notes ->
                        viewModel.submitNewPatientAppointment(target, age, visit, window, notes)
                    },
                    onCancelRequest = viewModel::cancelAppointmentRequest,
                    onDismiss = { appointmentTarget = null }
                )
            }
        }
    }
}
