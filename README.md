# ASCIIify Android App

ASCIIify is an Android application that provides utilities for converting text to ASCII, ASCII to text, text to Unicode, and Unicode to text.

## Features

*   **Text to ASCII Conversion:** Convert regular text into its ASCII representation.
*   **ASCII to Text Conversion:** Convert ASCII codes back into readable text.
*   **Text to Unicode Conversion:** Convert text into its Unicode code points.
*   **Unicode to Text Conversion:** Convert Unicode code points back into text.
*   **User-Friendly Interface:** Simple and intuitive design using Material Components.
*   **Bottom Navigation:** Easy navigation between different conversion tools.
*   **Edge-to-Edge Display:** Modern UI that utilizes the full screen space.

## Architecture

The application follows a single-activity architecture with multiple Fragments.

*   `MainActivity`: The main entry point of the application, responsible for setting up the UI, handling edge-to-edge display, and managing the `BottomNavigationView`.
*   Fragments:
    *   `TextToAsciiFragment`: Handles the UI and logic for converting text to ASCII.
    *   `AsciiToTextFragment`: Handles the UI and logic for converting ASCII to text.
    *   `TextToUnicodeFragment`: Handles the UI and logic for converting text to Unicode.
    *   `UnicodeToTextFragment`: Handles the UI and logic for converting Unicode to text.

## Key Components Used

*   **AndroidX Libraries:**
    *   `AppCompatActivity`: Base class for activities that use the support library action bar features.
    *   `Fragment`: For creating modular UI components.
    *   `ContextCompat`: For accessing features in `Context` compatibly.
    *   `ViewCompat`, `WindowInsetsCompat`, `WindowInsetsControllerCompat`: For handling window insets and creating an edge-to-edge experience.
*   **Material Components for Android:**
    *   `BottomNavigationView`: For implementing the bottom navigation bar.
*   **ConstraintLayout:** For creating flexible and efficient layouts.

## Setup and Build

1.  **Clone the repository:**
    
