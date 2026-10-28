# Connect Four: Holiday Edition

**Author:** Zack Biehl  
**Language/UI:** Java 17+ and Swing  
**Game:** Two players take turns dropping pieces into a seven-column Connect Four board. The first player to connect four horizontally, vertically, or diagonally wins. Players will be able to choose a Christmas or Hanukkah theme.

## Project status

This repository currently contains the project skeleton, a minimal Swing window to verify the launch path, and an architecture/test plan. Game rules, theme selection, and the playable interface have not been implemented yet.

## Requirements

- Java Development Kit (JDK) 17 or newer
- Apache Maven

## Build, test, and launch

```text
mvn test
mvn exec:java
```

## Planned source layout

```text
src/
  main/java/com/zackbiehl/connectfour/
    app/
      Main.java
    controller/
      GameController.java
    model/
      Board.java
      Game.java
      GameSetup.java
      GameStatus.java
      GameObserver.java
      GameSnapshot.java
      GameSession.java
      Player.java
    theme/
      ThemeFactory.java
      ThemeId.java
      ThemeStrategy.java
      ChristmasTheme.java
      HanukkahTheme.java
    ui/
      MainMenuFrame.java
      GameFrame.java
      BoardPanel.java
src/test/java/com/zackbiehl/connectfour/
  model/
  theme/
docs/
  architecture.md
```

## Design patterns

The four patterns below are planned as real architectural elements:

1. **Strategy:** `ThemeStrategy` defines the theme-specific presentation behavior; `ChristmasTheme` and `HanukkahTheme` provide interchangeable implementations.
2. **Factory:** `ThemeFactory` creates the selected `ThemeStrategy`, keeping concrete theme construction out of the UI and game rules.
3. **Observer:** `GameObserver` lets the game notify UI components when state changes, without coupling the model to Swing.
4. **Builder:** `GameSetup.Builder` provides a clear way to configure a new game, including its theme and player names.

See [docs/architecture.md](docs/architecture.md) for the planned responsibilities, dependency wiring, and test cases.

## Submission

Push this project to a GitHub repository and submit that repository's URL with the assignment.
