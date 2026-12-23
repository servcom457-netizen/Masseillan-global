package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Web
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Web
import androidx.compose.ui.graphics.vector.ImageVector

enum class NavDestination(
    val route: String,
    val label: String,
    val shortLabel: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(
        route = "accueil",
        label = "Accueil",
        shortLabel = "Accueil",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    ABOUT(
        route = "a_propos",
        label = "À propos",
        shortLabel = "À propos",
        selectedIcon = Icons.Filled.Info,
        unselectedIcon = Icons.Outlined.Info
    ),
    SERVICES(
        route = "services",
        label = "Services numériques",
        shortLabel = "Services",
        selectedIcon = Icons.Filled.Web,
        unselectedIcon = Icons.Outlined.Web
    ),
    TRAININGS(
        route = "formations",
        label = "Formations",
        shortLabel = "Formations",
        selectedIcon = Icons.Filled.School,
        unselectedIcon = Icons.Outlined.School
    ),
    PRODUCTS(
        route = "produits",
        label = "Produits numériques",
        shortLabel = "Produits",
        selectedIcon = Icons.Filled.Inventory2,
        unselectedIcon = Icons.Outlined.Inventory2
    ),
    CONTACT(
        route = "contact",
        label = "Contact",
        shortLabel = "Contact",
        selectedIcon = Icons.Filled.Mail,
        unselectedIcon = Icons.Outlined.Mail
    ),
    AUTH(
        route = "compte",
        label = "Connexion & Inscription",
        shortLabel = "Compte",
        selectedIcon = Icons.Filled.AccountCircle,
        unselectedIcon = Icons.Outlined.AccountCircle
    )
}

enum class ServiceCategory(val label: String) {
    ALL("Tous"),
    ENGINEERING("Développement"),
    CREATIVE("Design & Marketing"),
    TRAINING_AI("IA & Formation")
}

data class DigitalService(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val category: ServiceCategory,
    val icon: ImageVector,
    val deliverables: List<String>,
    val estimatedTimeline: String,
    val badge: String
)

enum class TrainingLevel(val label: String) {
    ALL("Tous les niveaux"),
    BEGINNER("Débutant"),
    INTERMEDIATE("Intermédiaire"),
    ADVANCED("Avancé")
}

data class TrainingProgram(
    val id: String,
    val title: String,
    val category: String,
    val level: TrainingLevel,
    val duration: String,
    val format: String,
    val summary: String,
    val modules: List<String>,
    val certificateIncluded: Boolean = true
)

enum class ProductCategory(val label: String) {
    ALL("Tous"),
    TEMPLATES("Templates Web & Apps"),
    UI_SYSTEMS("Systèmes UI"),
    AUTOMATION("Outils & IA")
}

data class DigitalProduct(
    val id: String,
    val name: String,
    val category: ProductCategory,
    val tagline: String,
    val description: String,
    val priceDisplay: String,
    val version: String,
    val stackHighlights: List<String>,
    val includesSourceCode: Boolean = true
)

data class CompanyMetric(
    val value: String,
    val label: String
)

data class CompanyPillar(
    val title: String,
    val description: String
)

// --- Témoignages et avis clients vérifiés ---
data class ClientTestimonial(
    val id: String,
    val clientName: String,
    val roleAndCompany: String,
    val location: String,
    val serviceId: String,
    val serviceTitle: String,
    val rating: Int,
    val quote: String,
    val projectDelivered: String,
    val measuredImpact: String,
    val dateLabel: String,
    val verificationMethod: String = "Projet livré & client vérifié"
)

data class ReviewTrustSummary(
    val averageRating: Double,
    val totalVerifiedReviews: Int,
    val recommendationRate: String
)

// --- Calculateur de devis interactif ---
enum class QuoteWebsiteTier(
    val label: String,
    val description: String,
    val minUsd: Int,
    val maxUsd: Int,
    val weeks: Int
) {
    NONE("Aucun socle web/app", "Besoin ciblé uniquement en design, IA ou publicité", 0, 0, 0),
    SHOWCASE("Site vitrine professionnel", "Présentation d'entreprise responsive & SEO", 450, 750, 2),
    ECOMMERCE("Site e-commerce", "Catalogue, gestion commandes & intégration locale/intl", 950, 1450, 4),
    PLATFORM_OR_APP("Plateforme web ou App mobile", "Application Android/iOS ou portail cloud sur mesure", 1600, 2600, 6)
}

enum class QuoteDesignTier(
    val label: String,
    val description: String,
    val minUsd: Int,
    val maxUsd: Int,
    val weeks: Int
) {
    NONE("Sans design additionnel", "Utilisation de votre charte existante", 0, 0, 0),
    BRAND_IDENTITY("Identité visuelle & logo", "Logo vectoriel, palette et charte de marque", 220, 380, 1),
    FULL_UI_UX("Système UI/UX complet", "Maquettes interactives mobile, tablette & web", 480, 780, 2)
}

enum class QuoteAiTier(
    val label: String,
    val description: String,
    val minUsd: Int,
    val maxUsd: Int,
    val weeks: Int
) {
    NONE("Sans module IA", "Architecture classique sans automatisation IA", 0, 0, 0),
    ASSISTANT("Assistant client multilingue", "Support FR/EN/Kreyòl connecté à vos contenus", 350, 580, 2),
    AUTOMATION("Automatisation & workflows IA", "Traitement intelligent, tri et aide à la décision", 720, 1150, 3)
}

enum class QuoteAdsTier(
    val label: String,
    val description: String,
    val minUsd: Int,
    val maxUsd: Int,
    val weeks: Int
) {
    NONE("Sans campagne publicitaire", "Livraison technique sans gestion média", 0, 0, 0),
    LAUNCH_PACK("Pack lancement ciblé", "Configuration Meta/Google Ads + visuels initiaux", 200, 340, 1),
    GROWTH_CAMPAIGN("Croissance multi-canaux", "Acquisition Haïti & diaspora + suivi ROI mensuel", 450, 750, 2)
}

enum class QuoteDeliveryPace(
    val label: String,
    val multiplier: Double,
    val timelineNote: String
) {
    STANDARD("Rythme standard", 1.0, "Planification optimale"),
    PRIORITY("Livraison prioritaire (-30 % délai)", 1.2, "Équipe dédiée accélérée")
}

data class QuoteSelectionState(
    val websiteTier: QuoteWebsiteTier = QuoteWebsiteTier.SHOWCASE,
    val designTier: QuoteDesignTier = QuoteDesignTier.NONE,
    val aiTier: QuoteAiTier = QuoteAiTier.NONE,
    val adsTier: QuoteAdsTier = QuoteAdsTier.NONE,
    val deliveryPace: QuoteDeliveryPace = QuoteDeliveryPace.STANDARD
)

data class QuoteEstimateResult(
    val minUsd: Int,
    val maxUsd: Int,
    val estimatedWeeksMin: Int,
    val estimatedWeeksMax: Int,
    val selectedLines: List<String>,
    val hasSelection: Boolean
) {
    fun toFormattedContactSummary(pace: QuoteDeliveryPace): String {
        if (!hasSelection) {
            return "Bonjour MASSEILLAN GLOBAL, je souhaite discuter d'un devis personnalisé."
        }
        val linesText = selectedLines.joinToString(separator = "\n") { "• $it" }
        return buildString {
            appendLine("Bonjour MASSEILLAN GLOBAL,")
            appendLine("Voici l'estimation indicative générée depuis le calculateur de devis :")
            appendLine()
            appendLine(linesText)
            appendLine("• Rythme : ${pace.label}")
            appendLine("• Budget indicatif estimé : $minUsd $ – $maxUsd $ USD")
            appendLine("• Délai indicatif : $estimatedWeeksMin à $estimatedWeeksMax semaines")
            appendLine()
            append("Merci de me recontacter pour affiner ce cadrage.")
        }
    }
}

object ServiceIcons {
    val Web: ImageVector = Icons.Filled.Web
    val Apps: ImageVector = Icons.Filled.PhoneAndroid
    val Design: ImageVector = Icons.Filled.Brush
    val Ads: ImageVector = Icons.Filled.Campaign
    val Training: ImageVector = Icons.Filled.Code
    val Ai: ImageVector = Icons.Filled.AutoAwesome
}
