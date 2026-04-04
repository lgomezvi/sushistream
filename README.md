# SushiStream

SushiStream is a sushi-themed typing game designed to make typing practice engaging and fun.

## 1. Project Summary

Type words correctly to eat sushi off of the conveyor belt. Missed words (words that are typed wrong or not typed in time) increase food waste, and the game ends when food waste reaches the limit. A level is completed after the user finishes typing all words. Players earn points and coins, unlock levels, track typing statistics, and compete on a global leaderboard.

### Core features

- Three difficulty levels (Easy, Medium, Hard)
- Real-time typing feedback
- Personal high score and global high score leaderboard (top 25)
- Persistent player accounts and progression
- Detailed typing statistics
- Admin controls for player management and score/stat resets
- Accessory shop and cosmetic customization

## 2. Requirements (Libraries and Tools)

The following are required to build and run SushiStream.

- Java Development Kit (JDK) 23 or newer
- Gson 2.10.1 (included in repository at lib/gson-2.10.1.jar)
- JUnit Jupiter 5.10.1 (declared in pom.xml)
- junit-platform-console-standalone 1.10.1 (included in repository at lib/junit-platform-console-standalone-1.10.1.jar)

## 3. Windows Setup Guide

### 3.1 Install JDK

1. Install JDK 23+.
2. Confirm installation:

```powershell
java -version
javac -version
```

## 4. Build From Source Code

```powershell
New-Item -ItemType Directory -Force -Path target/classes | Out-Null
$sources = Get-ChildItem -Path src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -cp "lib/gson-2.10.1.jar" -d target/classes $sources
```

## 5. Run the Software

### 5.1 Run compiled classes (already built executable form)

```powershell
java -cp "lib/gson-2.10.1.jar;target/classes;src/main/resources" com.sushistream.Main
```

## 6. Login Credentials and Access

### 6.1 Player login

Use Main Menu -> Login. 

Current player credentials:
- demo / demo123

### 9.2 Admin / parental controls access

Parental/admin controls are provided through the Admin Controls flow:

1. Main Menu -> Admin Controls
2. Log in with admin credentials
3. Use Admin features (player management, player stats view, player password reset, player typing-stat reset, reset overall high scores)

Current admin credential:
- admin / admin123

Parental controls are integrated into the main SushiStream app via Admin Controls (not a separate executable), so no extra install/build steps are required beyond the standard project build.

## 10. User Guide

### 10.1 Basic play

1. Launch the app.
2. Log in as a player.
3. Start New Game (runs Easy) or choose a level.
4. Each word not typed before the time runs out or typed incorrectly will lead to a food waste strike.
5a. The level ends unsuccessfully when the food waste strikes reaches its limit. 
5b. The level is completed when all words are completed, unlocking the next level.

### 10.2 Controls

- Keyboard letters: type words
- Enter: submit current word or click confirmation button
- Backspace: delete typed character
- Escape: return to previous screen
- Mouse: menu navigation and button selection

### 10.3 Player features

- View personal typing statistics
- View personal high score
- Spend coins in the item shop
- Equip cosmetic accessories

### 10.4 Global high scores

- Main Menu -> High Scores
- Displays sorted top 25 scores

### 10.5 Admin features

- Player Management
- View any player's typing statistics
- Reset a selected player's typing statistics
- Reset selected player's password
- Reset overall high score table

## 11. Additional Notes for TA/Marker

- This project uses Java Swing for GUI and Gson for JSON persistence.
- Source root: src/main/java
- Test root: src/test/java
- Main class: com.sushistream.Main

## 12. Architecture

- Java Swing: UI
- Gson: serialization/deserialization of account and leaderboard data
- JUnit 5: unit testing
