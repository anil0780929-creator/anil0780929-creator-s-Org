package com.clearflow.tankcare.data.model

import androidx.compose.runtime.Immutable

enum class ServiceIconType {
    WATER_DROPLETS,
    SEPTIC_WAVES,
    SPECIALIST_BUILDING,
    STP_FACTORY
}

@Immutable
data class ServiceCategory(
    val number: String,
    val title: String,
    val description: String,
    val iconType: ServiceIconType,
    val items: List<String>,
    val formServiceType: String
)

@Immutable
data class ProcessStep(
    val number: String,
    val title: String,
    val description: String
)

@Immutable
data class FaqItem(
    val question: String,
    val answer: String
)

object ClearFlowContent {
    val serviceRibbonItems = listOf(
        "Water storage tanks",
        "Septic systems",
        "Homes & businesses"
    )

    val services = listOf(
        ServiceCategory(
            number = "01",
            title = "Water tank care",
            description = "Care for overhead and underground storage tanks at homes, apartments, and commercial properties.",
            iconType = ServiceIconType.WATER_DROPLETS,
            items = listOf("Water tank cleaning services"),
            formServiceType = "Water Tank Cleaning"
        ),
        ServiceCategory(
            number = "02",
            title = "Septic tank services",
            description = "Cleaning and maintenance enquiries for residential, commercial, and general septic tanks.",
            iconType = ServiceIconType.SEPTIC_WAVES,
            items = listOf(
                "Septic tank cleaning services",
                "Residential septic tank cleaning services",
                "Commercial septic tank cleaning services",
                "Septic tank sludge cleaning services",
                "Septic tank maintenance services"
            ),
            formServiceType = "Septic Tank Cleaning"
        ),
        ServiceCategory(
            number = "03",
            title = "Specialist site cleaning",
            description = "Septic cleaning options for construction sites, labour camps, industrial properties, and hospitals.",
            iconType = ServiceIconType.SPECIALIST_BUILDING,
            items = listOf(
                "Construction site & labour camp septic tank cleaning",
                "Industrial septic tank cleaning services",
                "Hospital septic tank cleaning services"
            ),
            formServiceType = "Industrial Septic Cleaning"
        ),
        ServiceCategory(
            number = "04",
            title = "STP plant cleaning",
            description = "Cleaning enquiries for sewage treatment plant (STP) systems.",
            iconType = ServiceIconType.STP_FACTORY,
            items = listOf("STP plant cleaning services"),
            formServiceType = "STP Plant Cleaning"
        )
    )

    val processSteps = listOf(
        ProcessStep(
            number = "01",
            title = "Tell us what needs care",
            description = "Share the tank type and a little about the property."
        ),
        ProcessStep(
            number = "02",
            title = "Discuss the service",
            description = "We’ll help clarify the work needed and the next step."
        ),
        ProcessStep(
            number = "03",
            title = "Plan your visit",
            description = "Choose a time that works for your home or business."
        )
    )

    val approachHighlights = listOf(
        "Clear conversation about the work",
        "Service for homes and business properties",
        "Water tank and septic tank care"
    )

    val faqs = listOf(
        FaqItem(
            question = "What kinds of tanks can I ask about?",
            answer = "You can enquire about water storage tank cleaning or septic tank cleaning for a home, apartment, or business property."
        ),
        FaqItem(
            question = "How often should a water tank be cleaned?",
            answer = "It depends on the tank, water source, and how the property is used. Share a few details about your setup to discuss a suitable schedule."
        ),
        FaqItem(
            question = "Can I ask about service for a business property?",
            answer = "Yes. Get in touch with the property type and tank details so the right service can be discussed."
        )
    )

    val serviceTypes = listOf(
        "Water Tank Cleaning",
        "Septic Tank Cleaning",
        "Septic Tank Sludge Cleaning",
        "Septic Tank Maintenance",
        "Construction Site Septic Cleaning",
        "Industrial Septic Cleaning",
        "Hospital Septic Cleaning",
        "STP Plant Cleaning",
        "Other"
    )

    val propertyTypes = listOf(
        "Home",
        "Apartment",
        "Business",
        "Commercial",
        "Industrial",
        "Construction Site",
        "Hospital",
        "Other"
    )
}
