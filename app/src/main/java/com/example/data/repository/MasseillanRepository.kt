package com.example.data.repository

import com.example.data.model.ClientTestimonial
import com.example.data.model.CompanyMetric
import com.example.data.model.CompanyPillar
import com.example.data.model.DigitalProduct
import com.example.data.model.DigitalService
import com.example.data.model.ProductCategory
import com.example.data.model.QuoteAdsTier
import com.example.data.model.QuoteAiTier
import com.example.data.model.QuoteDeliveryPace
import com.example.data.model.QuoteDesignTier
import com.example.data.model.QuoteEstimateResult
import com.example.data.model.QuoteSelectionState
import com.example.data.model.QuoteWebsiteTier
import com.example.data.model.ReviewTrustSummary
import com.example.data.model.ServiceCategory
import com.example.data.model.ServiceIcons
import com.example.data.model.TrainingLevel
import com.example.data.model.TrainingProgram
import kotlin.math.max
import kotlin.math.roundToInt

class MasseillanRepository {

    fun getCompanyMetrics(): List<CompanyMetric> = listOf(
        CompanyMetric("6+", "Pôles d'expertise numérique"),
        CompanyMetric("Haïti & Monde", "Rayonnement international"),
        CompanyMetric("100%", "Architecture évolutive & cloud-ready"),
        CompanyMetric("24/7", "Standards de qualité & sécurité")
    )

    fun getCompanyPillars(): List<CompanyPillar> = listOf(
        CompanyPillar(
            title = "Ancrage Haïtien, Standards Internationaux",
            description = "Fondée pour propulser les talents, entreprises et institutions d'Haïti sur la scène numérique mondiale avec des solutions fiables."
        ),
        CompanyPillar(
            title = "Ingénierie Modulaire & Maintenable",
            description = "Chaque site, application mobile et système IA est conçu avec une architecture propre, évolutive et prête pour le cloud."
        ),
        CompanyPillar(
            title = "Design Technologique Premium",
            description = "Une esthétique épurée bleu et blanc qui inspire confiance, clarté et modernité sur ordinateur, tablette et smartphone."
        ),
        CompanyPillar(
            title = "Transfert de Compétences",
            description = "Au-delà des livrables, nos formations préparent la nouvelle génération de créateurs numériques et de dirigeants."
        )
    )

