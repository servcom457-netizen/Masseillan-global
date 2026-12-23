package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.data.model.DigitalService
import com.example.data.model.NavDestination
import com.example.ui.components.FirebaseReadinessCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TrustSummaryBanner
import com.example.ui.components.VerifiedTestimonialCard
import com.example.ui.state.MainUiState
import com.example.ui.theme.BrandCobalt
import com.example.ui.theme.BrandDeepNavy
import com.example.ui.theme.BrandElectricCyan
import com.example.ui.theme.BrandMidnight

@Composable
fun HomeScreen(
    state: MainUiState,
    isWideLayout: Boolean,
    onNavigate: (NavDestination) -> Unit,
    onServiceClick: (DigitalService) -> Unit,
    onTestimonialClick: (ClientTestimonial) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            HeroBannerCard(
                isWideLayout = isWideLayout,
                onExploreServices = { onNavigate(NavDestination.SERVICES) },
                onContactUs = { onNavigate(NavDestination.CONTACT) }
            )

            MetricsGrid(
                metrics = state.metrics,
                isWideLayout = isWideLayout
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Nos 6 pôles de services numériques",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(
                        onClick = { onNavigate(NavDestination.SERVICES) },
                        modifier = Modifier.testTag("home_all_services_button")
                    ) {
                        Text("Tout voir")
                    }
                }

                val chunkCount = if (isWideLayout) 3 else 2
                state.services.chunked(chunkCount).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowItems.forEach { service ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(MaterialTheme.shapes.medium)
                                    .clickable { onServiceClick(service) }
                                    .testTag("home_service_card_${service.id}"),
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = service.icon,
                                            contentDescription = service.title,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = service.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = service.badge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                        if (rowItems.size < chunkCount) {
                            repeat(chunkCount - rowItems.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // Section Témoignages & Avis Clients Vérifiés sur l'Accueil
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Ils font confiance à MASSEILLAN GLOBAL",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(
                        onClick = { onNavigate(NavDestination.SERVICES) },
                        modifier = Modifier.testTag("home_all_reviews_button")
                    ) {
                        Text("Tous les avis")
                    }
                }

                TrustSummaryBanner(summary = state.trustSummary)

                val featuredReviews = state.testimonials.take(if (isWideLayout) 3 else 2)
                if (isWideLayout) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        featuredReviews.forEach { review ->
                            VerifiedTestimonialCard(
                                testimonial = review,
                                onClick = { onTestimonialClick(review) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                } else {
                    featuredReviews.forEach { review ->
                        VerifiedTestimonialCard(
                            testimonial = review,
                            onClick = { onTestimonialClick(review) }
                        )
                    }
                }
            }

            // Formations & Produits Spotlight
            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SpotlightActionCard(
                        badge = "Académie Tech",
                        title = "Formations informatiques certifiantes",
                        description = "${state.trainings.size} parcours pratiques en développement web, mobile, design UI et intelligence artificielle.",
                        buttonText = "Explorer les formations",
                        onClick = { onNavigate(NavDestination.TRAININGS) },
                        testTag = "home_trainings_cta",
                        modifier = Modifier.weight(1f)
                    )
                    SpotlightActionCard(
                        badge = "Boutique Digitale",
                        title = "Produits numériques & kits pro",
                        description = "${state.products.size} solutions prêtes à déployer : kits web corporate, systèmes UI et packs IA.",
                        buttonText = "Voir les produits",
                        onClick = { onNavigate(NavDestination.PRODUCTS) },
                        testTag = "home_products_cta",
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                SpotlightActionCard(
                    badge = "Académie Tech",
                    title = "Formations informatiques certifiantes",
                    description = "${state.trainings.size} parcours pratiques en développement web, mobile, design UI et intelligence artificielle.",
                    buttonText = "Explorer les formations",
                    onClick = { onNavigate(NavDestination.TRAININGS) },
                    testTag = "home_trainings_cta"
                )
                SpotlightActionCard(
                    badge = "Boutique Digitale",
                    title = "Produits numériques & kits pro",
                    description = "${state.products.size} solutions prêtes à déployer : kits web corporate, systèmes UI et packs IA.",
                    buttonText = "Voir les produits",
                    onClick = { onNavigate(NavDestination.PRODUCTS) },
                    testTag = "home_products_cta"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun HeroBannerCard(
    isWideLayout: Boolean,
    onExploreServices: () -> Unit,
    onContactUs: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isWideLayout) 320.dp else 360.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_global),
                contentDescription = "Réseau technologique reliant Haïti au marché international",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                BrandDeepNavy.copy(alpha = 0.72f),
                                BrandMidnight.copy(alpha = 0.90f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = BrandElectricCyan.copy(alpha = 0.24f),
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(1.dp, BrandElectricCyan.copy(alpha = 0.7f))
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Language,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Haïti · Marché International",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                        }
                    }
                }

                Column {
                    Text(
                        text = "Propulsez votre vision numérique avec MASSEILLAN GLOBAL",
                        style = if (isWideLayout) MaterialTheme.typography.displayMedium else MaterialTheme.typography.headlineLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Ingénierie web & mobile, design graphique, publicité numérique, formations et intelligence artificielle de classe mondiale.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = onExploreServices,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrandCobalt,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                        modifier = Modifier.testTag("hero_services_button")
                    ) {
                        Text("Nos services")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    OutlinedButton(
                        onClick = onContactUs,
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.7f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                        modifier = Modifier.testTag("hero_contact_button")
                    ) {
                        Text("Démarrer un projet")
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricsGrid(
    metrics: List<com.example.data.model.CompanyMetric>,
    isWideLayout: Boolean
) {
    val columns = if (isWideLayout) 4 else 2
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        metrics.chunked(columns).forEach { rowMetrics ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowMetrics.forEach { metric ->
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = metric.value,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = metric.label,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SpotlightActionCard(
    badge: String,
    title: String,
    description: String,
    buttonText: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(999.dp)
            ) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = onClick,
                modifier = Modifier.testTag(testTag)
            ) {
                Text(buttonText)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun AboutScreen(
    state: MainUiState,
    isWideLayout: Boolean,
    onTestimonialClick: (ClientTestimonial) -> Unit,
    onNavigateToContact: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                badge = "À propos de nous",
                title = "Construire l'excellence numérique entre Haïti et le monde",
                subtitle = "MASSEILLAN GLOBAL réunit ingénierie logicielle, design stratégique, formation et intelligence artificielle au service des organisations ambitieuses."
            )

            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                if (isWideLayout) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_about_innovation),
                            contentDescription = "Studio d'ingénierie et d'innovation MASSEILLAN GLOBAL",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .weight(1f)
                                .height(250.dp)
                        )
                        Column(
                            modifier = Modifier
                                .weight(1.2f)
                                .padding(24.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Notre mission",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Démocratiser les solutions numériques de haut niveau en Haïti tout en accompagnant les entreprises de la diaspora et les partenaires internationaux grâce à des produits fiables, évolutifs et centrés sur l'utilisateur.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                } else {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.img_about_innovation),
                            contentDescription = "Studio d'ingénierie et d'innovation MASSEILLAN GLOBAL",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Notre mission",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Démocratiser les solutions numériques de haut niveau en Haïti tout en accompagnant les entreprises de la diaspora et les partenaires internationaux grâce à des produits fiables, évolutifs et centrés sur l'utilisateur.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Text(
                text = "Nos piliers stratégiques",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            val columns = if (isWideLayout) 2 else 1
            state.pillars.chunked(columns).forEach { rowPillars ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowPillars.forEach { pillar ->
                        Card(
                            modifier = Modifier.weight(1f),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = pillar.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = pillar.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Text(
                text = "Retours clients vérifiés",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            TrustSummaryBanner(summary = state.trustSummary)
            val aboutReviews = state.testimonials.take(2)
            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    aboutReviews.forEach { review ->
                        VerifiedTestimonialCard(
                            testimonial = review,
                            onClick = { onTestimonialClick(review) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            } else {
                aboutReviews.forEach { review ->
                    VerifiedTestimonialCard(
                        testimonial = review,
                        onClick = { onTestimonialClick(review) }
                    )
                }
            }

            FirebaseReadinessCard(
                title = "Architecture prête pour le Cloud & Firebase",
                description = state.firebaseReadiness.securityNote,
                collections = state.firebaseReadiness.plannedFirestoreCollections
            )

            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Un projet technologique en tête ?",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Discutons de votre feuille de route numérique.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Button(
                        onClick = onNavigateToContact,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = BrandCobalt
                        ),
                        modifier = Modifier.testTag("about_contact_cta")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RocketLaunch,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Contacter")
                    }
                }
            }
        }
    }
}
