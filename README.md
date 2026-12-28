# 📱 Android Versions App

##  About the Project

**Android Versions App** is a simple Android application developed using **Java** and **Android Studio** as part of the **Mobile App Development 1 – Assignment 2**.

The application displays a list of Android operating system versions, including their code names, version numbers, and logos.

Users can scroll through the list, click on any version to view a Toast message, and sort the versions alphabetically.

---

## Features

- **RecyclerView:** Displays Android versions in a vertical scrolling list.
- **CardView:** Presents each Android version in a clean and organized card.
- **Android Logos:** Displays local images stored in the drawable resources folder.
- **Item Click Handling:** Shows a Toast message containing the selected version name and number.
- **Alternate Row Colors:** Uses different background colors for even and odd items.
- **Alphabetical Sorting:** Sorts Android versions by code name (A–Z).
- **Responsive UI:** Uses ConstraintLayout to create a flexible item layout.

---

## Android Versions Included

The application includes the following **12 Android versions**:

| Code Name | Version |
|:---|:---:|
| Donut | 1.6 |
| Éclair | 2.0 – 2.1 |
| Froyo | 2.2 – 2.2.3 |
| Gingerbread | 2.3 – 2.3.7 |
| Honeycomb | 3.0 – 3.2.6 |
| Ice Cream Sandwich | 4.0 – 4.0.4 |
| Jelly Bean | 4.1 – 4.3.1 |
| KitKat | 4.4 – 4.4.4 |
| Lollipop | 5.0 – 5.1.1 |
| Marshmallow | 6.0 – 6.0.1 |
| Nougat | 7.0 – 7.1.2 |
| Oreo | 8.0 – 8.1 |

---

##  Technologies Used

- **Programming Language:** Java
- **Development Environment:** Android Studio
- **UI Design:** XML
- **RecyclerView**
- **CardView**
- **ConstraintLayout**
- **LinearLayoutManager**

---

##  Project Structure

```text
AndroidVersions/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/androidversions/
│           │       ├── MainActivity.java
│           │       ├── AndroidVersion.java
│           │       └── AndroidVersionAdapter.java
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   │   ├── activity_main.xml
│           │   │   └── item_android_version.xml
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── README.md
└── build.gradle.kts
```

---

##  How to Run the Project

1. Clone or download this repository.
2. Open the project using **Android Studio**.
3. Wait for Gradle Sync to finish.
4. Select an Android emulator or connect an Android device.
5. Click the **Run ▶** button to launch the application.

---

## 👩‍💻Author

**Student:** Lina Essam Hammad

**Course:** Mobile App Development 1

**Assignment:** Assignment 2 – Android Versions App

**Instructor:** Ibrahim O. Kaware

**Programming Language:** Java

**Development Tool:** Android Studio


<p align="center">
  <b>Developed with ❤️ as part of Mobile App Development 1</b>
</p>
