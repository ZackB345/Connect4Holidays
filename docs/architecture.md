# Planned architecture

## Responsibilities and dependencies

The application entry point (`app/Main`) creates the Swing UI on the Swing event-dispatch thread. UI classes display game state and forward player actions; they do not contain the game rules.

The `model` package owns the board, players, game state, and win/draw rules. `GameSession` is the abstraction used by `GameController`, with `Game` as its implementation. `Game` publishes immutable `GameSnapshot` updates through the `GameObserver` abstraction. UI components can observe those updates without the model importing Swing.

`GameController` coordinates user actions with a `GameSession`. The application startup code constructs the collaborators and passes them in, keeping dependency creation at the application boundary.

## Design patterns

### Strategy: holiday themes

- **Problem:** Theme-specific visuals vary, but the board and game rules should not.
- **Abstraction:** `ThemeStrategy`.
- **Implementations:** `ChristmasTheme` and `HanukkahTheme`.
- **Use:** UI components receive a `ThemeStrategy` and ask it to provide the appropriate presentation details. Adding or changing a theme should not require branching through game logic.

### Factory: theme creation

- **Problem:** UI code should not decide which concrete theme class to instantiate.
- **Factory:** `ThemeFactory` creates a `ThemeStrategy` from a `ThemeId`.
- **Use:** The menu passes its selected theme identifier to the factory; the rest of the application works with the strategy abstraction.

### Observer: model-to-view updates

- **Problem:** The UI needs to refresh when moves or game status change, while the model must remain independent of Swing.
- **Subject:** `Game` (through its `GameSession` API).
- **Observer:** `GameObserver`.
- **Update data:** `GameSnapshot`, an immutable description of the current board and status.
- **Use:** UI components subscribe to the game and receive updates after accepted moves or other state changes.

### Builder: game setup

- **Problem:** Creating a game setup from a growing collection of options can make constructors confusing.
- **Builder:** `GameSetup.Builder`.
- **Use:** The application configures the theme and player names, then builds a validated setup for a new game.

## Planned test cases

The model tests will cover at least these behaviors:

1. A piece dropped into an empty column occupies its bottom row.
2. A second piece in the same column occupies the next available row above it.
3. A move into a full column is rejected and does not advance the turn.
4. A horizontal run of four matching pieces wins the game.
5. A vertical run of four matching pieces wins the game.
6. Four matching pieces on a down-right diagonal win the game.
7. Four matching pieces on an up-right diagonal win the game.
8. A full board with no winning run is a draw.
9. A completed game rejects additional moves.

Theme tests will verify that the factory returns the appropriate strategy for each supported `ThemeId` and reports unsupported identifiers explicitly if the identifier set is extended.

## UML sketch

```text
Main --> MainMenuFrame
GameController --> GameSession <|.. Game
GameSession --> GameObserver
GameSession --> GameSnapshot
GameSetup *-- Builder
ThemeFactory --> ThemeStrategy <|.. ChristmasTheme
ThemeStrategy <|.. HanukkahTheme
GameFrame --> GameController
GameFrame --> ThemeStrategy
BoardPanel --> GameObserver
```

`<|..` denotes implementation of an interface; `*--` denotes composition.
