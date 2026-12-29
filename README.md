# Student Helper

A simple Android app that helps students organise their studies. Students can store notes, add the subjects they are studying, rate their expertise in each subject out of 100, and search a topic to get a suggestion for which AI study mode to use.

Built for the **Mobile Application Development** course using **Java** and **XML**, developed with Android Studio and Gemini (vibe coding), and tracked on GitHub.

## Features

- **Notes:** add, edit and delete notes (title, content, optional subject, date) and search them by title or content
- **Subjects:** add, edit and delete the subjects you are currently studying
- **Expertise level:** set a 0-100 level per subject with a slider and see it as a progress bar
- **Study Helper:** enter a topic and pick a subject, and the app suggests an AI study mode (step-by-step solver, explain simply, quiz me, summarize, flashcards) with a ready-made prompt you can copy
- **Home dashboard:** shows the number of subjects and notes, the expertise bars, and your weakest subject
- **Extras:** empty-state messages, input validation, and screen rotation support

## How the Study Helper works

The suggestion is rule-based (no internet or API needed):

1. The topic is checked for keywords, for example *solve / numerical / code* gives **Step-by-step solver**, *theory / concept / define* gives **Explain simply**, *exam / revise / test* gives **Quiz me**, *chapter / long / summary* gives **Summarize**, and *memorize / terms* gives **Flashcards**. If nothing matches, it defaults to **Explain simply**.
2. The chosen subject's expertise adjusts the level: below 40 is beginner, 40-70 is intermediate with examples, and above 70 is advanced.
3. The app shows the mode, a short reason, and a prompt you can copy into any AI tool.

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java |
| UI | XML layouts, Material Components |
| Database | Room (SQLite), stored locally on the device |
| Architecture | Fragments, ViewModel, LiveData, ViewBinding |
| Lists | RecyclerView with adapters |
| Build | Gradle (Groovy DSL) |
| IDE | Android Studio with Gemini |
| Version control | Git and GitHub |

## Screenshots

Add your screenshots to a `screenshots` folder and update the file names below.

| Home | Subjects | Notes | Study Helper |
|---|---|---|---|
| ![Home](screenshots/home.png) | ![Subjects](screenshots/subjects.png) | ![Notes](screenshots/notes.png) | ![Study Helper](screenshots/study_helper.png) |

## How to Run

1. Install **Android Studio** (latest stable version).
2. Clone the repository:
   ```
   git clone https://github.com/bali38/StudentHelper.git
   ```
3. Open Android Studio, choose **File > Open**, and select the `StudentHelper` folder.
4. Wait for the Gradle sync to finish (click **Sync Now** if asked).
5. Connect an Android phone with USB debugging turned on, or create an emulator in Device Manager.
6. Press the green **Run** button.

**Requirements:** Android 8.0 (API 26) or higher.

## Project Structure

```
app/src/main/
  java/com/example/studenthelper/   Activities, fragments, adapters, Room database, Study Helper logic
  res/layout/                       XML screen layouts
  res/menu/                         Bottom navigation menu
  res/values/                       Colors, strings, themes
```

## Possible Future Improvements

- Study timer and to-do list with deadlines
- Dark mode toggle
- Optional Gemini API integration for live study guidance
- Cloud backup and sync

## Author

Made by Ali as a university project for Mobile Application Development.
