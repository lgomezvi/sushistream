# SushiStream

A sushi-themed typing game designed to make typing practice engaging and fun!

## Overview

SushiStream turns standard typing drills into an entertaining game experience. Type words before sushi plates reach the end of the conveyor belt. If you fail to finish in time and the plate falls, wasting food. Accumulate five wasted plates and it's game over. Progress through multiple difficulty levels as conveyor belt speed increases and word complexity ramps up.

### Core Features

- **Progressive Difficulty**: Three difficulty levels (Easy, Medium, Hard) with increasing word complexity and conveyor belt speed
- **Real-Time Feedback**: Immediate visual and audio feedback for correct/incorrect keystrokes
- **Scoring System**: Earn points for each correctly typed word; track personal high scores
- **Player Accounts**: Create and manage multiple player profiles with persistent progress tracking
- **Typing Statistics**: Monitor your improvement with detailed metrics:
  - Words typed
  - Average & peak WPM (words per minute)
  - Typing accuracy
  - Total playtime
  - Games played
- **Global Leaderboard**: Compete with other players and track top 25 session scores
- **Audio & Visual Settings**: Customize music and sound effects to your preference
- **Accessory Shop**: Equip cosmetic accessories to customize your in-game character

## How to Play

### Basic Mechanics

1. **Login or Create Account**: Start with a new player account or login to an existing one
2. **Select Level**: Choose a difficulty (Easy, Medium, or Hard)
3. **Type to Eat**: Each sushi plate displays a word, type it correctly before the plate reaches the end of the belt
4. **Track Resources**: Watch your "Food Waste" counter; five wasted plates ends the game
5. **Earn Points**: Successfully typed words add to your score

### Controls

- **Keyboard**: Type words exactly as displayed (case-insensitive)
- **Mouse**: Navigate menus, select levels, manage account

### Difficulty Levels

- **Easy**: Single-syllable words, slower conveyor belt, good for beginners
- **Medium**: Multi-syllable words, moderate speed, intermediate challenge
- **Hard**: Complex and longer words, fast conveyor belt, expert mode

## Installation & Setup

### Requirements

- Java 11 or higher
- ~50MB disk space for the application and data files

### Build Instructions

From the project root:

```bash
mkdir -p target/classes
javac -cp "lib/gson-2.10.1.jar" -d target/classes $(find src/main/java -name "*.java")
java -cp "lib/gson-2.10.1.jar:target/classes:src/main/resources" com.sushistream.Main
```

## Game Modes

### Player Mode
- Select a difficulty level and play sessions
- Watch your cumulative typing statistics improve over time
- Aim for the top spot on the global leaderboard

### Admin Mode
- Manage player accounts
- View detailed statistics for any player
- Reset the global high score table
- Monitor overall game usage

## Scoring & Statistics

Your account tracks comprehensive typing metrics:

- **High Score**: Your best single-session score
- **Total Words Typed**: Cumulative across all sessions
- **Average WPM**: Your typical typing speed
- **Peak WPM**: Your fastest typing speed achieved
- **Accuracy**: Percentage of correctly typed characters
- **Total Time Played**: Hours logged in the game
- **Games Played**: Total number of complete sessions

## Customization

- **Audio**: Toggle background music and sound effects
- **Accessories**: Unlock and equip cosmetic items to personalize your character
- **Difficulty Preference**: Play at your own pace and challenge level

## Architecture

SushiStream is built with:

- **Java Swing**: Cross-platform GUI framework
- **GSON**: JSON serialization for persistent data storage