    fun getDigitalServices(): List<DigitalService> = listOf(
        DigitalService(
            id = "srv_web",
            title = "Création de sites web",
            subtitle = "Plateformes vitrines, portails corporate & e-commerce",
            description = "Conception de sites web ultra-rapides, optimisés pour le référencement SEO, responsives sur tous les écrans et prêts pour le paiement international ou local.",
            category = ServiceCategory.ENGINEERING,
            icon = ServiceIcons.Web,
            deliverables = listOf(
                "Architecture responsive mobile, tablette & bureau",
                "Optimisation SEO technique et performance Core Web Vitals",
                "Hébergement cloud sécurisé HTTPS & nom de domaine",
                "Tableau de gestion de contenu évolutif"
            ),
            estimatedTimeline = "2 à 5 semaines",
            badge = "Web"
        ),
        DigitalService(
            id = "srv_apps",
            title = "Création d'applications",
            subtitle = "Applications Android, iOS & web progressives",
            description = "Développement d'applications natives et multiplateformes robustes avec gestion d'état moderne, synchronisation temps réel et intégration API sécurisée.",
            category = ServiceCategory.ENGINEERING,
            icon = ServiceIcons.Apps,
            deliverables = listOf(
                "Applications Android (Kotlin / Compose) & multiplateformes",
                "Architecture prête pour Firebase & bases cloud",
                "Design adaptatif smartphone, tablette et grand écran",
                "Tests de fiabilité et accompagnement à la publication"
            ),
            estimatedTimeline = "4 à 10 semaines",
            badge = "Mobile & App"
        ),
        DigitalService(
            id = "srv_design",
            title = "Design graphique",
            subtitle = "Identité visuelle, branding & interfaces UI/UX",
            description = "Création d'identités de marque mémorables, chartes graphiques complètes, maquettes interactives et supports visuels professionnels.",
            category = ServiceCategory.CREATIVE,
            icon = ServiceIcons.Design,
            deliverables = listOf(
                "Logo vectoriel, typographie et charte graphique complète",
                "Prototypes UI/UX haute fidélité pour web et mobile",
                "Visuels de communication pour réseaux et présentations",
                "Système de design réutilisable pour vos équipes"
            ),
            estimatedTimeline = "1 à 3 semaines",
            badge = "Branding & UI"
        ),
        DigitalService(
            id = "srv_ads",
            title = "Publicité numérique",
            subtitle = "Acquisition ciblée, stratégie digitale & notoriété",
            description = "Campagnes publicitaires mesurables en Haïti, dans la diaspora et à l'international pour convertir votre audience en clients durables.",
            category = ServiceCategory.CREATIVE,
            icon = ServiceIcons.Ads,
            deliverables = listOf(
                "Stratégie Meta Ads, Google Ads & LinkedIn ciblée",
                "Création de visuels et messages publicitaires performants",
                "Suivi des conversions et tableaux de bord ROI",
                "Optimisation hebdomadaire des budgets d'acquisition"
            ),
            estimatedTimeline = "Accompagnement mensuel",
            badge = "Croissance"
        ),
        DigitalService(
            id = "srv_training",
            title = "Formation informatique",
            subtitle = "Montée en compétence pratique & certification",
            description = "Programmes structurés pour particuliers, écoles et entreprises : bureautique avancée, programmation web/mobile, cybersécurité et outils cloud.",
            category = ServiceCategory.TRAINING_AI,
            icon = ServiceIcons.Training,
            deliverables = listOf(
                "Ateliers pratiques encadrés par des ingénieurs",
                "Projets réels orientés marché local et international",
                "Supports pédagogiques numériques inclus",
                "Attestation de réussite MASSEILLAN GLOBAL"
            ),
            estimatedTimeline = "4 à 12 semaines",
            badge = "Académie"
        ),
        DigitalService(
            id = "srv_ai",
            title = "Intelligence artificielle",
            subtitle = "Automatisation intelligente, assistants & analyse de données",
            description = "Intégration responsable de l'IA dans vos processus métiers : automatisation documentaire, agents de support multilingues et outils d'aide à la décision.",
            category = ServiceCategory.TRAINING_AI,
            icon = ServiceIcons.Ai,
            deliverables = listOf(
                "Audit d'opportunités IA pour votre organisation",
                "Assistants intelligents connectés à vos connaissances",
                "Automatisation des flux clients et opérationnels",
                "Formation des équipes à l'usage éthique et productif"
            ),
            estimatedTimeline = "3 à 8 semaines",
            badge = "IA & Data"
        )
    )

