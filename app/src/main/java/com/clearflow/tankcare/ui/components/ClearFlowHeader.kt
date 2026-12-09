package com.clearflow.tankcare.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clearflow.tankcare.R
import com.clearflow.tankcare.ui.theme.ClearFlowTheme
import com.clearflow.tankcare.ui.theme.DmSerifDisplayFamily

enum class ClearFlowSection {
    TOP,
    SERVICES,
    PROCESS,
    APPROACH,
    FAQS,
    CONTACT
}

@Composable
fun ClearFlowTopBarAndHeader(
    isWideLayout: Boolean,
    menuExpanded: Boolean,
    onToggleMenu: () -> Unit,
    onCloseMenu: () -> Unit,
    onCallClick: () -> Unit,
    onNavigateSection: (ClearFlowSection) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Top Utility Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .windowInsetsPadding(WindowInsets.statusBars)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 1200.dp)
                    .align(Alignment.Center)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.topbar_tagline),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Call ${stringResource(R.string.contact_phone_display)}",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.92f),
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .clickable(onClick = onCallClick)
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                        .testTag("topbar_call_link")
                )
            }
        }

        // Main Brand Header
        Surface(
            color = MaterialTheme.colorScheme.background.copy(alpha = 0.97f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 1200.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BrandMark(
                        isFooter = false,
                        onClick = {
                            onCloseMenu()
                            onNavigateSection(ClearFlowSection.TOP)
                        }
                    )

                    if (isWideLayout) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            HeaderNavLink("Services") { onNavigateSection(ClearFlowSection.SERVICES) }
                            HeaderNavLink("How it works") { onNavigateSection(ClearFlowSection.PROCESS) }
                            HeaderNavLink("Our approach") { onNavigateSection(ClearFlowSection.APPROACH) }
                            HeaderNavLink("FAQs") { onNavigateSection(ClearFlowSection.FAQS) }
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = {
                                onCloseMenu()
                                onNavigateSection(ClearFlowSection.CONTACT)
                            },
                            shape = MaterialTheme.shapes.small,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ClearFlowTheme.colors.accent,
                                contentColor = ClearFlowTheme.colors.onAccent
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("header_quote_button")
                        ) {
                            Text(
                                text = stringResource(R.string.cta_get_quote),
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        if (!isWideLayout) {
                            IconButton(
                                onClick = onToggleMenu,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("mobile_menu_toggle")
                            ) {
                                Icon(
                                    imageVector = if (menuExpanded) Icons.Default.Close else Icons.Default.Menu,
                                    contentDescription = if (menuExpanded) "Close navigation" else "Open navigation",
                                    tint = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = !isWideLayout && menuExpanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 12.dp)
                    ) {
                        MobileNavRow("Services", "nav_services") {
                            onCloseMenu()
                            onNavigateSection(ClearFlowSection.SERVICES)
                        }
                        MobileNavRow("How it works", "nav_process") {
                            onCloseMenu()
                            onNavigateSection(ClearFlowSection.PROCESS)
                        }
                        MobileNavRow("Our approach", "nav_approach") {
                            onCloseMenu()
                            onNavigateSection(ClearFlowSection.APPROACH)
                        }
                        MobileNavRow("FAQs", "nav_faqs") {
                            onCloseMenu()
                            onNavigateSection(ClearFlowSection.FAQS)
                        }
                        MobileNavRow(
                            label = stringResource(R.string.cta_get_quote),
                            tag = "nav_quote",
                            accent = true
                        ) {
                            onCloseMenu()
                            onNavigateSection(ClearFlowSection.CONTACT)
                        }
                    }
                }

                HorizontalDivider(color = ClearFlowTheme.colors.borderLine, thickness = 1.dp)
            }
        }
    }
}

@Composable
fun BrandMark(
    isFooter: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeBg = if (isFooter) {
        ClearFlowTheme.colors.footerFg.copy(alpha = 0.12f)
    } else {
        MaterialTheme.colorScheme.secondary
    }
    val badgeTint = if (isFooter) {
        ClearFlowTheme.colors.accent
    } else {
        MaterialTheme.colorScheme.primary
    }
    val titleColor = if (isFooter) {
        ClearFlowTheme.colors.footerFg
    } else {
        MaterialTheme.colorScheme.onBackground
    }
    val descriptorColor = if (isFooter) {
        ClearFlowTheme.colors.footerFg.copy(alpha = 0.68f)
    } else {
        ClearFlowTheme.colors.mutedText
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick)
            .padding(end = 6.dp, top = 2.dp, bottom = 2.dp)
            .testTag(if (isFooter) "footer_brand_button" else "header_brand_button")
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(badgeBg)
        ) {
            Icon(
                imageVector = Icons.Outlined.WaterDrop,
                contentDescription = "ClearFlow Tank Care emblem",
                tint = badgeTint,
                modifier = Modifier.size(22.dp)
            )
        }
        Column {
            Text(
                text = stringResource(R.string.brand_name),
                fontFamily = DmSerifDisplayFamily,
                fontSize = 22.sp,
                lineHeight = 22.sp,
                color = titleColor
            )
            Text(
                text = stringResource(R.string.brand_descriptor),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.sp,
                    letterSpacing = 1.2.sp
                ),
                color = descriptorColor
            )
        }
    }
}

@Composable
private fun HeaderNavLink(label: String, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.minimumInteractiveComponentSize()
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            color = ClearFlowTheme.colors.mutedText
        )
    }
}

@Composable
private fun MobileNavRow(
    label: String,
    tag: String,
    accent: Boolean = false,
    onClick: () -> Unit
) {
    HorizontalDivider(color = ClearFlowTheme.colors.borderLine, thickness = 1.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp)
            .testTag(tag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
            color = if (accent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onBackground
        )
        if (accent) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun SectionEyebrow(
    text: String,
    textColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .width(24.dp)
                .height(2.dp)
                .background(ClearFlowTheme.colors.accent)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            modifier = Modifier.semantics { heading() }
        )
    }
}
