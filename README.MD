# 📚 NotesShareApp

NotesShareApp is an Android application developed using Java and Firebase that allows students to upload, share, search, and manage academic notes category-wise. The application provides a simple and user-friendly platform for accessing study materials anytime and anywhere.

## 🚀 Features

- User Registration and Login using Firebase Authentication
- Upload Notes with:
  - Title
  - Subject
  - Category
  - PDF Link
- View Notes uploaded by all users
- My Notes section to view personal uploads
- Category-wise note organization
- Search notes by title or subject
- Open notes directly from PDF links
- Delete notes (only by the owner)
- Firebase Firestore integration for real-time data storage

## 📂 Categories Supported

- AI (Artificial Intelligence)
- DSBDA (Data Science & Big Data Analytics)
- SMA (Software Modelling Architecture)
- WT (Web Technology)
- Internship
- DBMS (Database Management System)
- TOC (Theory of Computation)
- SPOS (System Programming & Operating System)
- CNS (Computer Networks & Security)
- IOT (Internet of Things)
- OOP (Object Oriented Programming)
- DSA (Data Structure & Algorithms)

## 🛠️ Technologies Used

- Java
- Android Studio
- Firebase Authentication
- Firebase Firestore
- XML
- RecyclerView
- Material Design Components


## 📋 System Requirements

### Hardware Requirements
- Processor: Intel Core i3 or above
- RAM: 4 GB or higher
- Storage: 500 MB free space

### Software Requirements
- Android Studio
- Android SDK
- Firebase Account
- JDK 8 or above
- Android Device (Android 7.0+)

## ⚙️ Installation

1. Clone the repository

git clone https://github.com/poojapawara16/NotesShareApp.git

2. Open the project in Android Studio.

3. Connect Firebase to the project.

4. Add your `google-services.json` file to:

app/google-services.json

5. Sync Gradle and run the application.

## 📊 Project Structure


com.example.notesshareapp
│
├── LoginActivity
├── RegisterActivity
├── HomeActivity
├── UploadActivity
├── ViewNotesActivity
├── CategoryActivity
├── NotesAdapter
│
└── Firebase
     ├── Authentication
     └── Firestore Database

## 🔒 Security Features

- User authentication using Firebase Authentication
- Notes can only be deleted by the owner
- User-specific note management

## 🎯 Future Enhancements

- PDF upload directly from device
- Download notes functionality
- User profile management
- Favorites/Bookmarks
- Dark Mode support
- Note rating and feedback system

## 👨‍💻 Developer

Name: Pooja Pawara

Project: NotesShareApp

Technology Stack: Android (Java) + Firebase

## 📄 License

This project is developed for educational and learning purposes.