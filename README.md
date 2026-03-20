# 🛠️ Buddy AI

Your personal AI voice assistant for Android.

## Features

- 🎤 **Voice Input** — Tap the mic to talk to Buddy
- 💬 **Chat Interface** — Type messages with a clean dark UI
- 🔊 **Text-to-Speech** — Buddy reads responses aloud
- ⚙️ **Configurable** — Use any OpenAI-compatible API
- 🎯 **Android Assistant** — Set as default assistant (long-press home)

## Setup

1. Download the APK from [Releases](../../releases) or [Actions](../../actions)
2. Install on your Android device (enable "Install from unknown sources")
3. Open the app → tap ⚙️ Settings
4. Enter your API key and endpoint:
   - **API Key:** Your OpenAI / Abacus / any provider key
   - **API URL:** `https://api.openai.com/v1/chat/completions` (or your provider's URL)
   - **Model:** `gpt-4o-mini`, `claude-sonnet-4-20250514`, etc.

## Set as Default Assistant

To trigger Buddy by long-pressing the home button:
1. Go to Android Settings → Apps → Default Apps → Digital Assistant
2. Select "Buddy AI"

## Build from Source

```bash
./gradlew assembleDebug
# APK at: app/build/outputs/apk/debug/app-debug.apk
```

## Tech Stack

- Kotlin + Android SDK
- Android SpeechRecognizer (STT)
- Android TextToSpeech (TTS)
- OkHttp for API calls
- Material Design 3

## Coming Soon

- Wake word detection ("Hey Buddy")
- Conversation history persistence
- Custom TTS voices (ElevenLabs)
- Power button shortcut
- Widget for quick access

Built with ❤️ by Buddy
