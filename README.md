# Learning Languages - Community App

A modern Android application demonstrating best practices in Jetpack Compose, Clean Architecture, and reactive programming. The app allows users to browse a community of language learners, view their details, and "like" their profiles.

## 🚀 The Solution
The current implementation focuses on a robust, reactive architecture that ensures a smooth user experience, particularly during pagination and state transitions.

### Key Architectural Features:
*   **Unidirectional Data Flow (UDF):** The UI is a passive reflection of the `CommunityUiState` emitted by the ViewModel.
*   **Reactive Pagination:** Implemented a non-blocking pagination logic that appends data to the existing list, preventing the "blank screen" jump during network fetches.
*   **State-Driven UI:** Used `combine` and `stateIn` to merge multiple data sources (Network members + Local "likes") into a single, cohesive UI state.
*   **Clean Layering:** Separated the project into `data`, `domain`, and `ui` packages to ensure separation of concerns and testability.

---

## 🛠 Tech Stack
*   **Language:** Kotlin
*   **UI Framework:** Jetpack Compose (Declarative UI)
*   **Asynchronous Programming:** Kotlin Coroutines & Flow
*   **Dependency Injection:** Hilt
*   **Networking:** Retrofit & OkHttp
*   **Local Storage:** Jetpack DataStore (Preferences)
*   **Image Loading:** Coil 3
*   **Testing:** 
    *   **Unit Testing:** JUnit 4 & MockK
    *   **Flow Testing:** Turbine (Small, robust library for testing Flows)
    *   **Custom Rules:** `CoroutinesDispatcherTestRule` for deterministic coroutine testing.

---

## 🏗 Project Structure Improvements
Following the **NowInAndroid** philosophy, the project is structured to be "feature-ready":
*   **`data/`**: Contains `network` (API/DataSources), `repository` (Implementations), `datastore`, and `mapper` (DTO to Domain).
*   **`domain/`**: Pure Kotlin layer containing `model` and `usecases`.
*   **`ui/`**: Compose-specific layer with `components`, `mapper` (Domain to UI), and `viewmodel`.
*   **`di/`**: Hilt modules for providing dependencies.

---

## 🔮 Future Improvements & Roadmap

### 1. Offline-First Architecture (ROOM)
*   **Current:** Data is fetched from the network and kept in memory.
*   **Improvement:** Implement **Room** to cache community members. This would allow the app to work offline and provide an instantaneous "instant-on" experience.

### 2. Feature-Based Modularization
*   **Current:** Monolithic `:app` module.
*   **Improvement:** Split the project into Gradle modules:
    *   `:core:data`, `:core:domain`, `:core:ui`
    *   `:feature:community`, `:feature:profile`
    *   This improves build times and enforces strict visibility boundaries.

### 3. Paging 3 Integration
*   **Current:** Manual pagination logic in ViewModel.
*   **Improvement:** Migrate to the **Jetpack Paging 3** library. This would simplify pagination, handle error retries automatically, and provide built-in support for list headers/footers.

### 4. Advanced Navigation
*   **Current:** Simple screen hosting.
*   **Improvement:** Implement **Type-Safe Navigation** (Navigation Compose 2.8.0+) or **Navigation 3** to handle complex flows and deep linking.

### 5. Edge-to-Edge & Design System
*   **Current:** Standard Material 3 setup.
*   **Improvement:** Full **Edge-to-Edge** support using `WindowInsets`. Extract colors and typography into a dedicated `designsystem` module for consistency across future features.
