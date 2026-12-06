# About

Sonette is an Android Music Streaming and Sharing application built using Jetpack Compose and Kotlin. 

Sonette aims to provide users with comfortable streaming and engaging social interactability.

## Supported Android Versions

Sonette supports Android 11.0 (API level 30) and above.

## Note: Android Studio

This project relies on Android Studio for development.

To set up Android Studio, follow [The official installation guide](https://developer.android.com/studio/install)

# Setting Up the Project

To set up the project, follow these steps:

1. Clone the repository to your local machine using the following command:
   ```shell
   git clone
   ```
   Or via Android Studio by selecting "Get from Version Control" and entering the repository URL.

2. Open the project in Android Studio.
   - Click "Trust the project" when prompted to do so.

   - Wait for Gradle to sync and build the project. This may take a few minutes.

3. Resolve any dependencies if prompted by Android Studio.
   - There may be JDK mismatches or SDK problems also. Make sure to follow up with these errors and resolve them.
4. Run the application.
   - If you do not have an Android device, Android Studio provides an emulator that you can use to run the application.
   - You can also build the release build (non-debug version) of Sonette with  the following command:
   ```shell
      .\gradlew build assembleRelease
   ```

# Project Directories

The main app directory can be found here:

```
   .\Sonette\app\src\main\java
```

The application test directory can be found here:

```
   .\Sonette\app\src\test
```

After running the release build command the resulting `.apk` file can be found here:

```dir
   .\Sonette\app\build\outputs\apk\release
```