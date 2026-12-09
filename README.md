# ClearFlow Tank Care (Android)

Native Android application built with Kotlin and Jetpack Compose for **ClearFlow Tank Care** — water tank cleaning and septic tank care for homes, apartments, and businesses.

## Features

- **Editorial Service Showcase**: Hero banner, service highlights ribbon, 4 numbered service categories (Water tank care, Septic tank services, Specialist site cleaning, STP plant cleaning), 3-step process guide, approach overview, and expandable FAQs.
- **Direct Call & WhatsApp Actions**: One-tap phone dialer (`+91 63006 02502`) and pre-filled WhatsApp quote messaging.
- **Quote Request Form**: Validated lead capture form (Name, Phone, Email, Location, Service Needed, Property Type, Additional Details) with service pre-selection from any service card.
- **Offline Quote History**: Submitted quote requests are persisted locally with Room and can be reviewed or shared via WhatsApp at any time.

## Tech Stack

- **UI**: Jetpack Compose, Material Design 3, `DM Serif Display` & `DM Sans` typography
- **Architecture**: MVVM (`ViewModel` + `StateFlow`) with Repository pattern
- **Persistence**: Room (`LeadEntity`, `LeadDao`, `ClearFlowDatabase`)
- **Build**: Gradle (Kotlin DSL), AGP 9.1.1, Kotlin 2.4.21, KSP
