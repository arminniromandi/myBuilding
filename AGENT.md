# AGENT.md — MyBuilding (ساختمان من)

## Overview
**MyBuilding** is an Android application built to help building managers (مدیران ساختمان) manage building units, calculate and track monthly shared/water charges, view payment statuses per unit, and keep building notes.

## Tech Stack & Architecture
- **Architecture:** MVVM + Clean Architecture (`data`, `domain`, `presentation`)
- **DI:** Dagger Hilt (`@HiltAndroidApp`, `@AndroidEntryPoint`, `@HiltViewModel`)
- **UI:** Jetpack Compose + Material 3 (with Persian `YekanBakh` typography, RTL support)
- **Local Storage:** Room (`DBHandler`, `BuildingDao`, `NoteDao`) + `SharedPreferences` (`PreferencesManager`)
- **Build Config:** Kotlin `2.0.0`, AGP `8.10.0`, Compose BOM `2024.04.01`, Hilt `2.51.1`, Room `2.6.1`, `minSdk = 26`, `targetSdk = 36`

## Package Structure
Base package: `ir.arminniromandi.mybuilding`

- **`data/`**
  - `di/DatabaseModule.kt`: Hilt module providing `DBHandler`, `BuildingDao`, `NoteDao`.
  - `local/dataBase/`: Room database, DAOs, entities (`Building`, `BUser`, `CostForUnit`, `CostInMonth`, `CostInYear`, `Note`) and relations (`BuildingWithUnit`, `CostForUnitDetails`, `CostInMonthWithCosts`, `CostInYearWithMonths`).
  - `local/preferences/PreferencesManager.kt`: `showIntro` preference flag.
  - `repository/`: `BuildingRepository`, `NoteRepository`.
- **`domain/`**
  - `model/`: `MonthlyCostCommand`, `UnitMonthlyCost`.
  - `useCase/`: `CalculateMonthlyCostsUseCase`, `CheckNeedCreateNewMonthUseCase`.
- **`presentation/`**
  - `Activity/`: `MainActivity`, `IntroActivity`, plus `ui/theme/` (`Color.kt`, `Theme.kt`, `Type.kt`).
  - `navigation/`: `Screens/` (`HomeScreens`, `ScreensIntro`), `navHost/` (`MainNavHost`, `IntroNavHost`), `navBar/BottomNavigationBar.kt`.
  - `model/BottomNavItem.kt`: Bottom bar item UI.
  - `ui/`: `MainScreen.kt`, `IntroScreen.kt`, `homeScreens/` (`Home.kt`, `Add.kt`, `ShowCost.kt`, `ShowBUnit.kt`, `NoteScreen.kt`), `IntroScreens/` (`Intro.kt`, `GetInfo.kt`, `SaveData.kt`).
  - `customUi/`: `AlertDialog.kt`, `DialogText.kt`, `TextInBox.kt`.
  - `viewModel/`: `home/` (`MainViewModel`, `AddCostViewModel`, `ShowCostViewModel`, `ShowBUnitViewModel`, `NoteViewModel`), `intro/` (`IntroViewModel`).
- **`utils/`**
  - `ThousandSeparatorTransformation.kt`
  - `date/`: `CheckDate.kt`, `Conststanse.kt`, `Date.kt`, `PersianDate.kt`

## Strict Rules & Boundaries
1. **DO NOT MODIFY `utils/`**: Everything inside `utils/` (including `date/` and `ThousandSeparatorTransformation.kt`) is fixed and must remain untouched.
2. **DO NOT MODIFY `domain/useCase/` (and `domain/model/`)**: Use cases contain stable, finalized business logic and must not be altered.
3. **Scope of Redesign**: Focus changes on `presentation/` (UI, UX, Material 3 theming, typography/spacing, micro-interactions, clean animations & easings, navigation transitions, and custom UI components) while keeping existing ViewModel/UseCase contracts intact.
