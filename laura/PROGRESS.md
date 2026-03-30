# SushiStream — progress log (this session)

This document records what was implemented in this working session and what each relevant file is responsible for.

---

## Session summary

1. **Domain model (UML-aligned)**  
   Implemented `Account` as a base class with username/password and authentication. `Player` and `Admin` extend `Account` with the fields and methods agreed for this milestone (player stats/progress/inventory placeholders as `Object` until those types exist; admin actions that touch other systems use placeholders where needed).

2. **Authentication helper**  
   Added `Login` to check a username/password against a `Map` of `Account` instances (players or admins separately).

3. **Persistence with Gson**  
   Added `AccountData` (in-memory maps) and `AccountStore` to read/write `data/accounts.json` as **plain-text passwords** (no hashing), using Gson with pretty-printed JSON.

4. **Application wiring**  
   `AppFrame` loads accounts at startup, saves on window close, and exposes `AccountData` / `AccountStore` to the UI.

5. **Login UI**  
   `LoginPanel` and `AdminLoginPanel` use `Login` with the **players** map and **admins** map respectively; success navigates to `playerScreen` or `adminControls`, failure shows a warning dialog.

6. **Main menu**  
   `MainMenuPanel` provides buttons to open the player and admin login screens (minimal navigation so the flow is testable).

7. **Build / run**  
   Added `pom.xml` (Gson dependency), updated root `README.md` with Maven and manual `javac` instructions, downloaded Gson into `lib/gson-2.10.1.jar` for classpath builds, and added `data/accounts.json.example` plus `.gitignore` entries for `data/accounts.json` and `target/`.

---

## Files implemented or meaningfully changed (this session)

Paths are relative to the `group63` project root.

### `pom.xml`

Maven project descriptor: Java 11+ (`release` 11), UTF-8 encoding, dependency on **Gson 2.10.1**, compiler plugin. Use with `mvn compile` and copy dependencies per `README.md` if you run with `java -cp`.

### `README.md` (updated)

- How to compile/run with Maven + Gson on the classpath.  
- Alternate `javac`/`java` one-liners with `lib/gson-2.10.1.jar`.  
- Description of `data/accounts.json` format and pointer to `AccountStore` / `AccountData`.  
- Note to copy `data/accounts.json.example` to `data/accounts.json`.

### `.gitignore` (updated)

Ignores `out/`, `target/`, and `data/accounts.json` so local credentials are not committed by default.

### `data/accounts.json.example`

Sample JSON for one demo player and one admin. Copy to `data/accounts.json` for local testing.

### `lib/gson-2.10.1.jar` (binary dependency)

Gson library used at compile and runtime when not using Maven’s dependency copy. Not source code; required for `AccountStore`.

---

## Source files — package `com.sushistream.accounts`

### `src/main/java/com/sushistream/accounts/Account.java`

- **Type:** class (base type for all accounts).  
- **Role:** Holds `username` and `password`; `getUsername()`, `getPassword()`, `authenticate(String password)`, and `protected setPassword(String)` for subclasses / persistence.  
- **Note:** Passwords are stored in memory and in JSON as plain strings in this milestone.

### `src/main/java/com/sushistream/accounts/Player.java`

- **Type:** class, extends `Account`.  
- **Role:** UML-oriented fields: `stats`, `progress`, `inventory` as `Object` placeholders; `musicEnabled` / `sfxEnabled`; getters; `toggleAudio()`; `applyAudioSettings(boolean, boolean)` for loading from JSON; `updatePassword(String)`; `resetStats()` stub until real stats exist.

### `src/main/java/com/sushistream/accounts/Admin.java`

- **Type:** class, extends `Account`.  
- **Role:** `resetPlayerPassword`, `resetPlayerStats`, `resetLeaderboard(Object)` (leaderboard parameter is a placeholder until that type exists); `updatePassword` for the admin’s own password.

---

## Source files — package `com.sushistream.auth`

### `src/main/java/com/sushistream/auth/Login.java`

- **Type:** class.  
- **Role:** Constructor takes `Map<String, ? extends Account>` (typically players or admins). `attemptLogin(username, password)` returns `true` if the user exists and `authenticate` succeeds, else `false`. No UI; panels call this and handle navigation/messages.

---

## Source files — package `com.sushistream.persistence`

### `src/main/java/com/sushistream/persistence/AccountData.java`

- **Type:** class.  
- **Role:** Holds two `ConcurrentHashMap`s: `players` (username → `Player`) and `admins` (username → `Admin`). Shared application state for login and future features.

### `src/main/java/com/sushistream/persistence/AccountStore.java`

- **Type:** class (uses Gson; nested private DTO types for JSON rows).  
- **Role:** Default path `data/accounts.json`. `load()` reads JSON and fills `AccountData`; missing/empty file yields empty maps. `save(AccountData)` writes pretty-printed JSON (plain passwords). Creates parent directories as needed.

---

## Source files — package `com.sushistream` (app shell)

### `src/main/java/com/sushistream/AppFrame.java`

- **Type:** class, extends `JFrame`.  
- **Role:** Card layout host for all screens. Loads `AccountData` via `AccountStore` on construction; shows error dialog if load fails (falls back to empty data). Registers window close to `save` accounts. Exposes `getAccountData()`, `getAccountStore()`, `showScreen(String)`.

---

## Source files — package `com.sushistream.screens` (touched this session)

### `src/main/java/com/sushistream/screens/MainMenuPanel.java`

- **Type:** class, extends `JPanel`.  
- **Role:** Title plus **Player login** and **Admin login** buttons navigating to card names `login` and `adminLogin`.

### `src/main/java/com/sushistream/screens/LoginPanel.java`

- **Type:** class, extends `JPanel`.  
- **Role:** Username/password fields; builds `Login` from `frame.getAccountData().getPlayers()`. Success → `playerScreen`; failure → warning; **Back** → `mainMenu`.

### `src/main/java/com/sushistream/screens/AdminLoginPanel.java`

- **Type:** class, extends `JPanel`.  
- **Role:** Same pattern as `LoginPanel` but uses `getAdmins()` and navigates to `adminControls` on success.

---

## Files not authored in this session (listed for clarity)

These existed as project scaffolding before this work; they were **not** filled in during this session unless noted above:

- `Main.java`, `UIStyle.java`, and all other panels under `screens/` not listed in the previous section (e.g. `GameplayPanel`, `PlayerScreenPanel`, etc.) remain stubs or prior team work.

---

## How to run (short)

From `group63`, with JDK and Gson on the classpath (see `README.md`). Ensure `data/accounts.json` exists (e.g. copy from `data/accounts.json.example`). Run `com.sushistream.Main`.

---

## Security note (intentional for this milestone)

Passwords are **not** hashed; they are stored and compared as plain text in JSON and in memory, per project requirements for now. Do not use this for real production authentication.