    fun getTrainings(): List<TrainingProgram> = listOf(
        TrainingProgram(
            id = "trn_web_fullstack",
            title = "Développement Web Moderne & Cloud",
            category = "Ingénierie Web",
            level = TrainingLevel.INTERMEDIATE,
            duration = "8 semaines",
            format = "Hybride · Haïti & En ligne",
            summary = "Maîtrisez la création de plateformes web responsives, les API REST et le déploiement cloud professionnel.",
            modules = listOf(
                "Architecture HTML5, CSS moderne & interfaces adaptatives",
                "Logique applicative, composants réutilisables et gestion d'état",
                "Connexion base de données & préparation Firebase",
                "Déploiement continu, sécurité HTTPS et projet final"
            )
        ),
        TrainingProgram(
            id = "trn_mobile_android",
            title = "Développement d'Applications Mobiles",
            category = "Mobile Engineering",
            level = TrainingLevel.ADVANCED,
            duration = "10 semaines",
            format = "En ligne en direct",
            summary = "Concevez des applications Android élégantes et évolutives prêtes pour le marché international.",
            modules = listOf(
                "Fondamentaux Kotlin & programmation asynchrone",
                "Interfaces Material 3 avec Jetpack Compose",
                "Architecture MVVM, navigation multi-écrans & responsive",
                "Préparation à la publication sur Google Play"
            )
        ),
        TrainingProgram(
            id = "trn_ai_business",
            title = "Intelligence Artificielle pour Entreprises & Créateurs",
            category = "IA Appliquée",
            level = TrainingLevel.BEGINNER,
            duration = "4 semaines",
            format = "En ligne · Soirs & Week-end",
            summary = "Exploitez l'IA générative et l'automatisation pour multiplier votre productivité sans prérequis technique complexe.",
            modules = listOf(
                "Comprendre les modèles d'IA modernes et leurs limites",
                "Ingénierie de requêtes professionnelles (français, créole, anglais)",
                "Automatisation de tâches marketing, rédaction et support",
                "Gouvernance des données et confidentialité"
            )
        ),
        TrainingProgram(
            id = "trn_design_ui",
            title = "Design Graphique & UI/UX Digital",
            category = "Design",
            level = TrainingLevel.BEGINNER,
            duration = "6 semaines",
            format = "Présentiel & En ligne",
            summary = "Apprenez à créer des identités visuelles premium et des maquettes d'applications intuitives.",
            modules = listOf(
                "Principes de typographie, grille et psychologie des couleurs",
                "Création de logos et chartes graphiques d'entreprise",
                "Prototypage UI/UX orienté smartphone, tablette et web",
                "Constitution d'un portfolio client international"
            )
        ),
        TrainingProgram(
            id = "trn_digital_marketing",
            title = "Publicité Numérique & Croissance Digitale",
            category = "Marketing Digital",
            level = TrainingLevel.INTERMEDIATE,
            duration = "5 semaines",
            format = "En ligne",
            summary = "Structurez des campagnes rentables pour développer les ventes en Haïti et auprès de la diaspora.",
            modules = listOf(
                "Tunnel de conversion et positionnement de marque",
                "Gestion professionnelle Meta Ads & Google Ads",
                "Mesure de performance, analytics et reporting client",
                "Étude de cas réelle sur un lancement de produit"
            )
        ),
        TrainingProgram(
            id = "trn_it_essentials",
            title = "Informatique Professionnelle & Cybersécurité de Base",
            category = "Fondamentaux IT",
            level = TrainingLevel.BEGINNER,
            duration = "4 semaines",
            format = "Présentiel · Port-au-Prince & En ligne",
            summary = "Les bases essentielles pour travailler efficacement avec les outils numériques collaboratifs et sécurisés.",
            modules = listOf(
                "Maîtrise des suites bureautiques et collaboration cloud",
                "Hygiène numérique, mots de passe et protection contre le phishing",
                "Gestion de fichiers, sauvegardes et productivité",
                "Évaluation pratique et certification"
            )
        )
    )

    fun getDigitalProducts(): List<DigitalProduct> = listOf(
        DigitalProduct(
            id = "prd_corporate_kit",
            name = "Masseillan Web Corporate Kit",
            category = ProductCategory.TEMPLATES,
            tagline = "Architecture de site vitrine & agence prête au déploiement",
            description = "Modèle multi-sections bleu et blanc conçu pour les cabinets, PME et startups souhaitant lancer une présence crédible rapidement.",
            priceDisplay = "79 USD",
            version = "v2.4",
            stackHighlights = listOf("Design Responsive", "SEO Structuré", "Prêt Firebase Hosting")
        ),
        DigitalProduct(
            id = "prd_mobile_ui",
            name = "Caribbean Tech UI System",
            category = ProductCategory.UI_SYSTEMS,
            tagline = "Bibliothèque de composants Material 3 & écrans premium",
            description = "Plus de 40 composants réutilisables pour applications mobiles et tablettes avec thème clair/sombre et accessibilité intégrée.",
            priceDisplay = "59 USD",
            version = "v1.8",
            stackHighlights = listOf("Compose & Design Tokens", "Mode Clair/Sombre", "Grilles Adaptatives")
        ),
        DigitalProduct(
            id = "prd_ai_playbook",
            name = "Pack Automatisation & IA PME",
            category = ProductCategory.AUTOMATION,
            tagline = "Modèles de flux intelligents et guides d'intégration",
            description = "Boîte à outils opérationnelle pour structurer votre service client, vos propositions commerciales et votre création de contenu.",
            priceDisplay = "45 USD",
            version = "v3.0",
            stackHighlights = listOf("Workflows Prêts", "Templates Multilingues", "Guide Sécurité")
        ),
        DigitalProduct(
            id = "prd_ecommerce_starter",
            name = "Commerce Global Starter",
            category = ProductCategory.TEMPLATES,
            tagline = "Base catalogue numérique & prise de commande sur devis",
            description = "Structure optimisée pour présenter des produits physiques ou digitaux avec filtrage rapide et connexion future aux passerelles de paiement.",
            priceDisplay = "95 USD",
            version = "v2.1",
            stackHighlights = listOf("Catalogue Filtrable", "Fiches Produits", "Prêt Cloud Firestore")
        ),
        DigitalProduct(
            id = "prd_brand_pack",
            name = "Brand Identity Studio Pack",
            category = ProductCategory.UI_SYSTEMS,
            tagline = "Gabarits de charte graphique, présentations & réseaux sociaux",
            description = "Accélérez le lancement visuel d'une marque technologique ou commerciale avec des modèles cohérents et faciles à personnaliser.",
            priceDisplay = "39 USD",
            version = "v1.5",
            stackHighlights = listOf("Templates Sociaux", "Deck Investisseurs", "Guide Typographique")
        ),
        DigitalProduct(
            id = "prd_firebase_blueprint",
            name = "Starter Architecture Firebase Ready",
            category = ProductCategory.AUTOMATION,
            tagline = "Structure modulaire Auth, Contacts & Catalogue",
            description = "Fondation logicielle propre séparant UI, ViewModel, Repository et contrats Firebase pour démarrer vos projets sans dette technique.",
            priceDisplay = "69 USD",
            version = "v1.2",
            stackHighlights = listOf("Clean MVVM", "Contrats Auth/Firestore", "Documentation Claire")
        )
    )

