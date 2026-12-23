package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.model.NavDestination
import com.example.ui.components.MasseillanTopBar
import com.example.ui.components.ProductDetailModal
import com.example.ui.components.ServiceDetailModal
import com.example.ui.components.TestimonialDetailModal
import com.example.ui.components.TrainingDetailModal
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProductsScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.screens.TrainingsScreen
import com.example.ui.state.MainUiState
import com.example.ui.state.MainViewModel
import com.example.ui.theme.MasseillanGlobalTheme
import kotlinx.coroutines.launch

@Composable
fun MasseillanApp(
    viewModel: MainViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    BackHandler(
        enabled = drawerState.isOpen ||
            state.selectedServiceDetail != null ||
            state.selectedTrainingDetail != null ||
            state.selectedProductDetail != null ||
            state.selectedTestimonialDetail != null ||
            state.currentDestination != NavDestination.HOME
    ) {
        if (drawerState.isOpen) {
            coroutineScope.launch { drawerState.close() }
        } else {
            viewModel.navigateBack()
        }
    }

    MasseillanGlobalTheme(darkTheme = state.isDarkTheme) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isWideLayout = maxWidth >= 600.dp
            val compactBottomDestinations = listOf(
                NavDestination.HOME,
                NavDestination.SERVICES,
                NavDestination.TRAININGS,
                NavDestination.PRODUCTS,
                NavDestination.CONTACT
            )

            ModalNavigationDrawer(
                drawerState = drawerState,
                gesturesEnabled = !isWideLayout,
                drawerContent = {
                    ModalDrawerSheet {
                        Column(
                            modifier = Modifier
                                .padding(horizontal = 16.dp, vertical = 20.dp)
                                .verticalScroll(rememberScrollState())
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_masseillan_logo),
                                    contentDescription = "Logo MASSEILLAN GLOBAL",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "MASSEILLAN GLOBAL",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "Haïti & International",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            Spacer(modifier = Modifier.height(12.dp))

                            NavDestination.entries.forEach { destination ->
                                val selected = state.currentDestination == destination
                                NavigationDrawerItem(
                                    selected = selected,
                                    onClick = {
                                        viewModel.navigateTo(destination)
                                        coroutineScope.launch { drawerState.close() }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                            contentDescription = destination.label
                                        )
                                    },
                                    label = { Text(destination.label) },
                                    modifier = Modifier
                                        .padding(vertical = 2.dp)
                                        .testTag("drawer_nav_${destination.route}")
                                )
                            }
                        }
                    }
                }
            ) {
                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    topBar = {
                        MasseillanTopBar(
                            currentDestination = state.currentDestination,
                            isDarkTheme = state.isDarkTheme,
                            showDrawerButton = !isWideLayout,
                            onOpenDrawer = { coroutineScope.launch { drawerState.open() } },
                            onToggleTheme = viewModel::toggleTheme,
                            onOpenAbout = { viewModel.navigateTo(NavDestination.ABOUT) },
                            onOpenAuth = { viewModel.navigateTo(NavDestination.AUTH) },
                            onBrandClick = { viewModel.navigateTo(NavDestination.HOME) }
                        )
                    },
                    bottomBar = {
                        if (!isWideLayout) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface
                            ) {
                                compactBottomDestinations.forEach { destination ->
                                    val selected = state.currentDestination == destination
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { viewModel.navigateTo(destination) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                                contentDescription = destination.label
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = destination.shortLabel,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier.testTag("bottom_nav_${destination.route}")
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (isWideLayout) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .verticalScroll(rememberScrollState())
                            ) {
                                Spacer(modifier = Modifier.height(8.dp))
                                NavDestination.entries.forEach { destination ->
                                    val selected = state.currentDestination == destination
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { viewModel.navigateTo(destination) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                                contentDescription = destination.label
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = destination.shortLabel,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier.testTag("rail_nav_${destination.route}")
                                    )
                                }
                            }
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            MainDestinationContent(
                                state = state,
                                isWideLayout = isWideLayout,
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }

            state.selectedServiceDetail?.let { service ->
                val matchingTestimonial = state.testimonials.firstOrNull { it.serviceId == service.id }
                ServiceDetailModal(
                    service = service,
                    matchingTestimonial = matchingTestimonial,
                    onDismiss = viewModel::dismissDetails,
                    onRequestQuote = { selected ->
                        viewModel.requestContactWithSubject(
                            subject = "Devis — ${selected.title}",
                            prefilledMessage = "Bonjour MASSEILLAN GLOBAL, je souhaite obtenir plus d'informations et un devis pour le service « ${selected.title} »."
                        )
                    }
                )
            }

            state.selectedTrainingDetail?.let { training ->
                TrainingDetailModal(
                    training = training,
                    onDismiss = viewModel::dismissDetails,
                    onEnrollInquiry = { selected ->
                        viewModel.requestContactWithSubject(
                            subject = "Inscription — ${selected.title}",
                            prefilledMessage = "Bonjour MASSEILLAN GLOBAL, je souhaite m'inscrire ou connaître les prochaines dates pour la formation « ${selected.title} » (${selected.format})."
                        )
                    }
                )
            }

            state.selectedProductDetail?.let { product ->
                ProductDetailModal(
                    product = product,
                    onDismiss = viewModel::dismissDetails,
                    onRequestLicense = { selected ->
                        viewModel.requestContactWithSubject(
                            subject = "Licence produit — ${selected.name}",
                            prefilledMessage = "Bonjour MASSEILLAN GLOBAL, je souhaite acquérir ou obtenir une démonstration du produit numérique « ${selected.name} » (${selected.priceDisplay})."
                        )
                    }
                )
            }

            state.selectedTestimonialDetail?.let { testimonial ->
                TestimonialDetailModal(
                    testimonial = testimonial,
                    onDismiss = viewModel::dismissDetails,
                    onRequestSimilarProject = { selected ->
                        viewModel.requestContactWithSubject(
                            subject = "Projet similaire — ${selected.serviceTitle}",
                            prefilledMessage = "Bonjour MASSEILLAN GLOBAL, j'ai consulté l'avis vérifié de ${selected.clientName} (${selected.serviceTitle}) et souhaite un accompagnement similaire."
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun MainDestinationContent(
    state: MainUiState,
    isWideLayout: Boolean,
    viewModel: MainViewModel
) {
    Crossfade(
        targetState = state.currentDestination,
        label = "destination_crossfade"
    ) { destination ->
        when (destination) {
            NavDestination.HOME -> HomeScreen(
                state = state,
                isWideLayout = isWideLayout,
                onNavigate = viewModel::navigateTo,
                onServiceClick = viewModel::openServiceDetail,
                onTestimonialClick = viewModel::openTestimonialDetail
            )

            NavDestination.ABOUT -> AboutScreen(
                state = state,
                isWideLayout = isWideLayout,
                onTestimonialClick = viewModel::openTestimonialDetail,
                onNavigateToContact = { viewModel.navigateTo(NavDestination.CONTACT) }
            )

            NavDestination.SERVICES -> ServicesScreen(
                state = state,
                isWideLayout = isWideLayout,
                onSearchQueryChange = viewModel::updateServiceSearchQuery,
                onSelectCategory = viewModel::selectServiceCategory,
                onResetFilters = viewModel::clearServiceFilters,
                onOpenServiceDetail = viewModel::openServiceDetail,
                onSelectReviewService = viewModel::selectReviewServiceFilter,
                onOpenTestimonialDetail = viewModel::openTestimonialDetail,
                onSelectQuoteWebsite = viewModel::updateQuoteWebsite,
                onSelectQuoteDesign = viewModel::updateQuoteDesign,
                onSelectQuoteAi = viewModel::updateQuoteAi,
                onSelectQuoteAds = viewModel::updateQuoteAds,
                onSelectQuotePace = viewModel::updateQuotePace,
                onResetQuote = viewModel::resetQuoteSelection,
                onApplyQuoteToContact = viewModel::applyQuoteToContactForm
            )

            NavDestination.TRAININGS -> TrainingsScreen(
                state = state,
                isWideLayout = isWideLayout,
                onSelectLevel = viewModel::selectTrainingLevel,
                onOpenTrainingDetail = viewModel::openTrainingDetail
            )

            NavDestination.PRODUCTS -> ProductsScreen(
                state = state,
                isWideLayout = isWideLayout,
                onSearchQueryChange = viewModel::updateProductSearchQuery,
                onSelectCategory = viewModel::selectProductCategory,
                onResetFilters = viewModel::clearProductFilters,
                onOpenProductDetail = viewModel::openProductDetail
            )

            NavDestination.CONTACT -> ContactScreen(
                state = state,
                isWideLayout = isWideLayout,
                onUpdateField = viewModel::updateContactField,
                onOpenQuoteCalculator = { viewModel.navigateTo(NavDestination.SERVICES) },
                onSubmit = viewModel::submitContactForm
            )

            NavDestination.AUTH -> AuthScreen(
                state = state,
                isWideLayout = isWideLayout,
                onSetMode = viewModel::setAuthMode,
                onUpdateField = viewModel::updateAuthField,
                onSubmit = viewModel::submitAuthForm
            )
        }
    }
}
