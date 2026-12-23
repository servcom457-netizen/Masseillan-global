package com.example

import com.example.data.model.NavDestination
import com.example.data.model.ProductCategory
import com.example.data.model.QuoteAdsTier
import com.example.data.model.QuoteAiTier
import com.example.data.model.QuoteDeliveryPace
import com.example.data.model.QuoteDesignTier
import com.example.data.model.QuoteWebsiteTier
import com.example.data.model.ServiceCategory
import com.example.ui.state.MainViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun servicesFilteringByCategoryAndSearchWorksInRealTime() {
        val viewModel = MainViewModel()
        assertEquals(6, viewModel.uiState.value.filteredServices.size)

        viewModel.selectServiceCategory(ServiceCategory.ENGINEERING)
        assertEquals(2, viewModel.uiState.value.filteredServices.size)

        viewModel.updateServiceSearchQuery("applications")
        assertEquals(1, viewModel.uiState.value.filteredServices.size)
        assertEquals("srv_apps", viewModel.uiState.value.filteredServices.first().id)

        viewModel.clearServiceFilters()
        assertEquals(6, viewModel.uiState.value.filteredServices.size)
    }

    @Test
    fun productsFilteringAndDetailModalFlowWorks() {
        val viewModel = MainViewModel()
        viewModel.selectProductCategory(ProductCategory.UI_SYSTEMS)
        assertEquals(2, viewModel.uiState.value.filteredProducts.size)

        viewModel.updateProductSearchQuery("Caribbean")
        assertEquals(1, viewModel.uiState.value.filteredProducts.size)

        val product = viewModel.uiState.value.filteredProducts.first()
        viewModel.openProductDetail(product)
        assertNotNull(viewModel.uiState.value.selectedProductDetail)

        viewModel.requestContactWithSubject("Licence — ${product.name}")
        assertEquals(NavDestination.CONTACT, viewModel.uiState.value.currentDestination)
        assertNull(viewModel.uiState.value.selectedProductDetail)
    }

    @Test
    fun verifiedTestimonialsFilterAndDetailModalWork() {
        val viewModel = MainViewModel()
        assertEquals(6, viewModel.uiState.value.filteredTestimonials.size)
        assertEquals(5.0, viewModel.uiState.value.trustSummary.averageRating, 0.01)

        viewModel.selectReviewServiceFilter("srv_ai")
        assertEquals(1, viewModel.uiState.value.filteredTestimonials.size)
        val aiReview = viewModel.uiState.value.filteredTestimonials.first()
        assertEquals("srv_ai", aiReview.serviceId)

        viewModel.openTestimonialDetail(aiReview)
        assertNotNull(viewModel.uiState.value.selectedTestimonialDetail)

        assertTrue(viewModel.navigateBack())
        assertNull(viewModel.uiState.value.selectedTestimonialDetail)
    }

    @Test
    fun interactiveQuoteCalculatorComputesEstimateAndPopulatesContactForm() {
        val viewModel = MainViewModel()
        viewModel.updateQuoteWebsite(QuoteWebsiteTier.ECOMMERCE)
        viewModel.updateQuoteDesign(QuoteDesignTier.FULL_UI_UX)
        viewModel.updateQuoteAi(QuoteAiTier.ASSISTANT)
        viewModel.updateQuoteAds(QuoteAdsTier.LAUNCH_PACK)
        viewModel.updateQuotePace(QuoteDeliveryPace.PRIORITY)

        val estimate = viewModel.uiState.value.quoteEstimate
        assertTrue(estimate.hasSelection)
        assertTrue(estimate.minUsd > 0)
        assertTrue(estimate.maxUsd > estimate.minUsd)
        assertEquals(4, estimate.selectedLines.size)

        viewModel.applyQuoteToContactForm()
        assertEquals(NavDestination.CONTACT, viewModel.uiState.value.currentDestination)
        assertTrue(viewModel.uiState.value.contactForm.subject.contains("Estimation devis"))
        assertTrue(viewModel.uiState.value.contactForm.message.contains("Site e-commerce"))
    }

    @Test
    fun authValidationRequiresValidInputsWithoutSimulatingLogin() = runTest {
        val viewModel = MainViewModel()
        viewModel.setAuthMode(true)
        viewModel.updateAuthField(
            fullName = "Jean Masseillan",
            email = "jean@example.com",
            password = "SecurePassword123",
            confirmPassword = "DifferentPassword"
        )
        viewModel.submitAuthForm()
        assertTrue(viewModel.uiState.value.authForm.isFeedbackError)

        viewModel.updateAuthField(confirmPassword = "SecurePassword123")
        viewModel.submitAuthForm()
        advanceUntilIdle()
        assertFalse(viewModel.uiState.value.authForm.isFeedbackError)
        assertTrue(
            viewModel.uiState.value.authForm.feedbackMessage.orEmpty().contains("Firebase Authentication")
        )
    }
}
