# NewsApp - Android Clean Architecture

A modern, high-performance Android application built with **Jetpack Compose**, **Hilt**, and **Retrofit**, demonstrating  architectural patterns and state management.

## 🚀 Key Features & Architectural Highlights

- **Clean Architecture**: Separation of concerns across three layers:
    - **Data Layer**: Retrofit DTOs, Repository implementations, and API services.
    - **Domain Layer**: Business logic encapsulated in single-purpose UseCases and pure Kotlin models.
    - **UI Layer**: MVVM pattern using StateFlow and Jetpack Compose.
- **Atomic State Updates**: Implementation of the `.update { it.copy(...) }` pattern to ensure thread safety and prevent data loss during concurrent API calls.
- **Advanced State Observation**: Uses `collectAsStateWithLifecycle` to optimize resource consumption and handle lifecycle events properly.
- **Dependency Injection**: Full implementation of Dagger-Hilt for modularity and testability.
- **Error Handling**: Exhaustive error handling using Sealed Classes (`NetworkResult`) to provide specific feedback for No Internet, Server Errors, and generic exceptions.

## 🛠 Tech Stack

- **UI**: Jetpack Compose (100% declarative UI)
- **Networking**: Retrofit 2 & OkHttp 3
- **DI**: Dagger-Hilt
- **State Management**: Kotlin Flows & StateFlow
- **Concurrency**: Kotlin Coroutines (Structured Concurrency)
- **Testing**:
    - **Unit Testing**: JUnit 4
    - **Mocking**: MockK
    - **Flow Testing**: Turbine (for verifying state sequences)

## 🏗 Setup & Installation

To run this project, you need to provide your own API key from [NewsAPI.org](https://newsapi.org/).

1. **Get an API Key**: Register at NewsAPI.org.
2. **Local Properties**: Add the following line to your `local.properties` file:
   ```properties
   API_KEY=your_actual_api_key_here
   ```
3. **Build**: Sync Gradle and run the app. The project uses `BuildConfig` to pull the key securely without exposing it to Version Control.

## 🧪 Testing
The project includes unit tests for the ViewModel to verify atomic state updates and error handling.
