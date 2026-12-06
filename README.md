<div align="center">

# 🛍️ OnlineShopper

### Native Android shopping experience powered by REST APIs

<p>
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose"/>
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android"/>
  <img src="https://img.shields.io/badge/Material_3-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material 3"/>
</p>

<p>
  <img src="https://img.shields.io/badge/Networking-Retrofit-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/JSON-Moshi-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/Image_Loading-Coil-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/Min_SDK-27-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/Version-1.0-555555?style=flat-square"/>
</p>

<p>
  An API-driven product browsing application featuring dynamic
  product catalogs, category filtering, asynchronous image loading
  and reactive user interfaces.
</p>

<a href="#overview">Overview</a> •
<a href="#features">Features</a> •
<a href="#architecture">Architecture</a> •
<a href="#api-integration">API Integration</a> •
<a href="#technology-stack">Technology</a> •
<a href="#getting-started">Getting Started</a>

</div>

---

## Overview

OnlineShopper is a native Android shopping application prototype
built with Kotlin, Jetpack Compose and Material Design 3.

Unlike applications relying exclusively on local sample data,
OnlineShopper retrieves product information from external REST APIs
and presents it through a dynamic product browsing interface.

The project focuses on network communication, JSON deserialization,
asynchronous content loading, user-controlled API requests and
graceful error handling.

## Features

<table>
  <tr>
    <td width="50%" valign="top">
      <h3>🛍️ Product Catalog</h3>
      <ul>
        <li>Remote product data</li>
        <li>Product titles and pricing</li>
        <li>Product artwork</li>
        <li>Dynamic product list</li>
        <li>Configurable result limits</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>🔍 Product Filtering</h3>
      <ul>
        <li>Category selection dropdown</li>
        <li>Men's clothing</li>
        <li>Women's clothing</li>
        <li>Jewelry and electronics</li>
        <li>Category-specific API requests</li>
      </ul>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>🌐 Network Integration</h3>
      <ul>
        <li>REST API communication</li>
        <li>Retrofit HTTP client integration</li>
        <li>JSON deserialization with Moshi</li>
        <li>Multiple external API services</li>
        <li>HTTP logging support</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>✨ User Experience</h3>
      <ul>
        <li>Asynchronous image loading</li>
        <li>Loading indicators</li>
        <li>Image placeholders and error states</li>
        <li>User-friendly error dialogs</li>
        <li>Bonus cat image integration</li>
      </ul>
    </td>
  </tr>
</table>

## Architecture

OnlineShopper separates its presentation layer, ViewModel,
remote API services and data models.

Retrofit handles HTTP communication, Moshi converts JSON responses
into Kotlin data models, and Coil manages asynchronous image loading.

### Conceptual Architecture

```mermaid
flowchart TD
    A["Jetpack Compose UI"] -->|User Interaction| B["ShopViewModel"]

    B --> C["FakeStoreApi"]
    B --> D["CatApi"]

    C --> E["Retrofit / OkHttp"]
    D --> E

    E --> F["FakeStoreAPI"]
    E --> G["The Cat API"]

    F --> H["JSON Response"]
    G --> H

    H --> I["Moshi"]
    I --> J["Kotlin Data Models"]
    J --> B

    B -->|UI State| A

    A --> K["Coil"]
    K --> L["Remote Images"]
```

## Application Flow

```mermaid
flowchart TD
    A["Launch Application"] --> B["Request Products"]
    B --> C["Display Loading State"]
    C --> D{"Request Successful?"}

    D -->|Yes| E["Display Product Catalog"]
    D -->|No| F["Display Error Dialog"]

    E --> G{"User Interaction"}
    G -->|Change Category| H["Update Category Request"]
    G -->|Change Limit| I["Update Product Limit"]

    H --> B
    I --> B
```

The application responds to user-selected filters by requesting
updated product data and refreshing the displayed catalog.

## API Integration

### FakeStoreAPI

The primary API provides sample e-commerce product information.

**Base URL**

```text
https://fakestoreapi.com/
```

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| GET | `/products` | Retrieve product catalog |
| GET | `/products?limit={limit}` | Retrieve a limited product collection |
| GET | `/products/category/{category}` | Retrieve category-specific products |

### The Cat API

A secondary API integration retrieves a cat image as a
lighthearted addition to the shopping interface.

**Endpoint**

```text
https://api.thecatapi.com/v1/images/search
```

This integration demonstrates communication with multiple
external services within a single Android application.

## Data Models

| Model | Responsibility |
| :--- | :--- |
| `Product` | Remote product information |
| `CatImage` | Cat image API response |

The remote API responses are deserialized into Kotlin
data models using Moshi.

## Network and Error Handling

