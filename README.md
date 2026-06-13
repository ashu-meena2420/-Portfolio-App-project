# 📱 Personal Portfolio Android App

## This Personal Portfolio is an Android app I built during my internship at CODTECH as a project; this is not my personal portfolio; all data is for example.

## 📌 Intern Project Details
* **INTERN ID:** CITS2358
* **FULL NAME:** Ashu Meena
* **NO. OF WEEKS:** 6 Weeks
* **PROJECT NAME:** Professional Student Developer Portfolio
* **PROJECT SCOPE:** An Android portfolio application that serves as a highly interactive, digital resume. It allows the developer to showcase their skills, dynamically load their open-source GitHub projects, provide a downloadable resume, and offer a direct contact form for recruiters. The project employs a premium glassmorphism UI with animated mesh gradients to create a "WOW" first impression.

---

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?&style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=android&logoColor=white)


## 📖 Project Description
**Ashu Portfolio** is a modern Android application built to simplify and elevate the way a software developer presents their work to recruiters and peers. The application is divided into several distinct sections:

* **🏠 Home Dashboard:** Features a massive, high-contrast gradient hero section, a dynamic Lottie animation profile, and quick actions to download a resume or send an email.
* **🎓 About & Education:** A clean timeline view of the developer's background, education (B.Tech Computer Science), and career aspirations.
* **💻 Skills Matrix:** A visual dashboard of technical proficiencies featuring frosted glass progress bars and animated loading states.
* **📂 Live Projects Feed:** A dynamic screen connected directly to the GitHub API that fetches and displays real-time repositories, including star counts, languages, and descriptions.
* **✉️ Contact Portal:** A dedicated screen that allows recruiters to draft and send emails directly through the OS Intent system without needing a complex backend.

---

## 🛠️ Technology Stack
* **Language:** Kotlin
* **UI Framework:** Jetpack Compose *(featuring a custom Obsidian & Neon color palette, glassmorphism effects, translucent borders, and an infinite animated Canvas mesh background)*
* **Architecture:** MVVM (Model-View-ViewModel)
* **Dependency Injection:** Built-in ViewModel factories
* **Navigation:** AndroidX Navigation Compose *(handles bottom navigation bar and route arguments seamlessly)*
* **Networking Library:** Retrofit & OkHttp *(for connecting to the GitHub REST APIs)*
* **Animations:** Lottie Compose *(for vector-based hero animations)*
* **System Services:** Android DownloadManager *(for resume PDF downloading)* & Intent Actions *(for email routing)*

---

## 🌐 Data Integrations & Networking
To ensure the portfolio is always up-to-date without requiring app updates, the application relies on external APIs and native OS integrations.

### Data Models & Endpoints
* **`GithubRepo`:** Data class mapped to the GitHub API response containing repository ID, name, description, primary language, star count, and HTML URL.
* **`GithubApiService`:** A Retrofit interface defining the GET request to `https://api.github.com/users/ashu-meena2420/repos`.

### Native OS Integrations
* **DownloadManager API:** Used to securely download the developer's PDF resume directly into the device's public `Downloads` directory, complete with a system notification.
* **ACTION_SENDTO Intent:** Used in the Contact screen to securely pass user-inputted name, email, and message into the device's default email client, pre-addressed to the developer.

---

## 📂 Folder Directory Structure
```text
app/src/main/java/com/example/ashuportfolio/
├── data/
│   ├── GithubApi.kt                 # Retrofit client, API interface, and data models
│   └── PortfolioRepository.kt       # Local repository for static skills and education data
├── theme/
│   ├── Color.kt                     # Custom Obsidian Black, Neon Cyan, and Deep Space Blue palette
│   ├── Theme.kt                     # Material3 theme configuration enforcing dark mode
│   └── Type.kt                      # Typography configurations
├── ui/
│   ├── components/
│   │   ├── AnimatedBackground.kt    # Canvas-based animated glowing mesh gradient
│   │   └── Components.kt            # Reusable glassmorphism cards, gradient buttons, and skill bars
│   └── screens/
│       ├── MainScreen.kt            # Scaffold and Bottom Navigation handler
│       ├── HomeScreen.kt            # Lottie hero animation and quick actions
│       ├── AboutScreen.kt           # Education and background timeline
│       ├── SkillsScreen.kt          # Technical proficiency matrices
│       ├── ProjectsScreen.kt        # Dynamic GitHub repository feed
│       └── ContactScreen.kt         # Intent-based email form
├── viewmodel/
│   └── ProjectsViewModel.kt         # State management and coroutine launcher for API calls
└── MainActivity.kt                  # App entry point wrapping the NavHost in the AnimatedBackground
```

---

## 🚀 How to Set Up and Run the Project

### Prerequisites
* Android Studio (Jellyfish or higher)
* Java Development Kit (JDK) 17
* An active internet connection *(for fetching Lottie animations and GitHub repos)*

### 1. Clone & Build
1. Open the project in **Android Studio**.
2. Let Gradle sync and download libraries (including Compose, Retrofit, OkHttp, and Lottie).

### 2. Install
Build and install the app on an emulator or physical device by clicking the run button in the IDE, or execute this command in the terminal:
```bash
./gradlew installDebug
```

---

## ✅ Testing and Verification
* **Dynamic Data Fetch:** Open the app and navigate to the "Projects" tab. Verify that the loading indicator spins and successfully fetches the live public repositories from the `ashu-meena2420` GitHub account.
* **Resume Download:** On the Home Screen, tap "Download Resume". Pull down the Android system notification shade to verify that the PDF is being downloaded by the native DownloadManager.
* **Contact Intent:** Navigate to the "Contact" tab, fill out the form, and tap "Send Message". Verify that the device's email client (e.g., Gmail) opens with the "To", "Subject", and "Body" fields properly pre-filled.
* **UI/UX Verification:** Navigate through the bottom tabs to ensure the animated mesh background persists smoothly behind all screens without clipping or overlapping the glassmorphism cards.

---

## 🎯 Project Deliverables
* Compiling project source code with premium UI/UX.
* Integrated network fetching via Retrofit.
* Comprehensive README file documenting the project stack, setup steps, and architecture.
