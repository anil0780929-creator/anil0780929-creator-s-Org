package com.clearflow.tankcare.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clearflow.tankcare.R
import com.clearflow.tankcare.data.local.LeadEntity
import com.clearflow.tankcare.data.model.ClearFlowContent
import com.clearflow.tankcare.data.repository.LeadFormInput
import com.clearflow.tankcare.data.repository.LeadValidationErrors
import com.clearflow.tankcare.ui.theme.ClearFlowTheme
import com.clearflow.tankcare.ui.theme.DmSerifDisplayFamily
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ContactAndQuoteSection(
    isWideLayout: Boolean,
    formInput: LeadFormInput,
    errors: LeadValidationErrors,
    isSubmitting: Boolean,
    savedLeads: List<LeadEntity>,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onServiceTypeChange: (String) -> Unit,
    onPropertyTypeChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onCallClick: () -> Unit,
    onWhatsAppClick: (String?) -> Unit,
    onDeleteSavedLead: (Long) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ClearFlowTheme.colors.contactSectionBg)
            .padding(horizontal = 20.dp, vertical = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val containerModifier = Modifier
            .widthIn(max = 1200.dp)
            .fillMaxWidth()

        if (isWideLayout) {
            Row(
                modifier = containerModifier,
                horizontalArrangement = Arrangement.spacedBy(48.dp),
                verticalAlignment = Alignment.Top
            ) {
                ContactIntroColumn(modifier = Modifier.weight(0.85f))
                ContactDetailsAndFormColumn(
                    isWideLayout = true,
                    formInput = formInput,
                    errors = errors,
                    isSubmitting = isSubmitting,
                    savedLeads = savedLeads,
                    onNameChange = onNameChange,
                    onPhoneChange = onPhoneChange,
                    onEmailChange = onEmailChange,
                    onLocationChange = onLocationChange,
                    onServiceTypeChange = onServiceTypeChange,
                    onPropertyTypeChange = onPropertyTypeChange,
                    onMessageChange = onMessageChange,
                    onSubmitClick = onSubmitClick,
                    onCallClick = onCallClick,
                    onWhatsAppClick = onWhatsAppClick,
                    onDeleteSavedLead = onDeleteSavedLead,
                    modifier = Modifier.weight(1.15f)
                )
            }
        } else {
            Column(
                modifier = containerModifier,
                verticalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                ContactIntroColumn(modifier = Modifier.fillMaxWidth())
                ContactDetailsAndFormColumn(
                    isWideLayout = false,
                    formInput = formInput,
                    errors = errors,
                    isSubmitting = isSubmitting,
                    savedLeads = savedLeads,
                    onNameChange = onNameChange,
                    onPhoneChange = onPhoneChange,
                    onEmailChange = onEmailChange,
                    onLocationChange = onLocationChange,
                    onServiceTypeChange = onServiceTypeChange,
                    onPropertyTypeChange = onPropertyTypeChange,
                    onMessageChange = onMessageChange,
                    onSubmitClick = onSubmitClick,
                    onCallClick = onCallClick,
                    onWhatsAppClick = onWhatsAppClick,
                    onDeleteSavedLead = onDeleteSavedLead,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun ContactIntroColumn(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        SectionEyebrow(
            text = stringResource(R.string.contact_eyebrow),
            textColor = ClearFlowTheme.colors.contactSectionFg
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = stringResource(R.string.contact_title),
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 42.sp, lineHeight = 46.sp),
            color = ClearFlowTheme.colors.contactSectionFg
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = stringResource(R.string.contact_body),
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
            color = ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.85f)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ContactDetailsAndFormColumn(
    isWideLayout: Boolean,
    formInput: LeadFormInput,
    errors: LeadValidationErrors,
    isSubmitting: Boolean,
    savedLeads: List<LeadEntity>,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onServiceTypeChange: (String) -> Unit,
    onPropertyTypeChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onCallClick: () -> Unit,
    onWhatsAppClick: (String?) -> Unit,
    onDeleteSavedLead: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Call / WhatsApp card
        Surface(
            color = ClearFlowTheme.colors.contactCardBg,
            shape = RoundedCornerShape(5.dp),
            border = BorderStroke(
                1.dp,
                ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.27f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(22.dp)) {
                Text(
                    text = stringResource(R.string.contact_call_whatsapp_label),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = ClearFlowTheme.colors.accent
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.contact_phone_display),
                    fontFamily = DmSerifDisplayFamily,
                    fontSize = 28.sp,
                    color = ClearFlowTheme.colors.contactSectionFg,
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .clickable(onClick = onCallClick)
                        .padding(vertical = 2.dp)
                        .testTag("contact_phone_link")
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.contact_details_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.78f)
                )
                Spacer(modifier = Modifier.height(18.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onCallClick,
                        shape = MaterialTheme.shapes.small,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ClearFlowTheme.colors.contactSectionFg,
                            contentColor = MaterialTheme.colorScheme.primary
                        ),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("contact_call_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.action_call),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp)
                        )
                    }

                    OutlinedButton(
                        onClick = { onWhatsAppClick(null) },
                        shape = MaterialTheme.shapes.small,
                        border = BorderStroke(
                            1.dp,
                            ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.55f)
                        ),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = ClearFlowTheme.colors.contactSectionFg
                        ),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("contact_whatsapp_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.action_whatsapp),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp)
                        )
                    }
                }
            }
        }

        // Request a Quote Form Card
        Surface(
            color = ClearFlowTheme.colors.contactCardBg,
            shape = RoundedCornerShape(5.dp),
            border = BorderStroke(
                1.dp,
                ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.27f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.form_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = ClearFlowTheme.colors.contactSectionFg
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.form_subtitle),
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                        color = ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.8f)
                    )
                }

                if (isWideLayout) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LeadTextField(
                            label = "Name *",
                            value = formInput.name,
                            onValueChange = onNameChange,
                            placeholder = "Your name",
                            error = errors.name,
                            enabled = !isSubmitting,
                            testTag = "lead_name_input",
                            modifier = Modifier.weight(1f)
                        )
                        LeadTextField(
                            label = "Phone *",
                            value = formInput.phone,
                            onValueChange = onPhoneChange,
                            placeholder = "+91 98765 43210",
                            error = errors.phone,
                            enabled = !isSubmitting,
                            keyboardType = KeyboardType.Phone,
                            testTag = "lead_phone_input",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LeadTextField(
                            label = "Email",
                            value = formInput.email,
                            onValueChange = onEmailChange,
                            placeholder = "your@email.com",
                            error = errors.email,
                            enabled = !isSubmitting,
                            keyboardType = KeyboardType.Email,
                            testTag = "lead_email_input",
                            modifier = Modifier.weight(1f)
                        )
                        LeadTextField(
                            label = "Location *",
                            value = formInput.location,
                            onValueChange = onLocationChange,
                            placeholder = "Area, City (e.g., Gachibowli, Hyderabad)",
                            error = errors.location,
                            enabled = !isSubmitting,
                            testTag = "lead_location_input",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LeadDropdownField(
                            label = "Service Needed *",
                            selectedValue = formInput.serviceType,
                            placeholder = "Select service",
                            options = ClearFlowContent.serviceTypes,
                            onSelect = onServiceTypeChange,
                            error = errors.serviceType,
                            enabled = !isSubmitting,
                            testTag = "lead_service_dropdown",
                            modifier = Modifier.weight(1f)
                        )
                        LeadDropdownField(
                            label = "Property Type",
                            selectedValue = formInput.propertyType,
                            placeholder = "Select type (optional)",
                            options = ClearFlowContent.propertyTypes,
                            onSelect = onPropertyTypeChange,
                            error = null,
                            enabled = !isSubmitting,
                            testTag = "lead_property_dropdown",
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    LeadTextField(
                        label = "Name *",
                        value = formInput.name,
                        onValueChange = onNameChange,
                        placeholder = "Your name",
                        error = errors.name,
                        enabled = !isSubmitting,
                        testTag = "lead_name_input"
                    )
                    LeadTextField(
                        label = "Phone *",
                        value = formInput.phone,
                        onValueChange = onPhoneChange,
                        placeholder = "+91 98765 43210",
                        error = errors.phone,
                        enabled = !isSubmitting,
                        keyboardType = KeyboardType.Phone,
                        testTag = "lead_phone_input"
                    )
                    LeadTextField(
                        label = "Email",
                        value = formInput.email,
                        onValueChange = onEmailChange,
                        placeholder = "your@email.com",
                        error = errors.email,
                        enabled = !isSubmitting,
                        keyboardType = KeyboardType.Email,
                        testTag = "lead_email_input"
                    )
                    LeadTextField(
                        label = "Location *",
                        value = formInput.location,
                        onValueChange = onLocationChange,
                        placeholder = "Area, City (e.g., Gachibowli, Hyderabad)",
                        error = errors.location,
                        enabled = !isSubmitting,
                        testTag = "lead_location_input"
                    )
                    LeadDropdownField(
                        label = "Service Needed *",
                        selectedValue = formInput.serviceType,
                        placeholder = "Select service",
                        options = ClearFlowContent.serviceTypes,
                        onSelect = onServiceTypeChange,
                        error = errors.serviceType,
                        enabled = !isSubmitting,
                        testTag = "lead_service_dropdown"
                    )
                    LeadDropdownField(
                        label = "Property Type",
                        selectedValue = formInput.propertyType,
                        placeholder = "Select type (optional)",
                        options = ClearFlowContent.propertyTypes,
                        onSelect = onPropertyTypeChange,
                        error = null,
                        enabled = !isSubmitting,
                        testTag = "lead_property_dropdown"
                    )
                }

                LeadTextField(
                    label = "Additional Details",
                    value = formInput.message,
                    onValueChange = onMessageChange,
                    placeholder = "Tell us about your tank, any issues, preferred timing...",
                    error = null,
                    enabled = !isSubmitting,
                    singleLine = false,
                    minLines = 3,
                    testTag = "lead_message_input"
                )

                Button(
                    onClick = onSubmitClick,
                    enabled = !isSubmitting,
                    shape = MaterialTheme.shapes.small,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ClearFlowTheme.colors.contactSectionFg,
                        contentColor = MaterialTheme.colorScheme.primary,
                        disabledContainerColor = ClearFlowTheme.colors.contactSectionFg.copy(alpha = 0.7f),
                        disabledContentColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("lead_submit_button")
                ) {
                    if (isSubmitting) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.form_submitting),
                            style = MaterialTheme.typography.labelLarge
                        )
                    } else {
                        Text(
                            text = stringResource(R.string.form_submit),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }

        if (savedLeads.isNotEmpty()) {
            SavedRequestsCard(
                savedLeads = savedLeads,
                onSendViaWhatsApp = { lead ->
                    val summary = buildString {
                        append("Hello ClearFlow Tank Care, I submitted a quote request:\n")
                        append("Name: ${lead.name}\n")
                        append("Phone: ${lead.phone}\n")
                        append("Location: ${lead.location}\n")
                        append("Service: ${lead.serviceType}")
                        if (!lead.propertyType.isNullOrBlank()) {
                            append("\nProperty: ${lead.propertyType}")
                        }
                        if (!lead.message.isNullOrBlank()) {
                            append("\nDetails: ${lead.message}")
                        }
                    }
                    onWhatsAppClick(summary)
                },
                onDelete = onDeleteSavedLead
            )
        }
    }
}

