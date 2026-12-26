# Orange Price Calculator

A lightweight, offline Android calculator designed for displaying large price numbers during video recording.

## Overview

Enter prices quickly, perform basic arithmetic, press equals, and the calculator hides all buttons to show only the calculated result in extremely large black digits on a full-screen orange background. The device switches to landscape orientation for presentation mode.

Ideal for live video, streaming, and on-camera price displays.

## Features

- iPhone-inspired premium calculator UI with orange gradient background
- Circular, glassmorphism-style buttons with smooth press animations
- Basic arithmetic: addition, subtraction, multiplication, division
- Percentage (%) and positive/negative toggle (±)
- Decimal number support
- All Clear (AC) and consecutive calculations
- Division-by-zero handling
- Floating-point error avoidance (clean results without trailing zeros)
- Presentation mode: equals hides all buttons, shows result in huge black digits
- CSS font-size: 366px for the result with dynamic scaleX fitting
- Landscape orientation auto-switch on equals
- Immersive full-screen mode (status/navigation bars hidden)
- Small circular back button (top-left) to return to calculator
- Physical Android back button support
- Works 100% offline — no internet, no external resources
- No camera, storage, location, or contacts permissions
- Optimized for older Android phones (min SDK 23)
- Disables pinch-zoom, double-tap zoom, and accidental scrolling

## Technology Stack

- Native Android (Kotlin)
- Android WebView rendering local HTML/CSS/JS
- HTML5, CSS3, Vanilla JavaScript (no external libraries)
- Gradle Kotlin DSL build system
- GitHub Actions for automated APK compilation

## Folder Structure

```
Calculator/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/
│       │   └── index.html        # Calculator UI + logic (bundled locally)
│       ├── java/com/orangeprice/calculator/
│       │   └── MainActivity.kt   # WebView, orientation, JS bridge
│       ├── res/
│       │   ├── drawable/
│       │   ├── mipmap-mdpi/
│       │   │   ├── ic_launcher.xml
│       │   │   └── ic_launcher_round.xml
│       │   └── values/
│       │       ├── strings.xml
│       │       └── themes.xml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── .gitignore
├── README.md
├── gradlew
├── gradlew.bat
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.properties
│       └── gradle-wrapper.jar
└── .github/
    └── workflows/
        └── android-build.yml
```

## Opening in VS Code

1. Open VS Code.
2. File → Open Folder → select /home/kali/Calculator.
3. Install the "Extension Pack for Kotlin" and "Android" extensions (optional).
4. No Android Studio is required.

## Building Locally (Kali Linux)

### Install dependencies

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk wget curl unzip zip
```

### Install Android SDK command-line tools

```bash
cd ~
mkdir -p android-sdk/cmdline-tools
cd android-sdk/cmdline-tools
wget https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip
unzip commandlinetools-linux-11076708_latest.zip
mv cmdline-tools latest
cd ..
```

### Set environment variables

Add to ~/.bashrc or ~/.profile:

```bash
export ANDROID_HOME=$HOME/android-sdk
export PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin
export PATH=$PATH:$ANDROID_HOME/platform-tools
```

Then run:

```bash
source ~/.bashrc
sdkmanager --install "platforms;android-34" "build-tools;34.0.0"
sdkmanager --licenses
```

### Generate the Gradle wrapper (required for ./gradlew)

The repository does not bundle gradle/wrapper/gradle-wrapper.jar. Install Gradle first, then generate it:

```bash
sudo apt install -y gradle
cd /home/kali/Calculator
gradle wrapper --gradle-version 8.5
```

### Build the APK

```bash
cd /home/kali/Calculator
chmod +x gradlew
./gradlew :app:assembleDebug
```

The debug APK will be at:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Uploading to GitHub

```bash
cd /home/kali/Calculator
git init
git add .
git commit -m "Initial commit: Orange Price Calculator"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/calculator.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username.

## GitHub Actions

Pushing to the main branch (or running the workflow manually via the Actions tab) triggers `.github/workflows/android-build.yml`, which:

1. Sets up JDK 17 and the Android SDK
2. Accepts Android SDK licenses
3. Builds the debug APK with Gradle 8.5
4. Uploads `app-debug.apk` as a downloadable artifact

### Downloading the APK from GitHub Actions

1. Go to your repository on GitHub → Actions tab.
2. Select the **Android Build** workflow run.
3. Under **Artifacts**, download `app-debug-apk`.
4. Unzip to get `app-debug.apk`.

### Optional release signing (GitHub Secrets)

To sign a release build, add these secrets in your repository (**Settings → Secrets and variables → Actions**):

- `RELEASE_STORE_FILE` — base64-encoded keystore file
- `RELEASE_STORE_PASSWORD` — keystore password
- `RELEASE_KEY_ALIAS` — key alias
- `RELEASE_KEY_PASSWORD` — key password

Then add a signing config in `app/build.gradle.kts` referencing `System.getenv(...)`. Never commit keystore files or passwords.

## Installing on an Android Phone

1. Transfer `app-debug.apk` to your phone (USB, Bluetooth, or download from GitHub Actions).
2. On the phone, enable **Install unknown apps** for your file manager / browser.
3. Open the APK and tap **Install**.
4. Launch **Orange Price Calculator**.

## Usage

1. Enter a price using the number buttons.
2. Press an operator (+, −, ×, ÷) and enter the next number.
3. Press = to calculate.
4. The calculator hides and the result appears in huge black digits on an orange full-screen background (landscape).
5. Tap the small back button (top-left) or press the Android back button to return to the calculator.

## Troubleshooting

**Gradle build fails / sdkmanager not found**
- Install Android SDK command-line tools and set ANDROID_HOME as shown above.
- Run sdkmanager --licenses to accept licenses.

**./gradlew: Permission denied**
- Run chmod +x gradlew.

**gradle-wrapper.jar missing / ./gradlew fails**
- Run `gradle wrapper --gradle-version 8.5` after installing Gradle, or use GitHub Actions to build.

**APK won't install**
- Enable installation from unknown sources on the device.
- Ensure minSdkVersion 23 is satisfied (Android 6.0+).

**WebView shows blank / calculator does not load**
- The HTML is loaded from file:///android_asset/index.html; ensure the asset is bundled in the APK.
- No internet connection is required.

**Result digits clipped in presentation mode**
- The script applies transform: scaleX() automatically to keep the full result visible while keeping font-size: 366px.
- Works for 4-digit and 5-digit results.

## License

MIT
