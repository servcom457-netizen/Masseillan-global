package com.example.data.firebase

/**
 * Contrats d'architecture préparés pour la future intégration Firebase
 * (Firebase Authentication + Cloud Firestore) sans simulation d'authentification
 * ou de paiement réel dans cette première version.
 */
data class FirebaseReadinessStatus(
    val isFirebaseConnected: Boolean = false,
    val plannedAuthProviders: List<String> = listOf("Email / Mot de passe", "Google Sign-In (Credential Manager)"),
    val plannedFirestoreCollections: List<String> = listOf(
        "users/{uid}",
        "contact_requests/{requestId}",
        "quote_estimates/{estimateId}",
        "verified_reviews/{reviewId}",
        "training_enrollments/{enrollmentId}",
        "product_inquiries/{inquiryId}"
    ),
    val securityNote: String = "Aucune session, aucun avis ou paiement n'est simulé. Les formulaires, devis indicatifs et avis vérifiés sont structurés pour se synchroniser directement avec Cloud Firestore dès l'activation de Firebase."
)

sealed interface GatewayResult {
    data class ReadyForFirebaseSync(
        val referenceCode: String,
        val summary: String
    ) : GatewayResult

    data class ValidationFailed(
        val message: String
    ) : GatewayResult
}

data class ContactInquiryPayload(
    val fullName: String,
    val email: String,
    val organization: String,
    val subject: String,
    val message: String
)

data class AuthCredentialsPayload(
    val fullName: String = "",
    val email: String,
    val password: String,
    val isRegistration: Boolean
)

interface FirebaseAuthGateway {
    fun getReadinessStatus(): FirebaseReadinessStatus
    suspend fun submitAuthenticationIntent(payload: AuthCredentialsPayload): GatewayResult
}

interface FirebaseContactGateway {
    suspend fun prepareContactSubmission(payload: ContactInquiryPayload): GatewayResult
}

/**
 * Implémentation transparente prête à être remplacée par FirebaseAuth / FirebaseFirestore
 * dès l'ajout de google-services.json et l'activation des dépendances Firebase.
 */
class PreparedFirebaseGateway : FirebaseAuthGateway, FirebaseContactGateway {

    override fun getReadinessStatus(): FirebaseReadinessStatus = FirebaseReadinessStatus()

    override suspend fun submitAuthenticationIntent(payload: AuthCredentialsPayload): GatewayResult {
        if (payload.email.isBlank() || !payload.email.contains("@")) {
            return GatewayResult.ValidationFailed("Veuillez saisir une adresse e-mail valide.")
        }
        if (payload.password.length < 8) {
            return GatewayResult.ValidationFailed("Le mot de passe doit contenir au moins 8 caractères.")
        }
        if (payload.isRegistration && payload.fullName.trim().length < 2) {
            return GatewayResult.ValidationFailed("Veuillez indiquer votre nom complet.")
        }

        val actionLabel = if (payload.isRegistration) "d'inscription" else "de connexion"
        return GatewayResult.ReadyForFirebaseSync(
            referenceCode = "FB-AUTH-READY",
            summary = "Validation client réussie pour votre demande $actionLabel (${payload.email}). " +
                "L'authentification réelle s'activera automatiquement dès la connexion à Firebase Authentication."
        )
    }

    override suspend fun prepareContactSubmission(payload: ContactInquiryPayload): GatewayResult {
        if (payload.fullName.isBlank()) {
            return GatewayResult.ValidationFailed("Votre nom complet est requis.")
        }
        if (payload.email.isBlank() || !payload.email.contains("@")) {
            return GatewayResult.ValidationFailed("Veuillez saisir une adresse e-mail valide.")
        }
        if (payload.message.trim().length < 10) {
            return GatewayResult.ValidationFailed("Décrivez votre besoin en au moins 10 caractères.")
        }

        val shortCode = "MG-${(1000..9999).random()}"
        return GatewayResult.ReadyForFirebaseSync(
            referenceCode = shortCode,
            summary = "Demande préparée ($shortCode) pour « ${payload.subject} ». " +
                "Elle est prête pour la synchronisation Cloud Firestore vers l'équipe MASSEILLAN GLOBAL."
        )
    }
}
