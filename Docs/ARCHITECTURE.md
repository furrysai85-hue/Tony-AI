# TONY — Native Android Architecture Plan

Package: `com.tony.assistant`
Language: Kotlin 2.0.21
UI Toolkit: Jetpack Compose (Material 3, BOM `2024.12.01`)
Build System: Gradle 8.9 + Android Gradle Plugin 8.7.3 + JDK 17
SDK Targets: `minSdk = 26` (Android 8.0) • `compileSdk = 35` • `targetSdk = 35` (Android 15)

## Target Modular Folder Structure

In M0 only the minimum launchable shell exists so cloud APK compilation is verified cleanly.
Subsequent milestones add modules cleanly inside `app/src/main/java/com/tony/assistant/`:

```text
app/src/main/java/com/tony/assistant/
├── TonyApplication.kt        # App entry point (M0)
├── MainActivity.kt           # Single-activity Compose host (M0)
├── ui/
│   └── theme/                # Color, Type, Theme (M0)
├── core/                     # Shared utilities, result types, dispatchers (M1+)
├── models/                   # Domain models & DTOs (M1+)
├── networking/               # OkHttp, Retrofit, API Gateway client (M2)
├── ai/                       # AI Router, Gemini & Groq providers (M2)
├── voice/                    # SpeechRecognizer, TextToSpeech, EN/TE support (M3)
├── overlay/                  # Live Orb WindowManager overlay service (M4)
├── data/
│   ├── database/             # Room DB, DAOs, Entities (M5)
│   └── preferences/          # DataStore preferences (M5)
├── memory/                   # Hybrid local + optional Firebase cloud sync (M5)
├── repositories/             # Repository layer (M5+)
├── device/                   # Intents, SAF file access, device info (M6)
├── actions/                  # Controlled Action Registry & audit logs (M7)
├── automation/               # WorkManager triggers & workflow runner (M7-M8)
├── security/                 # Encrypted storage, confirmations, privacy (M9)
└── features/
    ├── home/                 # Home dashboard
    ├── voice/                # Voice assistant screen
    ├── chat/                 # Chat interface
    ├── history/              # Conversation history
    ├── memory/               # Memory manager
    ├── automation/           # Automation studio
    ├── reminders/            # Reminder manager
    ├── integrations/         # Connected apps
    └── settings/             # Permissions, AI providers, Personalization, Security, About
```

## Security Principles
- Least-privilege permissions: permissions are added only when their milestone requires them.
- Zero hardcoded API keys: Gemini and Groq keys must live behind a secure server-side API gateway (e.g., Cloudflare Worker) or user-managed encrypted private testing preferences.
- Signing credentials (`*.jks`, `signing.properties`) are strictly ignored in `.gitignore` and stored in GitHub Actions Secrets for M10 release builds.
