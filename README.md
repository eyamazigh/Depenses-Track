# 💰 DepenseApp — Personal Budget Tracker

An Android mobile application that helps users track and manage their personal expenses across multiple spending categories, built with Firebase and developed using the Scrum agile methodology.

---

## 🌟 About the Project

DepenseApp was designed to help users take control of their finances by logging daily expenses per category, setting budgets, and tracking spending over time. The app features user authentication, a clean category-based navigation system, and real-time data storage using Firebase.

---

## 📱 Screens & Activities

| Screen | Description |
|--------|-------------|
| `MainActivity` | Main dashboard — category navigation hub |
| `log_in` | User login with email & password, show/hide password toggle |
| `sign_up` | New user registration |
| `home` | Budget entry with calendar date picker |
| `health` | Health expenses tracking |
| `bills` | Bills & utilities tracking |
| `fun` | Entertainment expenses tracking |
| `hang_out` | Social/hangout expenses tracking |
| `add` | Add new expense category |
| `res` | Results / expense summary screen |

---

## 🛠️ Tech Stack

- **Language:** Java
- **Platform:** Android (Android Studio)
- **Database:** Firebase (real-time cloud storage)
- **Authentication:** Firebase Authentication
- **UI:** Android XML layouts, custom drawables & fonts
- **Methodology:** Scrum (sprint planning, task management via JIRA)

---

## 💡 Features

- User authentication (Sign up / Log in) with password visibility toggle
- Category-based expense tracking: Home, Health, Bills, Fun, Hang Out
- Budget entry with interactive calendar date picker
- Input validation with user-friendly toast notifications
- Custom UI with branded icons per category (bills, health, leisure, home, hangout)
- Firebase real-time database integration for persistent data storage
- Custom fonts and rounded UI components for a polished look
- Add new expense categories dynamically

---

## 📁 Project Structure

```
DepenseApp/
│
└── app/src/main/
    ├── AndroidManifest.xml
    │
    ├── java/com/example/depenseapp/
    │   ├── MainActivity.java       # Dashboard & navigation
    │   ├── log_in.java             # Login screen
    │   ├── sign_up.java            # Registration screen
    │   ├── home.java               # Home budget + calendar
    │   ├── health.java             # Health expenses
    │   ├── bills.java              # Bills expenses
    │   ├── fun.java                # Fun/entertainment expenses
    │   ├── hang_out.java           # Hangout expenses
    │   ├── add.java                # Add category
    │   └── res.java                # Results/summary
    │
    ├── res/
    │   ├── layout/                 # XML UI layouts per screen
    │   ├── drawable/               # Icons & UI components
    │   └── font/                   # Custom fonts
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest version)
- Android SDK
- A Firebase project (for authentication & database)

### Setup

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/depense-app.git

# Open in Android Studio
File → Open → select the project folder
```

**Firebase Setup:**
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project
3. Add an Android app with package name `com.example.depenseapp`
4. Download `google-services.json` and place it in the `app/` directory
5. Enable **Authentication** (Email/Password) and **Realtime Database**

### Run
Connect an Android device or start an emulator, then click **Run** in Android Studio.

---

## 🔄 Agile Methodology

This project was developed using the **Scrum framework**:
- Tasks managed and tracked via **JIRA**
- Regular sprint planning and review sessions
- Collaborative team workflow with defined roles

---

## 📅 Project Info

- **Year:** 2021–2024 (License degree project — ESEN)
- **Type:** Academic Android mobile application
- **Team project:** Developed collaboratively using Scrum

---

## 📬 Contact

Eya Mazigh — eyamazigh20@gmail.com  
LinkedIn: [linkedin.com/in/mazigh-eya](https://www.linkedin.com/in/mazigh-eya)
