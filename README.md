# 🏦 Banking Account Management - Android Client Application

## 📋 Project Description

A professional Android application for managing bank accounts via a REST API. This project implements full CRUD (Create, Read, Update, Delete) operations with support for both JSON and XML serialization formats.

**Author: Halmaoui Abdellah**

### 🎯 Educational Objectives

- Consume REST services in an Android environment
- Utilize Retrofit for efficient API communication
- Implement RecyclerView for dynamic data presentation
- Handle advanced JSON/XML conversions
- Apply layered software architecture
- Leverage Material Design for a premium UI/UX

## 🏗️ Project Architecture

```
Account-Client-REST-Android/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/halmaoui/accountclient/
│   │   │   │   ├── MainActivity.java           # Primary activity
│   │   │   │   ├── entities/                   # Data models (Account, AccountList)
│   │   │   │   ├── api/                        # API service interfaces
│   │   │   │   ├── config/                     # Retrofit configuration
│   │   │   │   ├── repository/                 # Data access layer
│   │   │   │   └── adapter/                    # RecyclerView adapters
│   │   │   ├── res/                            # Resource files
│   │   │   └── AndroidManifest.xml
│   └── build.gradle
├── gradle/
├── build.gradle
└── settings.gradle
```

## 🚀 Technologies

- **Android SDK 34**
- **Retrofit 2.9.0** - HTTP Client
- **Gson 2.9.0** - JSON Serialization
- **SimpleXML 2.7.1** - XML Parsing
- **Material Components 1.10.0**
- **Java 8**

## 📱 Features

### ✅ Professional CRUD Operations

1. **CREATE** - Efficiently add new accounts with balance and type selection.
2. **READ** - Dynamic list display with JSON/XML toggle.
3. **UPDATE** - Real-time modification of account details.
4. **DELETE** - Secure account removal with confirmation.

### 🎨 Premium UI

- Full Material Design 3 implementation
- Responsive layouts with ConstraintLayout
- Intuitive user feedback and micro-interactions

## 🔧 Installation & Configuration

### Prerequisites

- Android Studio (Electric Eel or newer)
- JDK 17+
- Backend REST API running on port 8082

### Setup

1. **Open the Project** in Android Studio.
2. **Synchronize Gradle** files.
3. **Configure API URL** in `config/RetrofitClient.java` if necessary (Default: `http://10.0.2.2:8082/`).
4. **Deploy** to an emulator or physical device.

## 🌐 REST Endpoints

| Method | Endpoint | Description | Format |
|---------|----------|-------------|--------|
| GET | `/api/comptes` | Fetch all accounts | JSON/XML |
| GET | `/api/comptes/{id}` | Fetch account by ID | JSON |
| POST | `/api/comptes` | Register new account | JSON |
| PUT | `/api/comptes/{id}` | Update account data | JSON |
| DELETE | `/api/comptes/{id}` | Remove account | - |

## 👨‍🏫 Author

**Halmaoui Abdellah**  
Professional Software Development - Mobile
