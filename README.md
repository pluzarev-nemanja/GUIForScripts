# GUIForScripts

A cross-platform desktop tool designed for **writing and executing Kotlin (`.kts`) scripts** with a built-in code editor and real-time output console. Develop, test, and run your Kotlin scripts efficiently without leaving the application.

---

## ✨ Features

**GUIForScripts** offers a streamlined environment for script development:

* **Side-by-Side Interface:** A clear layout with the **editor pane** and **output pane** shown side-by-side for maximum productivity.
* **Live Output Streaming:** View script output in **real-time** as the script is running, ensuring you don't miss any intermediate results.
* **Error Reporting:** Clear display of script errors and the final **exit code**.
* **Status Indicators:**
  * **Running Status Indicator** to show when a script is actively executing.
  * **Non-Zero Exit Code Indicator** to quickly flag scripts that finished with an error.
* **Non-Blocking UI:** Supports **long-running scripts** without freezing or blocking the user interface.
* **Syntax Highlighting:** Enhanced code readability with **syntax highlighting** for Kotlin keywords.
* **Execution Controls:** A **Run** button that conveniently becomes **Re-Run** after the initial execution, and a dedicated **Clear Console** button.

---

## 🛠 Tech Stack

This project leverages modern, Kotlin-centric technologies for a robust, cross-platform application:

* **Kotlin:** The primary development language.
* **Jetpack Compose Multiplatform for Desktop:** Used for building the native, high-quality user interface across different operating systems.
* **Kotlin Coroutines and Flows:** Essential for managing asynchronous operations, especially the **live output streaming** without blocking the UI.
* **`kotlinc`:** The official Kotlin compiler used under the hood for executing the `.kts` script files.

---

## 💻 Requirements

To build and run **GUIForScripts**, you need the following installed on your system:

* **JDK 17 or higher**
* **Git**

The application is designed to run on:

* **macOS**
* **Windows**
* **Linux**

---

## 🚀 Build and Run

Follow these simple steps to get the application running on your desktop.

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/pluzarev-nemanja/GUIForScripts.git](https://github.com/pluzarev-nemanja/GUIForScripts.git)
    cd GUIForScripts
    ```

2.  **Run the application:**

    | Operating System | Command                       |
        |:-----------------|:------------------------------|
    | **macOS/Linux**  | `./gradlew :composeApp:run`   |
    | **Windows**      | `gradlew.bat :composeApp:run` |

---

## 📂 Project Structure

The project is logically divided into two main modules:
GUIForScripts/ ├── composeApp/ # UI, screens, theming, and components └── domain/ # Models, business logic, and the script execution core
The `domain/` module contains the **Script Executor** which is responsible for running `.kts` files and managing the live output streams.

---

## 💡 How It Works

The execution flow is simple, fast, and non-intrusive:

1.  The user writes a Kotlin script in the **editor pane**.
2.  The script's content is **saved to a temporary `.kts` file**.
3.  The temporary file is **executed** via the command `kotlinc -script <temp_file_path>`.
4.  The script's **standard output and error streams are captured** and **streamed live** to the output panel using Kotlin Flows and Coroutines.
5.  Upon script completion, the final **errors and exit codes** are prominently displayed in the output panel.