@Composable
private fun LeadTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    error: String?,
    enabled: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val fg = ClearFlowTheme.colors.contactSectionFg
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = fg
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            singleLine = singleLine,
            minLines = minLines,
            isError = error != null,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            placeholder = {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyMedium,
                    color = fg.copy(alpha = 0.52f)
                )
            },
            shape = MaterialTheme.shapes.small,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = fg,
                unfocusedTextColor = fg,
                disabledTextColor = fg.copy(alpha = 0.7f),
                focusedContainerColor = ClearFlowTheme.colors.contactSectionBg,
                unfocusedContainerColor = ClearFlowTheme.colors.contactSectionBg,
                focusedBorderColor = ClearFlowTheme.colors.accent,
                unfocusedBorderColor = fg.copy(alpha = 0.28f),
                errorBorderColor = MaterialTheme.colorScheme.error,
                cursorColor = ClearFlowTheme.colors.accent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
        )
        if (error != null) {
            Text(
                text = error,
                style = MaterialTheme.typography.bodySmall,
                color = ClearFlowTheme.colors.accent
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LeadDropdownField(
    label: String,
    selectedValue: String,
    placeholder: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    error: String?,
    enabled: Boolean,
    testTag: String,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val fg = ClearFlowTheme.colors.contactSectionFg

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = fg
        )
        ExposedDropdownMenuBox(
            expanded = expanded && enabled,
            onExpandedChange = { if (enabled) expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedValue,
                onValueChange = {},
                readOnly = true,
                enabled = enabled,
                isError = error != null,
                placeholder = {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyMedium,
                        color = fg.copy(alpha = 0.52f)
                    )
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                shape = MaterialTheme.shapes.small,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = fg,
                    unfocusedTextColor = fg,
                    focusedContainerColor = ClearFlowTheme.colors.contactSectionBg,
                    unfocusedContainerColor = ClearFlowTheme.colors.contactSectionBg,
                    focusedBorderColor = ClearFlowTheme.colors.accent,
                    unfocusedBorderColor = fg.copy(alpha = 0.28f),
                    errorBorderColor = MaterialTheme.colorScheme.error,
                    focusedTrailingIconColor = fg,
                    unfocusedTrailingIconColor = fg
                ),
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
                    .testTag(testTag)
            )
            ExposedDropdownMenu(
                expanded = expanded && enabled,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        onClick = {
                            onSelect(option)
                            expanded = false
                        }
                    )
                }
            }
        }
        if (error != null) {
            Text(
                text = error,
                style = MaterialTheme.typography.bodySmall,
                color = ClearFlowTheme.colors.accent
            )
        }
    }
}

