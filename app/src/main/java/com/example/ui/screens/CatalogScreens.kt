package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ClientTestimonial
import com.example.data.model.DigitalProduct
import com.example.data.model.DigitalService
import com.example.data.model.ProductCategory
import com.example.data.model.QuoteAdsTier
import com.example.data.model.QuoteAiTier
import com.example.data.model.QuoteDeliveryPace
import com.example.data.model.QuoteDesignTier
import com.example.data.model.QuoteWebsiteTier
import com.example.data.model.ServiceCategory
import com.example.data.model.TrainingLevel
import com.example.data.model.TrainingProgram
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.EmptyFilterState
import com.example.ui.components.InteractiveQuoteCalculator
import com.example.ui.components.RealTimeSearchBar
import com.example.ui.components.SectionHeader
import com.example.ui.components.TrustSummaryBanner
import com.example.ui.components.VerifiedTestimonialCard
import com.example.ui.state.MainUiState
import com.example.ui.theme.BrandDeepNavy
import com.example.ui.theme.BrandMidnight

@Composable
fun ServicesScreen(
    state: MainUiState,
    isWideLayout: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (ServiceCategory) -> Unit,
    onResetFilters: () -> Unit,
    onOpenServiceDetail: (DigitalService) -> Unit,
    onSelectReviewService: (String?) -> Unit,
    onOpenTestimonialDetail: (ClientTestimonial) -> Unit,
    onSelectQuoteWebsite: (QuoteWebsiteTier) -> Unit,
    onSelectQuoteDesign: (QuoteDesignTier) -> Unit,
    onSelectQuoteAi: (QuoteAiTier) -> Unit,
    onSelectQuoteAds: (QuoteAdsTier) -> Unit,
    onSelectQuotePace: (QuoteDeliveryPace) -> Unit,
    onResetQuote: () -> Unit,
    onApplyQuoteToContact: () -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredServices = state.filteredServices
    val filteredTestimonials = state.filteredTestimonials

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            SectionHeader(
                badge = "Services numériques",
                title = "Des solutions technologiques sur mesure",
                subtitle = "Web, applications, design graphique, publicité numérique, formation et intelligence artificielle pour propulser votre activité."
            )

            Card(
                shape = MaterialTheme.shapes.large,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(144.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_ai_services),
                        contentDescription = "Ingénierie numérique et intelligence artificielle",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        BrandDeepNavy.copy(alpha = 0.88f),
                                        BrandMidnight.copy(alpha = 0.45f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Catalogue interactif des services",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${filteredServices.size} offre(s) affichée(s) · Estimez votre budget et consultez les avis vérifiés ci-dessous",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.88f)
                        )
                    }
                }
            }

            RealTimeSearchBar(
                query = state.serviceSearchQuery,
                onQueryChange = onSearchQueryChange,
                placeholder = "Rechercher un service (ex : web, IA, design, mobile...)",
                testTag = "services_search_input"
            )

            CategoryFilterRow(
                items = ServiceCategory.entries,
                selectedItem = state.selectedServiceCategory,
                labelProvider = { it.label },
                onSelect = onSelectCategory
            )

            AnimatedVisibility(
                visible = filteredServices.isEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                EmptyFilterState(
                    title = "Aucun service trouvé",
                    description = "Essayez un autre mot-clé ou réinitialisez la catégorie sélectionnée.",
                    onReset = onResetFilters
                )
            }

            if (filteredServices.isNotEmpty()) {
                val columns = if (isWideLayout) 2 else 1
                filteredServices.chunked(columns).forEach { rowServices ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowServices.forEach { service ->
                            ServiceCatalogCard(
                                service = service,
                                onOpenDetail = { onOpenServiceDetail(service) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowServices.size < columns) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            // Section Calculateur de devis interactif
            InteractiveQuoteCalculator(
                selection = state.quoteSelection,
                estimate = state.quoteEstimate,
                isWideLayout = isWideLayout,
                onSelectWebsite = onSelectQuoteWebsite,
                onSelectDesign = onSelectQuoteDesign,
                onSelectAi = onSelectQuoteAi,
                onSelectAds = onSelectQuoteAds,
                onSelectPace = onSelectQuotePace,
                onReset = onResetQuote,
                onApplyToContact = onApplyQuoteToContact
            )

            // Section Témoignages & Avis Clients Vérifiés
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Témoignages & avis clients vérifiés",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )

                TrustSummaryBanner(summary = state.trustSummary)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val filterItems: List<Pair<String?, String>> =
                        listOf(null to "Tous les avis") + state.services.map { it.id to it.badge }
                    filterItems.forEach { (serviceId, label) ->
                        val selected = state.selectedReviewServiceId == serviceId
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectReviewService(serviceId) },
                            label = { Text(label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                containerColor = MaterialTheme.colorScheme.surface,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("review_filter_${serviceId ?: "all"}")
                        )
                    }
                }

                val reviewColumns = if (isWideLayout) 2 else 1
                filteredTestimonials.chunked(reviewColumns).forEach { rowReviews ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowReviews.forEach { review ->
                            VerifiedTestimonialCard(
                                testimonial = review,
                                onClick = { onOpenTestimonialDetail(review) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowReviews.size < reviewColumns) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ServiceCatalogCard(
    service: DigitalService,
    onOpenDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onOpenDetail)
            .testTag("service_card_${service.id}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = service.icon,
                        contentDescription = service.title,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        text = service.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = service.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = service.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = service.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.AccessTime,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = service.estimatedTimeline,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                OutlinedButton(
                    onClick = onOpenDetail,
                    modifier = Modifier.testTag("service_detail_btn_${service.id}")
                ) {
                    Text("Détails")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun TrainingsScreen(
    state: MainUiState,
    isWideLayout: Boolean,
    onSelectLevel: (TrainingLevel) -> Unit,
    onOpenTrainingDetail: (TrainingProgram) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredTrainings = state.filteredTrainings

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            SectionHeader(
                badge = "Académie MASSEILLAN",
                title = "Formations informatiques & compétences d'avenir",
                subtitle = "Parcours pratiques en présentiel en Haïti et en ligne à l'international pour maîtriser les métiers du numérique."
            )

            CategoryFilterRow(
                items = TrainingLevel.entries,
                selectedItem = state.selectedTrainingLevel,
                labelProvider = { it.label },
                onSelect = onSelectLevel
            )

            val columns = if (isWideLayout) 2 else 1
            filteredTrainings.chunked(columns).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    rowItems.forEach { training ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clip(MaterialTheme.shapes.large)
                                .clickable { onOpenTrainingDetail(training) }
                                .testTag("training_card_${training.id}"),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        shape = RoundedCornerShape(999.dp)
                                    ) {
                                        Text(
                                            text = training.level.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                        )
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.School,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = training.duration,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = training.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${training.category} · ${training.format}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = training.summary,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (training.certificateIncluded) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Filled.Verified,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "Certifiante",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Button(
                                        onClick = { onOpenTrainingDetail(training) },
                                        modifier = Modifier.testTag("training_detail_btn_${training.id}")
                                    ) {
                                        Text("Programme")
                                    }
                                }
                            }
                        }
                    }
                    if (rowItems.size < columns) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ProductsScreen(
    state: MainUiState,
    isWideLayout: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (ProductCategory) -> Unit,
    onResetFilters: () -> Unit,
    onOpenProductDetail: (DigitalProduct) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredProducts = state.filteredProducts

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            SectionHeader(
                badge = "Produits numériques",
                title = "Kits logiciels, templates & accélérateurs",
                subtitle = "Solutions numériques conçues pour lancer plus vite vos projets web, mobiles et IA. Demandez votre licence sans paiement simulé."
            )

            RealTimeSearchBar(
                query = state.productSearchQuery,
                onQueryChange = onSearchQueryChange,
                placeholder = "Rechercher un produit (ex : Firebase, UI, kit, IA...)",
                testTag = "products_search_input"
            )

            CategoryFilterRow(
                items = ProductCategory.entries,
                selectedItem = state.selectedProductCategory,
                labelProvider = { it.label },
                onSelect = onSelectCategory
            )

            AnimatedVisibility(
                visible = filteredProducts.isEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                EmptyFilterState(
                    title = "Aucun produit trouvé",
                    description = "Modifiez votre recherche ou sélectionnez « Tous » pour afficher l'ensemble du catalogue.",
                    onReset = onResetFilters
                )
            }

            if (filteredProducts.isNotEmpty()) {
                val columns = if (isWideLayout) 2 else 1
                filteredProducts.chunked(columns).forEach { rowProducts ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowProducts.forEach { product ->
                            ProductCatalogCard(
                                product = product,
                                onOpenDetail = { onOpenProductDetail(product) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowProducts.size < columns) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ProductCatalogCard(
    product: DigitalProduct,
    onOpenDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onOpenDetail)
            .testTag("product_card_${product.id}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        text = "${product.category.label} · ${product.version}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = product.priceDisplay,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = product.tagline,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = product.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(12.dp))
            product.stackHighlights.take(3).forEach { item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            OutlinedButton(
                onClick = onOpenDetail,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("product_detail_btn_${product.id}")
            ) {
                Text("Voir la fiche produit")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
