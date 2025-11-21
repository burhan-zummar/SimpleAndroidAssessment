# 📝 Android Assessment – MVVM, Clean Architecture & Hilt

This repository contains a simple Android assessment project built with **MVVM**, **Clean Architecture**, **Retrofit**, and **Dagger Hilt**.  
The app is designed in two parts:

---

## 📌 Part 1 — User Input & Remote Data Fetching

- Takes user input from the UI
- Fetches details from a **remote API** using Retrofit
- Implements **MVVM architecture**
- Uses **UseCases** and **Repository pattern** (Clean Architecture)
- UI observes state using **Compose State**

---

## 📌 Part 2 — Dependency Injection with Hilt

- Adds **Dagger Hilt** for DI across:
    - ViewModel
    - Repository
    - Retrofit service
- Clean and testable dependency graph

---