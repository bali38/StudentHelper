# Student Helper

**Student Helper** is a comprehensive Android application designed to help students manage their subjects, notes, and study preparation efficiently. Built entirely using **Java** and **XML layouts** (no Kotlin, no Jetpack Compose).

## Features

- **Authentication & Security**:
  - Splash Screen on launch.
  - Login screen with local simulation via `SharedPreferences` (`AuthManager`).
  - Account Registration, Forgot Password recovery simulation, and Password Reset.
- **Dashboard (Home)**:
  - User greeting and account info header.
  - Overview statistics (Total Subjects, Total Notes).
  - Target for Improvement ("Weakest Subject" card with expertise progress bar).
  - Quick navigation grid module cards (Notes, Subjects, Study Helper, Profile).
- **Subjects Management**:
  - RecyclerView list of subjects from Room database with expertise progress bars and percentage numbers.
  - Add, Edit, and Delete subjects via Dialogs and Subject Popup Menus.
- **Notes Management (with Tabs)**:
  - Tab navigation using `TabLayout` and `ViewPager2`:
    - **All Notes**: Full list of notes with real-time search filtering by title/content, and note Context Menu (Edit/Delete).
    - **Recent**: Notes created within the last 7 days.
  - Add and Edit notes with subject assignment via Room foreign keys and Spinners.
- **AI Study Helper**:
  - Rule-based study mode recommendation engine based on topic keywords and subject expertise levels.
  - One-tap "Copy to Clipboard" for ready-made AI tutor prompts.
- **Navigation & Menus**:
  - Navigation Drawer (`DrawerLayout` & `NavigationView`) synced with Bottom Navigation.
  - Toolbar Options Menu (Profile, Settings, About, Logout).

## Data Architecture & Persistence

- **Room Database / SQLite**:
  - Entities: `Subject` (id, name, expertise 0-100) and `Note` (id, title, content, subjectId, dateCreated).
  - DAOs: `SubjectDao` and `NoteDao` providing `LiveData` streams.
  - Singleton `AppDatabase` with background thread execution via `ExecutorService`.
- **SharedPreferences**:
  - User credentials and session management handled by `AuthManager`.

## Navigation Flow

1. **`SplashActivity`** (2s delay) ➔ **`LoginActivity`**
2. **`LoginActivity`** ➔ (Successful Login) ➔ **`MainActivity`** (Dashboard / Home)
3. **`MainActivity`**:
   - Navigation Drawer / Bottom Navigation / Dashboard Quick Cards ➔ **Home**, **Notes** (All Notes & Recent tabs), **Subjects**, **Study Helper**
   - Toolbar Options Menu / Drawer Items ➔ **Profile**, **Settings**, **About**, **Logout** (returns to Login)
