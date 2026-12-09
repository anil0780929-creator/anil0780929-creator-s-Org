package com.clearflow.tankcare.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clearflow.tankcare.R
import com.clearflow.tankcare.data.model.ClearFlowContent
import com.clearflow.tankcare.data.model.FaqItem
import com.clearflow.tankcare.data.model.ProcessStep
import com.clearflow.tankcare.ui.theme.ClearFlowTheme

@Composable
fun ProcessSection(isWideLayout: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ClearFlowTheme.colors.surfaceCool)
            .padding(horizontal = 20.dp, vertical = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 1200.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionEyebrow(text = stringResource(R.string.process_eyebrow))
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.process_title),
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.process_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = ClearFlowTheme.colors.mutedText,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(36.dp))

            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(28.dp)
                ) {
                    ClearFlowContent.processSteps.forEach { step ->
                        ProcessStepItem(step = step, modifier = Modifier.weight(1f))
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(22.dp)) {
                    ClearFlowContent.processSteps.forEach { step ->
                        ProcessStepItem(step = step, modifier = Modifier.fillMaxWidth())
                    }
                }
            }
        }
    }
}

@Composable
private fun ProcessStepItem(
    step: ProcessStep,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.36f),
            thickness = 1.dp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = step.number,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = step.title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = step.description,
            style = MaterialTheme.typography.bodyMedium,
            color = ClearFlowTheme.colors.mutedText
        )
    }
}

@Composable
fun ApproachSection(
    isWideLayout: Boolean,
    onTalkClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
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
                verticalAlignment = Alignment.CenterVertically
            ) {
                ApproachEmblemCard(modifier = Modifier.weight(0.85f))
                ApproachCopyColumn(onTalkClick = onTalkClick, modifier = Modifier.weight(1.15f))
            }
        } else {
            Column(
                modifier = containerModifier,
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                ApproachEmblemCard(modifier = Modifier.fillMaxWidth())
                ApproachCopyColumn(onTalkClick = onTalkClick, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun ApproachEmblemCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(5.dp))
            .background(ClearFlowTheme.colors.surfaceSoft)
            .padding(vertical = 36.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(124.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.background)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.37f),
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.Outlined.WaterDrop,
                contentDescription = "ClearFlow care emblem",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(60.dp)
            )
        }
        Text(
            text = "CARE THAT\nFLOWS THROUGH",
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 10.sp,
                lineHeight = 16.sp,
                letterSpacing = 1.sp
            ),
            color = ClearFlowTheme.colors.mutedText,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ApproachCopyColumn(
    onTalkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        SectionEyebrow(text = stringResource(R.string.approach_eyebrow))
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.approach_title),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = stringResource(R.string.approach_body),
            style = MaterialTheme.typography.bodyMedium,
            color = ClearFlowTheme.colors.mutedText
        )
        Spacer(modifier = Modifier.height(18.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ClearFlowContent.approachHighlights.forEach { item ->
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
                        text = item,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(22.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(4.dp))
                .clickable(onClick = onTalkClick)
                .minimumInteractiveComponentSize()
                .padding(vertical = 8.dp, horizontal = 4.dp)
                .testTag("approach_talk_link")
        ) {
            Text(
                text = "Talk about your property",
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

@Composable
fun FaqsSection(
    isWideLayout: Boolean,
    expandedFaqIndex: Int?,
    onToggleFaq: (Int) -> Unit,
    onAskDirectlyClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ClearFlowTheme.colors.surfaceSoft)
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
                FaqIntroColumn(onAskDirectlyClick = onAskDirectlyClick, modifier = Modifier.weight(0.8f))
                FaqAccordionColumn(
                    expandedFaqIndex = expandedFaqIndex,
                    onToggleFaq = onToggleFaq,
                    modifier = Modifier.weight(1.2f)
                )
            }
        } else {
            Column(
                modifier = containerModifier,
                verticalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                FaqIntroColumn(onAskDirectlyClick = onAskDirectlyClick, modifier = Modifier.fillMaxWidth())
                FaqAccordionColumn(
                    expandedFaqIndex = expandedFaqIndex,
                    onToggleFaq = onToggleFaq,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun FaqIntroColumn(
    onAskDirectlyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        SectionEyebrow(text = stringResource(R.string.faqs_eyebrow))
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.faqs_title),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.faqs_intro),
            style = MaterialTheme.typography.bodyMedium,
            color = ClearFlowTheme.colors.mutedText
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(4.dp))
                .clickable(onClick = onAskDirectlyClick)
                .minimumInteractiveComponentSize()
                .padding(vertical = 8.dp, horizontal = 4.dp)
                .testTag("faq_ask_directly_link")
        ) {
            Text(
                text = "Ask us directly",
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

@Composable
private fun FaqAccordionColumn(
    expandedFaqIndex: Int?,
    onToggleFaq: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        HorizontalDivider(color = ClearFlowTheme.colors.borderLine, thickness = 1.dp)
        ClearFlowContent.faqs.forEachIndexed { index, faq ->
            FaqAccordionRow(
                index = index,
                faq = faq,
                expanded = expandedFaqIndex == index,
                onClick = { onToggleFaq(index) }
            )
        }
    }
}

@Composable
private fun FaqAccordionRow(
    index: Int,
    faq: FaqItem,
    expanded: Boolean,
    onClick: () -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "faq_chevron"
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .minimumInteractiveComponentSize()
                .padding(vertical = 18.dp)
                .testTag("faq_item_$index"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = faq.question,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp)
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = if (expanded) "Collapse answer" else "Expand answer",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(20.dp)
                    .rotate(rotation)
            )
        }

        AnimatedVisibility(visible = expanded) {
            Text(
                text = faq.answer,
                style = MaterialTheme.typography.bodyMedium,
                color = ClearFlowTheme.colors.mutedText,
                modifier = Modifier.padding(bottom = 18.dp, end = 24.dp)
            )
        }

        HorizontalDivider(color = ClearFlowTheme.colors.borderLine, thickness = 1.dp)
    }
}
