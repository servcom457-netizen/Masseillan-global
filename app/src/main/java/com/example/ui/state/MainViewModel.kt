package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.firebase.AuthCredentialsPayload
import com.example.data.firebase.ContactInquiryPayload
import com.example.data.firebase.FirebaseReadinessStatus
import com.example.data.firebase.GatewayResult
import com.example.data.firebase.PreparedFirebaseGateway
import com.example.data.model.ClientTestimonial
import com.example.data.model.CompanyMetric
import com.example.data.model.CompanyPillar
import com.example.data.model.DigitalProduct
import com.example.data.model.DigitalService
import com.example.data.model.NavDestination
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
import com.example.data.model.TrainingLevel
import com.example.data.model.TrainingProgram
import com.example.data.repository.MasseillanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ContactFormState(
    val fullName: String = "",
    val email: String = "",
    val organization: String = "",
    val subject: String = "Demande de devis — Services numériques",
    val message: String = "",
    val feedbackMessage: String? = null,
    val isFeedbackError: Boolean = false
)

data class AuthFormState(
    val isRegisterMode: Boolean = false,
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val feedbackMessage: String? = null,
    val isFeedbackError: Boolean = false
)

data class MainUiState(
    val currentDestination: NavDestination = NavDestination.HOME,
    val navigationHistory: List<NavDestination> = emptyList(),
    val isDarkTheme: Boolean = false,
    val metrics: List<CompanyMetric> = emptyList(),
    val pillars: List<CompanyPillar> = emptyList(),
    val services: List<DigitalService> = emptyList(),
    val selectedServiceCategory: ServiceCategory = ServiceCategory.ALL,
    val serviceSearchQuery: String = "",
    val selectedServiceDetail: DigitalService? = null,
    val trainings: List<TrainingProgram> = emptyList(),
    val selectedTrainingLevel: TrainingLevel = TrainingLevel.ALL,
    val selectedTrainingDetail: TrainingProgram? = null,
    val products: List<DigitalProduct> = emptyList(),
    val selectedProductCategory: ProductCategory = ProductCategory.ALL,
    val productSearchQuery: String = "",
    val selectedProductDetail: DigitalProduct? = null,
    val testimonials: List<ClientTestimonial> = emptyList(),
    val trustSummary: ReviewTrustSummary = ReviewTrustSummary(0.0, 0, "0 %"),
    val selectedReviewServiceId: String? = null,
    val selectedTestimonialDetail: ClientTestimonial? = null,
    val quoteSelection: QuoteSelectionState = QuoteSelectionState(),
    val quoteEstimate: QuoteEstimateResult = QuoteEstimateResult(0, 0, 0, 0, emptyList(), false),
    val contactForm: ContactFormState = ContactFormState(),
    val authForm: AuthFormState = AuthFormState(),
    val firebaseReadiness: FirebaseReadinessStatus = FirebaseReadinessStatus()
) {
    val filteredServices: List<DigitalService>
        get() {
            val query = serviceSearchQuery.trim()
            return services.filter { service ->
                val matchesCategory = selectedServiceCategory == ServiceCategory.ALL ||
                    service.category == selectedServiceCategory
                val matchesQuery = query.isEmpty() ||
                    service.title.contains(query, ignoreCase = true) ||
                    service.subtitle.contains(query, ignoreCase = true) ||
                    service.description.contains(query, ignoreCase = true) ||
                    service.badge.contains(query, ignoreCase = true) ||
                    service.deliverables.any { it.contains(query, ignoreCase = true) }
                matchesCategory && matchesQuery
            }
        }

    val filteredTrainings: List<TrainingProgram>
        get() = if (selectedTrainingLevel == TrainingLevel.ALL) {
            trainings
        } else {
            trainings.filter { it.level == selectedTrainingLevel }
        }

    val filteredProducts: List<DigitalProduct>
        get() {
            val query = productSearchQuery.trim()
            return products.filter { product ->
                val matchesCategory = selectedProductCategory == ProductCategory.ALL ||
                    product.category == selectedProductCategory
                val matchesQuery = query.isEmpty() ||
                    product.name.contains(query, ignoreCase = true) ||
                    product.tagline.contains(query, ignoreCase = true) ||
                    product.description.contains(query, ignoreCase = true) ||
                    product.stackHighlights.any { it.contains(query, ignoreCase = true) }
                matchesCategory && matchesQuery
            }
        }

    val filteredTestimonials: List<ClientTestimonial>
        get() = if (selectedReviewServiceId == null) {
            testimonials
        } else {
            testimonials.filter { it.serviceId == selectedReviewServiceId }
        }
}

