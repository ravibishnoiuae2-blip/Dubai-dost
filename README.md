# Dubai Dost - UAE Worker Super App

## Project Overview
Dubai Dost is a mobile-first application designed to help workers and residents in Dubai find useful local services, accommodation, jobs, and affordable food.

This MVP is built for Android using Kotlin and Jetpack Compose.

## Features
- **Jobs:** Browse, search, and view jobs available in the UAE.
- **Bedspace:** Find available accommodations, partitions, and bedspaces.
- **Modern UI:** Clean, mobile-first design with Dubai-inspired styling using Material Design 3.
- **Local Persistence:** Data is cached locally using Room Database for an offline-first experience.

## Technology Stack
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3)
- **Database:** Room Database
- **Architecture:** MVVM (Model-View-ViewModel)
- **Navigation:** Jetpack Navigation Compose

## Setup Instructions
1. Open the project in Google AI Studio or Android Studio.
2. Allow Gradle to sync.
3. Add your Supabase credentials or any required API keys to the `Secrets` panel in AI Studio or to a `.env` file based on `.env.example`.
4. Build and run the app.

*(Note: This prototype currently uses a local Room database with seed data to ensure instant functionality. It is structured so a network layer like Supabase or Firebase can be easily dropped into the `AppRepository`.)*