@Composable
private fun SavedRequestsCard(
    savedLeads: List<LeadEntity>,
    onSendViaWhatsApp: (LeadEntity) -> Unit,
    onDelete: (Long) -> Unit
) {
    val formatter = remember { SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()) }
    val fg = ClearFlowTheme.colors.contactSectionFg

    Surface(
        color = ClearFlowTheme.colors.contactCardBg,
        shape = RoundedCornerShape(5.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.27f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "RECENT QUOTE REQUESTS (${savedLeads.size})",
                style = MaterialTheme.typography.labelSmall,
                color = ClearFlowTheme.colors.accent
            )

            savedLeads.take(5).forEachIndexed { index, lead ->
                if (index > 0) {
                    HorizontalDivider(color = fg.copy(alpha = 0.18f), thickness = 1.dp)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${lead.serviceType} · ${lead.name}",
                            style = MaterialTheme.typography.titleSmall,
                            color = fg
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${lead.location} · ${lead.phone}",
                            style = MaterialTheme.typography.bodySmall,
                            color = fg.copy(alpha = 0.8f)
                        )
                        Text(
                            text = formatter.format(Date(lead.createdAt)),
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                            color = fg.copy(alpha = 0.65f)
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onSendViaWhatsApp(lead) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("saved_lead_whatsapp_${lead.id}")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Chat,
                                contentDescription = "Send quote request via WhatsApp",
                                tint = ClearFlowTheme.colors.accent
                            )
                        }
                        IconButton(
                            onClick = { onDelete(lead.id) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("saved_lead_delete_${lead.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.DeleteOutline,
                                contentDescription = "Remove saved quote request",
                                tint = fg.copy(alpha = 0.72f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ClearFlowFooter(
    isWideLayout: Boolean,
    onBackToTopClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ClearFlowTheme.colors.footerBg)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val containerModifier = Modifier
            .widthIn(max = 1200.dp)
            .fillMaxWidth()

        if (isWideLayout) {
            Row(
                modifier = containerModifier.padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BrandMark(isFooter = true, onClick = onBackToTopClick)
                Text(
                    text = stringResource(R.string.footer_tagline),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                    color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.72f)
                )
                BackToTopLink(onClick = onBackToTopClick)
            }
        } else {
            Column(
                modifier = containerModifier.padding(bottom = 22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                BrandMark(isFooter = true, onClick = onBackToTopClick)
                Text(
                    text = stringResource(R.string.footer_tagline),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                    color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.72f)
                )
                BackToTopLink(onClick = onBackToTopClick)
            }
        }

        HorizontalDivider(
            color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.22f),
            thickness = 1.dp,
            modifier = containerModifier
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (isWideLayout) {
            Row(
                modifier = containerModifier,
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.footer_copyright),
                    style = MaterialTheme.typography.bodySmall,
                    color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.65f)
                )
                Text(
                    text = "Water tank cleaning · Septic tank cleaning",
                    style = MaterialTheme.typography.bodySmall,
                    color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.65f)
                )
            }
        } else {
            Column(
                modifier = containerModifier,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(R.string.footer_copyright),
                    style = MaterialTheme.typography.bodySmall,
                    color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.65f)
                )
                Text(
                    text = "Water tank cleaning · Septic tank cleaning",
                    style = MaterialTheme.typography.bodySmall,
                    color = ClearFlowTheme.colors.footerFg.copy(alpha = 0.65f)
                )
            }
        }
    }
}

@Composable
private fun BackToTopLink(onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .minimumInteractiveComponentSize()
            .padding(vertical = 8.dp, horizontal = 4.dp)
            .testTag("footer_back_to_top")
    ) {
        Text(
            text = "Back to top",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = ClearFlowTheme.colors.footerFg
        )
        Icon(
            imageVector = Icons.Default.ArrowUpward,
            contentDescription = null,
            tint = ClearFlowTheme.colors.footerFg,
            modifier = Modifier.size(16.dp)
        )
    }
}
