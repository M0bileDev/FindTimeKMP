# FindTimeKMP 🌍🕐

A **Kotlin Multiplatform** timezone utility app built with **Compose Multiplatform**, targeting **Android**, **iOS**, and **Desktop (JVM)**. FindTimeKMP helps users manage timezones, view world clocks, and find overlapping meeting times across different time zones.

Inspired by the [Kodeco](https://www.kodeco.com/) *Kotlin Multiplatform by Tutorials* book, modernized with Compose Multiplatform for a fully shared UI across all platforms.

---

## Features

- **World Clocks** — View the current time in your local timezone and any selected timezones around the world.
- **Timezone Browser** — Browse and select from all available IANA timezones.
- **Find Meeting Time** — Search for overlapping available hours across multiple timezones to schedule meetings that work for everyone.
- **Cross-Platform UI** — A single Compose Multiplatform codebase renders native-feeling UI on Android, iOS, and Desktop.

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Kotlin 99%, Swift 1% (iOS entry point) |
| **UI Framework** | Compose Multiplatform |
| **Multiplatform** | Kotlin Multiplatform (KMP) |
| **Date/Time** | `kotlinx-datetime` |
| **Logging** | Napier |
| **Build System** | Gradle (Kotlin DSL), Version Catalogs |

## Project Structure

```
FindTimeKMP/
├── composeApp/                    # Shared Compose Multiplatform module
│   └── src/
│       ├── commonMain/            # Shared code (UI, business logic, timezone helpers)
│       ├── androidMain/           # Android-specific implementations
│       ├── iosMain/               # iOS-specific implementations (Kotlin/Native)
│       └── jvmMain/               # Desktop-specific implementations (Kotlin/JVM)
├── iosApp/                        # iOS entry point (Xcode project)
├── gradle/                        # Gradle wrapper & version catalogs
├── build.gradle.kts               # Root build script
└── settings.gradle.kts            # Project settings
```

## Getting Started

### Prerequisites

- **Android Studio** (Ladybug or newer recommended) with the Kotlin Multiplatform plugin
- **JDK 17+**
- **Xcode 15+** (for iOS builds, macOS only)

### Build & Run

#### Android

```bash
# macOS / Linux
./gradlew :composeApp:assembleDebug

# Windows
.\gradlew.bat :composeApp:assembleDebug
```

Or use the `composeApp` run configuration in Android Studio and select an emulator/device.

#### Desktop (JVM)

```bash
# macOS / Linux
./gradlew :composeApp:run

# Windows
.\gradlew.bat :composeApp:run
```

#### iOS

Open the `iosApp/` directory in Xcode and run on a simulator or device. Alternatively, use the iOS run configuration from Android Studio (requires the KMP plugin).

## Screenshots

*Coming soon*

---

## Roadmap

The following phases outline planned enhancements to add data persistence, cloud storage, and cross-device synchronization.

### Phase 1 — Local Persistent Storage (Save on Disk)

> Save user-selected timezones and preferences locally so they survive app restarts.

- [ ] Integrate a KMP-compatible local storage solution (e.g., [multiplatform-settings](https://github.com/russhwolf/multiplatform-settings), [KStore](https://github.com/xxfast/KStore), or [DataStore](https://developer.android.com/kotlin/multiplatform/datastore))
- [ ] Define data models for user preferences (selected timezones, meeting search parameters, theme preferences)
- [ ] Implement a `LocalDataSource` interface in `commonMain` with platform-specific `expect`/`actual` implementations
- [ ] Persist selected timezone list across app sessions
- [ ] Persist last-used meeting search configuration (start/end hours, selected zones)
- [ ] Add error handling and data migration strategy for schema changes
- [ ] Write unit tests for local storage read/write operations

### Phase 2 — Remote Storage with Firebase Cloud Firestore

> Store user data remotely in Firebase Cloud Firestore so it is backed up in the cloud.

- [ ] Integrate the [Firebase Kotlin SDK](https://github.com/GitLiveApp/firebase-kotlin-sdk) for KMP (or use `expect`/`actual` with native Firebase SDKs per platform)
- [ ] Set up a Firebase project with Cloud Firestore database
- [ ] Design Firestore document schema:
  ```
  users/{userId}/
  ├── preferences          # Theme, locale, default view
  └── timezones/           # Selected timezone entries
      ├── {timezoneId_1}   # e.g., "America/New_York"
      └── {timezoneId_2}   # e.g., "Europe/Warsaw"
  ```
- [ ] Implement a `RemoteDataSource` interface with Firestore CRUD operations
- [ ] Add Firebase Authentication (anonymous or Google Sign-In) to scope data per user
- [ ] Handle Firestore security rules to protect user data
- [ ] Implement offline support via Firestore's built-in offline persistence
- [ ] Write integration tests against Firestore emulator

### Phase 3 — Cross-Device Synchronization

> Keep timezone selections and preferences in sync across all of a user's devices in real time.

- [ ] Implement a `SyncManager` / `Repository` layer that coordinates between `LocalDataSource` and `RemoteDataSource`
- [ ] Use Firestore snapshot listeners for real-time sync — changes on one device propagate instantly to others
- [ ] Define a conflict resolution strategy (e.g., last-write-wins with server timestamps, or merge-based for timezone lists)
- [ ] Handle offline-to-online transitions gracefully:
  - Queue local changes while offline
  - Reconcile with remote state when connectivity is restored
- [ ] Add a sync status indicator in the UI (synced / syncing / offline)
- [ ] Support initial data seeding on new devices (pull remote data on first login)
- [ ] Optimize Firestore reads with caching and batched writes to minimize costs
- [ ] Write end-to-end tests simulating multi-device scenarios
- [ ] Consider adding a manual "force sync" option for the user

### Future Ideas

- [ ] User accounts with profile management
- [ ] Share timezone collections with other users / teams
- [ ] Widget support (Android Glance, iOS WidgetKit) with synced data
- [ ] Web (Wasm) target support
- [ ] Push notifications for upcoming meetings across timezones

---

## Contributing

Contributions are welcome! Feel free to open an issue or submit a pull request.

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

## License

This project is for educational purposes.

## Acknowledgments

- [Kodeco](https://www.kodeco.com/) — *Kotlin Multiplatform by Tutorials*
- [JetBrains](https://www.jetbrains.com/) — Kotlin Multiplatform & Compose Multiplatform
- [kotlinx-datetime](https://github.com/Kotlin/kotlinx-datetime) — Multiplatform date/time library
