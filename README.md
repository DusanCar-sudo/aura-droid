# aura-droid

[Download Aura Droid 0.7.0 for Android 8+](https://github.com/DusanCar-sudo/aura-droid/releases/download/v0.7.0/droid-0.7.0.apk) · 49.3 MiB

SHA-256 `d3604cfea9ea7b78014e0740dece6682e1868c1867fc57f20964bc1c1f7da882`

## Live Talk

Open a connected or standalone chat, tap **Start** under **Live Talk**, and allow the microphone. Speak one turn at a time. Android transcribes your speech and Aura sends the final transcript automatically after a pause. Aura reads the reply with Android text-to-speech, then listens again. Tap **Skip** to interrupt playback or **End** to stop listening. Leaving chat also ends Live Talk. Tasks already submitted may continue.

Your Android speech services may process audio online. Transcripts go to your configured chat provider and use the same tool permissions and approvals as typed messages.

## Overview

Aura Droid is the official Android client for [Aura Code](https://github.com/DusanCar-sudo/aura-code) - a model-agnostic autonomous AI coding agent.

## Features

- 🤖 **Full Aura Integration** - Connect to your local Aura instance or remote server
- 💬 **Chat Interface** - Claude-like conversational UI with message history
- 📁 **Session Management** - Create, pin, archive, and delete chat sessions
- ⚙️ **Configurable** - Set up API keys, models, providers, and behavior settings
- ✅ **Approval Control** - Choose whether Aura asks for approval on every action or auto-approves them
- 🔓 **Sandbox-Out Mode** - Let Aura work beyond the app's sandbox when you ask for it
- 🌙 **Dark/Light Theme** - Material 3 design with automatic theme switching
- 📝 **Markdown Support** - Render markdown messages with code highlighting
- 🔧 **Multiple Modes** - Switch between Coder, Gazelle, and Architect modes

## Screenshots

| Chat Interface | Sessions | Settings | Modes |
|---|---|---|---|
| <img src="screenshots/screenshot-1-chat.jpg" width="200"/> | <img src="screenshots/screenshot-2-sessions.jpg" width="200"/> | <img src="screenshots/screenshot-3-settings.jpg" width="200"/> | <img src="screenshots/screenshot-4-modes.jpg" width="200"/> |

## Requirements

- Android 8.0 (API 26) or higher
- Local Aura server running or remote server URL

## Installation

### From Source

```bash
git clone https://github.com/DusanCar-sudo/aura-droid.git
cd aura-droid
./gradlew assembleDebug
```

Install the APK:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Setup

1. Open the app
2. Go to Settings
3. Configure your API credentials:
   - **API Key**: Your LLM provider API key
   - **Base URL**: Your Aura server URL (default: `http://localhost:8080/`)
   - **Model**: Select your preferred model
   - **Provider**: Select your LLM provider

## Architecture

- **Kotlin** - 100% Kotlin codebase
- **Jetpack Compose** - Modern declarative UI
- **Material 3** - Latest Material Design components
- **Hilt** - Dependency injection
- **Room** - Local database for sessions and messages
- **Coroutines & Flow** - Reactive programming

## Development

### Building

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```

### Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest
```

### Code Style

This project follows Kotlin coding conventions and uses ktlint for linting.

## Roadmap

- [ ] Streaming response support
- [ ] Code viewing and diff display
- [ ] File browser for coder mode
- [ ] Voice input support
- [ ] Widget for quick access
- [ ] Notifications for long-running tasks

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

[Apache-2.0](LICENSE)

## Related

- [aura-code](https://github.com/DusanCar-sudo/aura-code) - CLI version
- [Aura Website](https://aurawebsite-eta.vercel.app)

---

Built with ❤️ by [Dušan Milosavljević](https://github.com/DusanCar-sudo)