class MainViewModel(
    private val repository: MasseillanRepository = MasseillanRepository(),
    private val firebaseGateway: PreparedFirebaseGateway = PreparedFirebaseGateway()
) : ViewModel() {

    private val initialTestimonials = repository.getVerifiedTestimonials()
    private val initialQuoteSelection = QuoteSelectionState()

    private val _uiState = MutableStateFlow(
        MainUiState(
            metrics = repository.getCompanyMetrics(),
            pillars = repository.getCompanyPillars(),
            services = repository.getDigitalServices(),
            trainings = repository.getTrainings(),
            products = repository.getDigitalProducts(),
            testimonials = initialTestimonials,
            trustSummary = repository.computeTrustSummary(initialTestimonials),
            quoteSelection = initialQuoteSelection,
            quoteEstimate = repository.calculateQuoteEstimate(initialQuoteSelection),
            firebaseReadiness = firebaseGateway.getReadinessStatus()
        )
    )
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun navigateTo(destination: NavDestination) {
        _uiState.update { state ->
            if (state.currentDestination == destination) {
                state
            } else {
                state.copy(
                    currentDestination = destination,
                    navigationHistory = state.navigationHistory + state.currentDestination,
                    selectedServiceDetail = null,
                    selectedTrainingDetail = null,
                    selectedProductDetail = null,
                    selectedTestimonialDetail = null
                )
            }
        }
    }

    fun navigateBack(): Boolean {
        val currentState = _uiState.value
        if (currentState.selectedServiceDetail != null ||
            currentState.selectedTrainingDetail != null ||
            currentState.selectedProductDetail != null ||
            currentState.selectedTestimonialDetail != null
        ) {
            dismissDetails()
            return true
        }
        val history = currentState.navigationHistory
        if (history.isNotEmpty()) {
            val previous = history.last()
            _uiState.update {
                it.copy(
                    currentDestination = previous,
                    navigationHistory = history.dropLast(1)
                )
            }
            return true
        }
        if (currentState.currentDestination != NavDestination.HOME) {
            _uiState.update { it.copy(currentDestination = NavDestination.HOME) }
            return true
        }
        return false
    }

    fun toggleTheme() {
        _uiState.update { it.copy(isDarkTheme = !it.isDarkTheme) }
    }

    fun selectServiceCategory(category: ServiceCategory) {
        _uiState.update { it.copy(selectedServiceCategory = category) }
    }

    fun updateServiceSearchQuery(query: String) {
        _uiState.update { it.copy(serviceSearchQuery = query) }
    }

    fun clearServiceFilters() {
        _uiState.update {
            it.copy(
                selectedServiceCategory = ServiceCategory.ALL,
                serviceSearchQuery = ""
            )
        }
    }

    fun selectTrainingLevel(level: TrainingLevel) {
        _uiState.update { it.copy(selectedTrainingLevel = level) }
    }

    fun selectProductCategory(category: ProductCategory) {
        _uiState.update { it.copy(selectedProductCategory = category) }
    }

    fun updateProductSearchQuery(query: String) {
        _uiState.update { it.copy(productSearchQuery = query) }
    }

    fun clearProductFilters() {
        _uiState.update {
            it.copy(
                selectedProductCategory = ProductCategory.ALL,
                productSearchQuery = ""
            )
        }
    }

    fun selectReviewServiceFilter(serviceId: String?) {
        _uiState.update { it.copy(selectedReviewServiceId = serviceId) }
    }

    fun openServiceDetail(service: DigitalService) {
        _uiState.update { it.copy(selectedServiceDetail = service) }
    }

    fun openTrainingDetail(training: TrainingProgram) {
        _uiState.update { it.copy(selectedTrainingDetail = training) }
    }

    fun openProductDetail(product: DigitalProduct) {
        _uiState.update { it.copy(selectedProductDetail = product) }
    }

    fun openTestimonialDetail(testimonial: ClientTestimonial) {
        _uiState.update { it.copy(selectedTestimonialDetail = testimonial) }
    }

    fun dismissDetails() {
        _uiState.update {
            it.copy(
                selectedServiceDetail = null,
                selectedTrainingDetail = null,
                selectedProductDetail = null,
                selectedTestimonialDetail = null
            )
        }
    }

    // --- Actions du calculateur de devis ---
    fun updateQuoteWebsite(tier: QuoteWebsiteTier) {
        updateQuoteSelection { it.copy(websiteTier = tier) }
    }

    fun updateQuoteDesign(tier: QuoteDesignTier) {
        updateQuoteSelection { it.copy(designTier = tier) }
    }

    fun updateQuoteAi(tier: QuoteAiTier) {
        updateQuoteSelection { it.copy(aiTier = tier) }
    }

    fun updateQuoteAds(tier: QuoteAdsTier) {
        updateQuoteSelection { it.copy(adsTier = tier) }
    }

    fun updateQuotePace(pace: QuoteDeliveryPace) {
        updateQuoteSelection { it.copy(deliveryPace = pace) }
    }

    fun resetQuoteSelection() {
        updateQuoteSelection { QuoteSelectionState() }
    }

    private fun updateQuoteSelection(transform: (QuoteSelectionState) -> QuoteSelectionState) {
        _uiState.update { state ->
            val updatedSelection = transform(state.quoteSelection)
            state.copy(
                quoteSelection = updatedSelection,
                quoteEstimate = repository.calculateQuoteEstimate(updatedSelection)
            )
        }
    }

    fun applyQuoteToContactForm() {
        val currentState = _uiState.value
        val estimate = currentState.quoteEstimate
        val summary = estimate.toFormattedContactSummary(currentState.quoteSelection.deliveryPace)
        val subject = if (estimate.hasSelection) {
            "Estimation devis (${estimate.minUsd} $ – ${estimate.maxUsd} $ USD)"
        } else {
            "Demande de devis — Services numériques"
        }
        requestContactWithSubject(subject = subject, prefilledMessage = summary)
    }

    fun requestContactWithSubject(subject: String, prefilledMessage: String = "") {
        _uiState.update { state ->
            state.copy(
                currentDestination = NavDestination.CONTACT,
                navigationHistory = if (state.currentDestination != NavDestination.CONTACT) {
                    state.navigationHistory + state.currentDestination
                } else {
                    state.navigationHistory
                },
                selectedServiceDetail = null,
                selectedTrainingDetail = null,
                selectedProductDetail = null,
                selectedTestimonialDetail = null,
                contactForm = state.contactForm.copy(
                    subject = subject,
                    message = prefilledMessage.ifBlank { state.contactForm.message },
                    feedbackMessage = null
                )
            )
        }
    }

    fun updateContactField(
        fullName: String? = null,
        email: String? = null,
        organization: String? = null,
        subject: String? = null,
        message: String? = null
    ) {
        _uiState.update { state ->
            state.copy(
                contactForm = state.contactForm.copy(
                    fullName = fullName ?: state.contactForm.fullName,
                    email = email ?: state.contactForm.email,
                    organization = organization ?: state.contactForm.organization,
                    subject = subject ?: state.contactForm.subject,
                    message = message ?: state.contactForm.message,
                    feedbackMessage = null
                )
            )
        }
    }

    fun submitContactForm() {
        val form = _uiState.value.contactForm
        viewModelScope.launch {
            val result = firebaseGateway.prepareContactSubmission(
                ContactInquiryPayload(
                    fullName = form.fullName.trim(),
                    email = form.email.trim(),
                    organization = form.organization.trim(),
                    subject = form.subject.trim(),
                    message = form.message.trim()
                )
            )
            _uiState.update { state ->
                when (result) {
                    is GatewayResult.ReadyForFirebaseSync -> state.copy(
                        contactForm = state.contactForm.copy(
                            feedbackMessage = result.summary,
                            isFeedbackError = false
                        )
                    )
                    is GatewayResult.ValidationFailed -> state.copy(
                        contactForm = state.contactForm.copy(
                            feedbackMessage = result.message,
                            isFeedbackError = true
                        )
                    )
                }
            }
        }
    }

    fun setAuthMode(isRegister: Boolean) {
        _uiState.update { state ->
            state.copy(
                authForm = state.authForm.copy(
                    isRegisterMode = isRegister,
                    feedbackMessage = null
                )
            )
        }
    }

    fun updateAuthField(
        fullName: String? = null,
        email: String? = null,
        password: String? = null,
        confirmPassword: String? = null
    ) {
        _uiState.update { state ->
            state.copy(
                authForm = state.authForm.copy(
                    fullName = fullName ?: state.authForm.fullName,
                    email = email ?: state.authForm.email,
                    password = password ?: state.authForm.password,
                    confirmPassword = confirmPassword ?: state.authForm.confirmPassword,
                    feedbackMessage = null
                )
            )
        }
    }

    fun submitAuthForm() {
        val form = _uiState.value.authForm
        if (form.isRegisterMode && form.password != form.confirmPassword) {
            _uiState.update { state ->
                state.copy(
                    authForm = state.authForm.copy(
                        feedbackMessage = "Les mots de passe ne correspondent pas.",
                        isFeedbackError = true
                    )
                )
            }
            return
        }

        viewModelScope.launch {
            val result = firebaseGateway.submitAuthenticationIntent(
                AuthCredentialsPayload(
                    fullName = form.fullName.trim(),
                    email = form.email.trim(),
                    password = form.password,
                    isRegistration = form.isRegisterMode
                )
            )
            _uiState.update { state ->
                when (result) {
                    is GatewayResult.ReadyForFirebaseSync -> state.copy(
                        authForm = state.authForm.copy(
                            feedbackMessage = result.summary,
                            isFeedbackError = false
                        )
                    )
                    is GatewayResult.ValidationFailed -> state.copy(
                        authForm = state.authForm.copy(
                            feedbackMessage = result.message,
                            isFeedbackError = true
                        )
                    )
                }
            }
        }
    }
}