<table>
  <tr>
    <th>State</th>
    <th>Application Behavior</th>
  </tr>
  <tr>
    <td><b>Loading</b></td>
    <td>Displays loading feedback while requesting content.</td>
  </tr>
  <tr>
    <td><b>Success</b></td>
    <td>Displays the retrieved product collection.</td>
  </tr>
  <tr>
    <td><b>Request Error</b></td>
    <td>Presents a user-friendly error dialog.</td>
  </tr>
  <tr>
    <td><b>Image Loading</b></td>
    <td>Provides visual feedback while images are retrieved.</td>
  </tr>
  <tr>
    <td><b>Image Error</b></td>
    <td>Displays a fallback image when loading fails.</td>
  </tr>
</table>

## Technology Stack

| Technology | Purpose |
| :--- | :--- |
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Declarative native UI development |
| **Material Design 3** | Design system and theming |
| **ViewModel** | Application state management |
| **Retrofit** | REST API communication |
| **Moshi** | JSON deserialization |
| **OkHttp** | HTTP networking |
| **LoggingInterceptor** | HTTP request and response diagnostics |
| **Coil** | Asynchronous image loading |
| **FakeStoreAPI** | Remote sample product catalog |
| **The Cat API** | Secondary external image service |
| **Gradle Kotlin DSL** | Build and dependency management |

## Project Structure

```text
app/src/main/
├── java/de/syntax_institut/jetpack/a04_05_online_shopper/
│   ├── MainActivity.kt
│   │
│   ├── data/
│   │   ├── model/
│   │   │   ├── Product.kt
│   │   │   └── CatImage.kt
│   │   │
│   │   └── remote/
│   │       ├── FakeStoreApi.kt
│   │       └── CatApi.kt
│   │
│   └── ui/
│       ├── ShopViewModel.kt
│       └── theme/
│           ├── Color.kt
│           ├── Theme.kt
│           └── Type.kt
│
└── res/
    ├── drawable/
    │   ├── ic_image_placeholder.xml
    │   └── ic_image_error.xml
    ├── values/
    └── mipmap/
```

## API Configuration

The Cat API key is configured locally through the project's
`local.properties` file.

```properties
CAT_API_KEY=your_api_key
```

Gradle reads this value and exposes it through `BuildConfig`.

The local configuration file should remain excluded from
version control.

This approach prevents accidental publication of the key
through the source repository. However, BuildConfig values
can be extracted from compiled Android applications.

For production applications requiring confidential API credentials,
a server-side integration would be more appropriate.

## Development Focus

- REST API integration
- HTTP networking with Retrofit and OkHttp
- JSON deserialization
- Remote data modeling
- Asynchronous image loading
- Dynamic API query parameters
- Category-based filtering
- Loading and error state management
- Multiple external service integrations
- Local API configuration
- Native Android interface development

## Android Development Portfolio

| Stage | Project | Technical Focus |
| :---: | :--- | :--- |
| 01 | [Social Media UI Component Catalog](https://github.com/arj4ng/SocialMedia-UIcomponentCatalog) | Reusable UI components |
| 02 | [Social Media Android](https://github.com/arj4ng/SocialMedia-Android) | Screen composition |
| 03 | [Songify](https://github.com/arj4ng/Songify) | Reactive state and navigation |
| 04 | [Learnify](https://github.com/arj4ng/Learnify) | Collaborative development and multimedia interaction |
| 05 | **OnlineShopper** | REST APIs, networking and remote data |

## Getting Started

### Requirements

- Android Studio
- Android SDK 35
- Compatible Gradle JDK
- Android 8.1 (API 27) or newer
- Internet connection
- The Cat API key for the secondary API integration

### Installation

Clone the repository:

```bash
git clone https://github.com/arj4ng/OnlineShopper.git
cd OnlineShopper
```

Open the project in Android Studio and synchronize
the Gradle dependencies.

Add your Cat API key to `local.properties`, preserving
the existing Android SDK configuration.

Run the application on an Android emulator or
connected physical device.

### Build

```bash
./gradlew assembleDebug
```

### Android Configuration

| Configuration | Value |
| :--- | :--- |
| Minimum SDK | API 27 |
| Target SDK | API 35 |
| Compile SDK | API 35 |
| JVM Target | Java 11 |
| Version | 1.0 |

## Potential Improvements

- Product detail screens
- Shopping cart functionality
- Persistent favorites
- Product search and sorting
- Offline caching
- Pagination
- Automated networking and ViewModel tests
- Repository-based data abstraction

## Project Scope

OnlineShopper was developed as part of my Android application
development training at Syntax Institut.

The project demonstrates remote data integration and native
Android development through an e-commerce browsing experience.

It is an educational prototype and does not implement
commercial transactions or payment processing.

Product information and imagery are provided by external
sample data services.

---

<div align="center">

### Author

**Arjang Khademi**

Software Developer · UI/UX Design · Creative Technology

<a href="https://github.com/arj4ng">
  <img src="https://img.shields.io/badge/GitHub-arj4ng-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
</a>

<br/><br/>

<sub>Built with Kotlin, Jetpack Compose and REST APIs.</sub>

</div>
