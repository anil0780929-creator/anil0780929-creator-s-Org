package com.clearflow.tankcare.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.clearflow.tankcare.R
import com.clearflow.tankcare.ui.components.ApproachSection
import com.clearflow.tankcare.ui.components.ClearFlowFooter
import com.clearflow.tankcare.ui.components.ClearFlowSection
import com.clearflow.tankcare.ui.components.ClearFlowTopBarAndHeader
import com.clearflow.tankcare.ui.components.ContactAndQuoteSection
import com.clearflow.tankcare.ui.components.FaqsSection
import com.clearflow.tankcare.ui.components.HeroSection
import com.clearflow.tankcare.ui.components.ProcessSection
import com.clearflow.tankcare.ui.components.ServiceRibbon
import com.clearflow.tankcare.ui.components.ServicesSection
import kotlinx.coroutines.launch

@Composable
fun ClearFlowScreen(viewModel: ClearFlowViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.snackbarMessage) {
        val message = uiState.snackbarMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearSnackbar()
        }
    }

    val scrollToSection: (ClearFlowSection) -> Unit = { section ->
        val index = when (section) {
            ClearFlowSection.TOP -> 0
            ClearFlowSection.SERVICES -> 2
            ClearFlowSection.PROCESS -> 3
            ClearFlowSection.APPROACH -> 4
            ClearFlowSection.FAQS -> 5
            ClearFlowSection.CONTACT -> 6
        }
        coroutineScope.launch {
            listState.animateScrollToItem(index)
        }
    }

    val launchDialer: () -> Unit = {
        val phoneUri = context.getString(R.string.contact_phone_uri)
        launchSafeIntent(context, Intent(Intent.ACTION_DIAL, Uri.parse(phoneUri))) {
            coroutineScope.launch {
                snackbarHostState.showSnackbar("Call ${context.getString(R.string.contact_phone_display)}")
            }
        }
    }

    val launchWhatsApp: (String?) -> Unit = { customMessage ->
        val url = if (customMessage.isNullOrBlank()) {
            context.getString(R.string.whatsapp_quote_uri)
        } else {
            "https://wa.me/916300602502?text=${Uri.encode(customMessage)}"
        }
        launchSafeIntent(context, Intent(Intent.ACTION_VIEW, Uri.parse(url))) {
            coroutineScope.launch {
                snackbarHostState.showSnackbar("WhatsApp unavailable — please call ${context.getString(R.string.contact_phone_display)}")
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val isWideLayout = maxWidth >= 720.dp

            Column(modifier = Modifier.fillMaxSize()) {
                ClearFlowTopBarAndHeader(
                    isWideLayout = isWideLayout,
                    menuExpanded = uiState.menuExpanded,
                    onToggleMenu = viewModel::toggleMenu,
                    onCloseMenu = viewModel::closeMenu,
                    onCallClick = launchDialer,
                    onNavigateSection = scrollToSection
                )

                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize()
                ) {
                    item(key = "hero") {
                        HeroSection(
                            onRequestQuoteClick = { scrollToSection(ClearFlowSection.CONTACT) },
                            onExploreServicesClick = { scrollToSection(ClearFlowSection.SERVICES) }
                        )
                    }
                    item(key = "ribbon") {
                        ServiceRibbon(isWideLayout = isWideLayout)
                    }
                    item(key = "services") {
                        ServicesSection(
                            isWideLayout = isWideLayout,
                            onAskServiceClick = { service ->
                                viewModel.preselectService(service.formServiceType)
                                scrollToSection(ClearFlowSection.CONTACT)
                            }
                        )
                    }
                    item(key = "process") {
                        ProcessSection(isWideLayout = isWideLayout)
                    }
                    item(key = "approach") {
                        ApproachSection(
                            isWideLayout = isWideLayout,
                            onTalkClick = { scrollToSection(ClearFlowSection.CONTACT) }
                        )
                    }
                    item(key = "faqs") {
                        FaqsSection(
                            isWideLayout = isWideLayout,
                            expandedFaqIndex = uiState.expandedFaqIndex,
                            onToggleFaq = viewModel::toggleFaq,
                            onAskDirectlyClick = { scrollToSection(ClearFlowSection.CONTACT) }
                        )
                    }
                    item(key = "contact") {
                        ContactAndQuoteSection(
                            isWideLayout = isWideLayout,
                            formInput = uiState.formInput,
                            errors = uiState.errors,
                            isSubmitting = uiState.isSubmitting,
                            savedLeads = uiState.savedLeads,
                            onNameChange = viewModel::updateName,
                            onPhoneChange = viewModel::updatePhone,
                            onEmailChange = viewModel::updateEmail,
                            onLocationChange = viewModel::updateLocation,
                            onServiceTypeChange = viewModel::updateServiceType,
                            onPropertyTypeChange = viewModel::updatePropertyType,
                            onMessageChange = viewModel::updateMessage,
                            onSubmitClick = viewModel::submitQuoteRequest,
                            onCallClick = launchDialer,
                            onWhatsAppClick = launchWhatsApp,
                            onDeleteSavedLead = viewModel::deleteSavedLead
                        )
                    }
                    item(key = "footer") {
                        ClearFlowFooter(
                            isWideLayout = isWideLayout,
                            onBackToTopClick = { scrollToSection(ClearFlowSection.TOP) }
                        )
                    }
                }
            }
        }
    }
}

private fun launchSafeIntent(
    context: Context,
    intent: Intent,
    onUnavailable: () -> Unit
) {
    try {
        context.startActivity(intent)
    } catch (_: Exception) {
        onUnavailable()
    }
}