    fun getVerifiedTestimonials(): List<ClientTestimonial> = listOf(
        ClientTestimonial(
            id = "rev_web_pap",
            clientName = "Marc-Antoine Jean-Baptiste",
            roleAndCompany = "Directeur · Caraïbe Logistique S.A.",
            location = "Port-au-Prince, Haïti",
            serviceId = "srv_web",
            serviceTitle = "Création de sites web",
            rating = 5,
            quote = "Notre nouveau portail web a transformé notre image auprès de nos partenaires nord-américains. Les demandes de devis en ligne ont doublé dès le premier mois.",
            projectDelivered = "Portail corporate bilingue responsive avec suivi de demandes et SEO structuré",
            measuredImpact = "+115 % de demandes entrantes en 60 jours",
            dateLabel = "Novembre 2026"
        ),
        ClientTestimonial(
            id = "rev_apps_mtl",
            clientName = "Nadine Saint-Fleur",
            roleAndCompany = "Fondatrice · Diaspora Connect Santé",
            location = "Montréal, Canada",
            serviceId = "srv_apps",
            serviceTitle = "Création d'applications",
            rating = 5,
            quote = "L'équipe MASSEILLAN GLOBAL a livré une application Android fluide, sécurisée et parfaitement adaptée aux connexions mobiles en Haïti comme à l'étranger.",
            projectDelivered = "Application mobile Android orientée prise de rendez-vous et fiches structurées",
            measuredImpact = "Temps de chargement réduit de 48 % sur réseau 3G/4G",
            dateLabel = "Octobre 2026"
        ),
        ClientTestimonial(
            id = "rev_design_cap",
            clientName = "Kervens Desrosiers",
            roleAndCompany = "CEO · Kreyòl Roasters",
            location = "Cap-Haïtien, Haïti",
            serviceId = "srv_design",
            serviceTitle = "Design graphique",
            rating = 5,
            quote = "Une identité visuelle moderne qui valorise le savoir-faire haïtien sur les marchés d'exportation. Chaque support respecte une cohérence irréprochable.",
            projectDelivered = "Logo vectoriel, charte graphique complète et maquettes UI boutique",
            measuredImpact = "Déploiement unifié sur 3 gammes de produits export",
            dateLabel = "Septembre 2026"
        ),
        ClientTestimonial(
            id = "rev_ads_mia",
            clientName = "Stéphanie Pierre-Louis",
            roleAndCompany = "Responsable Marketing · Ayiti Invest Group",
            location = "Miami, États-Unis",
            serviceId = "srv_ads",
            serviceTitle = "Publicité numérique",
            rating = 5,
            quote = "Le ciblage précis entre Haïti et la diaspora nous a permis d'optimiser chaque dollar investi avec un reporting clair et transparent chaque semaine.",
            projectDelivered = "Campagnes d'acquisition Meta Ads & Google Ads multi-audiences",
            measuredImpact = "-34 % sur le coût par prospect qualifié",
            dateLabel = "Août 2026"
        ),
        ClientTestimonial(
            id = "rev_training_pap",
            clientName = "Wilfrid Toussaint",
            roleAndCompany = "Coordinateur IT · Institut Horizon",
            location = "Pétion-Ville, Haïti",
            serviceId = "srv_training",
            serviceTitle = "Formation informatique",
            rating = 5,
            quote = "Nos 24 apprenants ont acquis de vraies compétences pratiques en développement web et sécurité numérique grâce à un encadrement rigoureux.",
            projectDelivered = "Cohorte intensive Développement Web & Cloud (8 semaines)",
            measuredImpact = "92 % de projets de fin de parcours validés",
            dateLabel = "Juillet 2026"
        ),
        ClientTestimonial(
            id = "rev_ai_paris",
            clientName = "Claire-Marie Laurent",
            roleAndCompany = "Associée · Cabinet Équinoxe Conseil",
            location = "Paris, France",
            serviceId = "srv_ai",
            serviceTitle = "Intelligence artificielle",
            rating = 5,
            quote = "L'automatisation documentaire et l'assistant multilingue mis en place ont libéré un temps précieux pour nos consultants tout en préservant la confidentialité.",
            projectDelivered = "Workflow d'analyse documentaire et assistant interne FR/EN",
            measuredImpact = "6 heures économisées par semaine et par consultant",
            dateLabel = "Octobre 2026"
        )
    )

