package com.clearflow.tankcare.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.Factory
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.outlined.Waves
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clearflow.tankcare.R
import com.clearflow.tankcare.data.model.ClearFlowContent
import com.clearflow.tankcare.data.model.ServiceCategory
import com.clearflow.tankcare.data.model.ServiceIconType
import com.clearflow.tankcare.ui.theme.ClearFlowTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroSection(
    onRequestQuoteClick: () -> Unit,
    onExploreServicesClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 470.dp)
            .background(MaterialTheme.colorScheme.primary)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_tank_care_service),
            contentDescription = stringResource(R.string.hero_image_cd),
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .background(ClearFlowTheme.colors.heroScrim)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 1200.dp)
                .align(Alignment.Center)
                .padding(horizontal = 20.dp, vertical = 48.dp)
        ) {
            SectionEyebrow(
                text = stringResource(R.string.hero_eyebrow),
                textColor = ClearFlowTheme.colors.heroForeground
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.hero_title_line1),
                style = MaterialTheme.typography.displayLarge,
                color = ClearFlowTheme.colors.heroForeground
            )
            Text(
                text = stringResource(R.string.hero_title_line2),
                style = MaterialTheme.typography.displayLarge,
                color = ClearFlowTheme.colors.accent
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = stringResource(R.string.hero_description),
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 17.sp),
                color = ClearFlowTheme.colors.heroForeground.copy(alpha = 0.9f),
                modifier = Modifier.widthIn(max = 490.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onRequestQuoteClick,
                    shape = MaterialTheme.shapes.small,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ClearFlowTheme.colors.accent,
                        contentColor = ClearFlowTheme.colors.onAccent
                    ),
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("hero_request_quote_button")
                ) {
                    Text(
                        text = stringResource(R.string.cta_request_quote),
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }

                OutlinedButton(
                    onClick = onExploreServicesClick,
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(
                        width = 1.dp,
                        color = ClearFlowTheme.colors.heroForeground.copy(alpha = 0.56f)
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = ClearFlowTheme.colors.heroForeground
                    ),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("hero_explore_services_button")
                ) {
                    Text(
                        text = stringResource(R.string.cta_explore_services),
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Default.ArrowOutward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.widthIn(max = 420.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(32.dp)
                        .border(
                            width = 1.dp,
                            color = ClearFlowTheme.colors.heroForeground.copy(alpha = 0.44f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.VerifiedUser,
                        contentDescription = null,
                        tint = ClearFlowTheme.colors.accent,
                        modifier = Modifier.size(17.dp)
                    )
                }
                Text(
                    text = stringResource(R.string.hero_note),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                    color = ClearFlowTheme.colors.heroForeground.copy(alpha = 0.91f)
                )
            }
        }
    }
}

@Composable
fun ServiceRibbon(isWideLayout: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ClearFlowTheme.colors.surfaceSoft)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            if (isWideLayout) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 1200.dp)
                        .align(Alignment.Center),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ClearFlowContent.serviceRibbonItems.forEach { item ->
                        RibbonCheckItem(item)
                    }
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ClearFlowContent.serviceRibbonItems.forEach { item ->
                        RibbonCheckItem(item)
                    }
                }
            }
        }
        HorizontalDivider(color = ClearFlowTheme.colors.borderLine, thickness = 1.dp)
    }
}

@Composable
private fun RibbonCheckItem(label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(17.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.sp),
            color = MaterialTheme.colorScheme.onSecondary
        )
    }
}

@Composable
fun ServicesSection(
    isWideLayout: Boolean,
    onAskServiceClick: (ServiceCategory) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.widthIn(max = 1200.dp).fillMaxWidth()) {
            SectionEyebrow(text = stringResource(R.string.services_eyebrow))
            Spacer(modifier = Modifier.height(12.dp))

            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = stringResource(R.string.services_title),
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Text(
                        text = stringResource(R.string.services_aside),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ClearFlowTheme.colors.mutedText,
                        modifier = Modifier.widthIn(max = 360.dp)
                    )
                }
            } else {
                Text(
                    text = stringResource(R.string.services_title),
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.services_aside),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ClearFlowTheme.colors.mutedText
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            val services = ClearFlowContent.services
            if (isWideLayout) {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    services.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            rowItems.forEach { service ->
                                ServiceCategoryCard(
                                    service = service,
                                    onAskClick = { onAskServiceClick(service) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    services.forEach { service ->
                        ServiceCategoryCard(
                            service = service,
                            onAskClick = { onAskServiceClick(service) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ServiceCategoryCard(
    service: ServiceCategory,
    onAskClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = when (service.iconType) {
        ServiceIconType.WATER_DROPLETS -> Icons.Outlined.WaterDrop
        ServiceIconType.SEPTIC_WAVES -> Icons.Outlined.Waves
        ServiceIconType.SPECIALIST_BUILDING -> Icons.Outlined.Apartment
        ServiceIconType.STP_FACTORY -> Icons.Outlined.Factory
    }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(5.dp),
        border = BorderStroke(1.dp, ClearFlowTheme.colors.borderLine),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = service.number,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = ClearFlowTheme.colors.mutedText
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(ClearFlowTheme.colors.surfaceCool)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = service.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = service.description,
                style = MaterialTheme.typography.bodyMedium,
                color = ClearFlowTheme.colors.mutedText
            )

            Spacer(modifier = Modifier.height(18.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                service.items.forEach { item ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .padding(top = 3.dp)
                                .size(15.dp)
                        )
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                            color = ClearFlowTheme.colors.mutedText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable(onClick = onAskClick)
                    .minimumInteractiveComponentSize()
                    .padding(vertical = 8.dp, horizontal = 4.dp)
                    .testTag("ask_service_${service.number}")
            ) {
                Text(
                    text = "Ask about this service",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                    color = MaterialTheme.colorScheme.primary
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
