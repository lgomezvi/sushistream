# SushiStream

SushiStream is a sushi-themed typing game designed to make typing practice engaging and fun.

## 1. What The Software Does

Gameplay summary:
- Type displayed words correctly before the timer runs out.
- Incorrect or missed words increase food waste.
- The run ends when food waste reaches its limit, or when all words are completed.
- Players earn score and coins, and progression is saved to disk.

Core features:
- Three difficulty levels: Easy, Medium, Hard
- Real-time typing feedback in a desktop GUI
- Persistent player accounts and progression
- Personal stats and high score tracking
- Global leaderboard (top 25)
- Item shop and cosmetic accessories
- Admin/parental controls for account and data management

## 2. Tech Stack And Requirements

This project is a Java Desktop Application built with Java Swing.

Required tools/libraries:
- Java Development Kit (JDK) 23 or newer
- Apache Maven 3.9+ (build tool)
- Gson 2.10.1 (runtime dependency, declared in pom.xml)
- JUnit Jupiter 5.10.1 (test dependency, declared in pom.xml)

Repository files relevant to build:
- pom.xml (Maven project file)
- src/main/java (application source)
- src/main/resources (assets/resources)
- src/test/java (unit tests)

## 3. Windows 11 Setup (Step-by-Step)

### 3.1 Install Java 23+

1. Install JDK 23+ from your preferred distribution (Oracle, Temurin, etc.).
2. Verify installation in PowerShell:

```powershell
java -version
javac -version
```

Expected: version output should be 23 or newer.

### 3.2 Install Maven

Option A (recommended): install via winget

```powershell
winget install Apache.Maven
```

Option B: manual install

1. Download Maven binary zip from https://maven.apache.org/download.cgi
2. Extract to a folder such as C:\tools\apache-maven-3.9.x
3. Add Maven bin folder to PATH (System Environment Variables)
4. Open a new PowerShell and verify:

```powershell
mvn -version
```

Option C: choco

1. Open PowerShell as Administrator.
2. Allow script execution for the current process:

```powershell
Set-ExecutionPolicy Bypass -Scope Process -Force
```

3. Install Chocolatey:

```powershell
[System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
Invoke-Expression ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
```

4. Close and reopen PowerShell, then verify Chocolatey:

```powershell
choco -v
```

5. Install Maven with Chocolatey:

```powershell
choco install maven -y
```

6. Verify Maven installation:

```powershell
mvn -version
```

Expected: Maven 3.9+ and Java 23+ should be shown.

## 4. Build From Source (Maven)

From project root, run:

```powershell
mvn clean package
```

What this does:
- Compiles main source code
- Compiles and runs unit tests
- Produces build artifacts in target/

If you want to build without running tests:

```powershell
mvn clean package -DskipTests
```

## 5. Run The Already Built Software

After building, run from project root:

```powershell
java -cp "target/classes;src/main/resources;lib/gson-2.10.1.jar" com.sushistream.Main
```

Notes:
- This launches the compiled desktop app from target/classes.
- src/main/resources is included so game assets are available at runtime.
- Gson jar is included on classpath for persistence features.

Optional: run via Maven (build + run workflow)

```powershell
mvn -DskipTests compile
java -cp "target/classes;src/main/resources;lib/gson-2.10.1.jar" com.sushistream.Main
```

## 6. Unit Tests

Run all JUnit tests:

```powershell
mvn test
```

## 7. Accounts, Credentials, And Access

### 7.1 Player Login

Path in app:
1. Main Menu -> Login

Default player credentials:
- demo / demo123

### 7.2 Admin And Parental Controls

Path in app:
1. Main Menu -> Admin Controls
2. Log in as admin
3. Use admin features

Default admin credentials:
- admin / admin123

Parental controls status:
- Integrated into the main SushiStream application.
- Not a separate executable or separate install.

Admin/parental features include:
- Player management
- View player typing statistics
- Reset selected player password
- Reset selected player statistics
- Reset overall high scores

## 8. User Guide

### 8.1 Basic Gameplay

1. Launch the application.
2. Log in as a player.
3. Start New Game (Easy) or choose level manually.
4. Type each word before time expires.
5. Incorrect or missed words add food-waste strikes.
6. Game ends when food waste reaches limit, or level completes when all words are finished.

### 8.2 Controls

- Keyboard letters: type the word
- Enter: submit current word
- Backspace: delete typed character
- Escape: return/back in menus or exit gameplay flow
- Mouse: click UI buttons and menus

### 8.3 Player Features

- View typing statistics
- Track personal high score
- Earn and spend coins in item shop
- Equip cosmetic accessories

### 8.4 Global Leaderboard

Path in app:
1. Main Menu -> High Scores

Behavior:
- Displays top 25 global high scores sorted descending.



## to run on mac:

mkdir -p target/classes
javac -cp "lib/gson-2.10.1.jar" -d target/classes $(find src/main/java -name "*.java")
java -cp "lib/gson-2.10.1.jar:target/classes:src/main/resources" com.sushistream.Main