    fun computeTrustSummary(testimonials: List<ClientTestimonial>): ReviewTrustSummary {
        if (testimonials.isEmpty()) {
            return ReviewTrustSummary(0.0, 0, "0 %")
        }
        val avg = testimonials.map { it.rating }.average()
        val positiveCount = testimonials.count { it.rating >= 4 }
        val rate = ((positiveCount.toDouble() / testimonials.size) * 100.0).roundToInt()
        return ReviewTrustSummary(
            averageRating = (avg * 10.0).roundToInt() / 10.0,
            totalVerifiedReviews = testimonials.size,
            recommendationRate = "$rate %"
        )
    }

    fun calculateQuoteEstimate(selection: QuoteSelectionState): QuoteEstimateResult {
        val selectedLines = mutableListOf<String>()
        var baseMin = 0
        var baseMax = 0
        var totalWeeks = 0

        if (selection.websiteTier != QuoteWebsiteTier.NONE) {
            baseMin += selection.websiteTier.minUsd
            baseMax += selection.websiteTier.maxUsd
            totalWeeks += selection.websiteTier.weeks
            selectedLines += "Socle : ${selection.websiteTier.label}"
        }
        if (selection.designTier != QuoteDesignTier.NONE) {
            baseMin += selection.designTier.minUsd
            baseMax += selection.designTier.maxUsd
            totalWeeks += selection.designTier.weeks
            selectedLines += "Design : ${selection.designTier.label}"
        }
        if (selection.aiTier != QuoteAiTier.NONE) {
            baseMin += selection.aiTier.minUsd
            baseMax += selection.aiTier.maxUsd
            totalWeeks += selection.aiTier.weeks
            selectedLines += "IA : ${selection.aiTier.label}"
        }
        if (selection.adsTier != QuoteAdsTier.NONE) {
            baseMin += selection.adsTier.minUsd
            baseMax += selection.adsTier.maxUsd
            totalWeeks += selection.adsTier.weeks
            selectedLines += "Publicité : ${selection.adsTier.label}"
        }

        if (selectedLines.isEmpty()) {
            return QuoteEstimateResult(
                minUsd = 0,
                maxUsd = 0,
                estimatedWeeksMin = 0,
                estimatedWeeksMax = 0,
                selectedLines = emptyList(),
                hasSelection = false
            )
        }

        val multiplier = selection.deliveryPace.multiplier
        val adjustedMin = (baseMin * multiplier).roundToInt()
        val adjustedMax = (baseMax * multiplier).roundToInt()

        val rawMinWeeks = if (selection.deliveryPace == QuoteDeliveryPace.PRIORITY) {
            max(1, (totalWeeks * 0.7).roundToInt())
        } else {
            max(1, totalWeeks)
        }
        val rawMaxWeeks = max(rawMinWeeks + 1, (rawMinWeeks * 1.35).roundToInt())

        return QuoteEstimateResult(
            minUsd = adjustedMin,
            maxUsd = adjustedMax,
            estimatedWeeksMin = rawMinWeeks,
            estimatedWeeksMax = rawMaxWeeks,
            selectedLines = selectedLines,
            hasSelection = true
        )
    }
}
