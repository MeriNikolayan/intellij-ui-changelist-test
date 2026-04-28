# IntelliJ UI Changelist Test

This project contains an automated UI test for IntelliJ IDEA, verifying the "Create changelists automatically" option in the Version Control settings.

## Overview

- **Language:** Kotlin
- **Build Tool:** Gradle (Kotlin DSL)
- **Test Framework:** JUnit 5
- **Purpose:**  
  The test opens IntelliJ IDEA, navigates to Version Control > Changelists in Settings, enables the "Create changelists automatically" checkbox, and verifies the change.

## Test Logic

The main test is in `ChangelistUiTest.kt`:
- Launches IntelliJ IDEA Ultimate Edition.
- Imports the `JetBrains/kotlin-examples` project from GitHub.
- Opens the Settings dialog.
- Navigates to `Version Control > Changelists`.
- Enables the "Create changelists automatically" checkbox if not already enabled.
- Verifies the checkbox is checked.
- Clicks OK to save the setting.

Note:
The test uses the keyboard shortcut (Cmd + , on macOS) to open the Settings dialog for reliability and speed, rather than clicking the Settings button in the UI. This approach is less prone to UI changes and works consistently across IDE versions.


## Getting Started

### Prerequisites

- **Java 21** (or compatible JDK)
- **Kotlin 2.3.0**
- **Gradle** (wrapper included)
- **IntelliJ IDEA** (for local development)

### Clone the Repository

```bash
git clone https://github.com/MeriNikolayan/intellij-ui-changelist-test.git
cd intellij-ui-changelist-test
