# GitHub User App

Android app I made for the final project of Dicoding's course **"Belajar Fundamental Aplikasi Android"**. The project was reviewed and **Accepted** by Dicoding mentors, with all checklist items marked as fulfilled.

## 📌 Status
✅ Accepted — Dicoding Academy Submission

## 🛠 Tech Stack
Kotlin · REST API (GitHub Users API)

## ✨ Features
- Search GitHub users
- Search uses **debounce** — the app waits until the user stops typing before calling the API, instead of calling it on every keystroke
- **Add** a user to favorites
- **Remove** a user from favorites
- Page showing the list of favorite users
- **Settings** to change the app theme (light/dark)
- Keeps all features from the previous submission

## ✅ Review Checklist (all passed)
- Add user to favorites
- Remove user from favorites
- Page showing favorite user list
- Settings to change theme
- Keeps all features and components from the previous submission
- App doesn't force close

## 📂 Project Structure
```
app/
 └── src/main/
      ├── java/...        → Kotlin source code (UI, API config, Favorites, Settings)
      └── AndroidManifest.xml
```

## 🚀 How to Run
1. Clone this repository
2. Open the project in **Android Studio**
3. Wait until Gradle sync is done
4. Add your own GitHub API token in `ApiConfig.kt` if needed
5. Run it on an emulator or a real device

## 👩‍💻 Author
**Yohana Putrisia Sitohang** — [LinkedIn](https://linkedin.com/in/yohanasitohang)
