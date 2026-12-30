# Snake Game

This Java desktop application recreates the famous Snake Game to allow players steer a snake across a grid to eat food and gain points.

## Features

- Title screen with the game's name, the instructions and a Start button to play.
- Arrow keys for turning the snake at any direction.
- Food that appears on a random free cell (never on the snake's body) and moves to another one after each meal.
- One extra segment and one point for every meal.
- Game over message when the snake hits its own body or leaves the field.
- Win message when the snake fills the whole field.
- New game dialogue for trying again or going back to the title screen when the player crashes or wins.
- Dark 30×20 checkerboard field with rounded segments, glowing food and smooth edges.

## Dependencies

- Java Development Kit (JDK) 21 or later
- Swing and AWT (bundled with the JDK)

The application has no external dependencies beyond the JDK.

## Setting up on Windows

### Prerequisites

1. **JDK 21 or later**:
   - Download an installer from [Adoptium (Eclipse Temurin)](https://adoptium.net/) or [oracle.com/java](https://www.oracle.com/java/technologies/downloads/).
   - Meanwhile, allow the installer to add Java to your PATH so `java` and `javac` are available from any terminal.
   - Open **Command Prompt** or **PowerShell** and verify with:
   ```cmd
   java --version
   ```

### Steps

1. Clone the repository and create a new branch to work on (the **main** branch is only for production code):
   ```cmd
   git clone <repository-url>
   cd SnakeGame
   git checkout -b <branch-name>
   ```
2. Compile the sources into an output directory:
   ```cmd
   dir /s /b src\*.java > sources.txt
   javac -d out @sources.txt
   ```
3. Run the application:
   ```cmd
   java -cp out core.App
   ```

## Setting up on Mac

### Prerequisites

1. **JDK 21 or later**:
   - Install with [Homebrew](https://brew.sh/) (`brew install openjdk`) or download it from [Adoptium (Eclipse Temurin)](https://adoptium.net/).
   - Then, verify with:
   ```bash
   java --version
   ```

### Steps

1. Clone the repository and create a new branch to work on (the **main** branch is only for production code):
   ```bash
   git clone <repository-url>
   cd SnakeGame
   git checkout -b <branch-name>
   ```
2. Compile the sources into an output directory:
   ```bash
   javac -d out $(find src -name "*.java")
   ```
3. Run the application:
   ```bash
   java -cp out core.App
   ```

## Layer Responsibilities

- **Domain**: Holds the business rules of the game. The snake moves, turns, grows and crashes, the food lies on a free cell of the field and feeds the snake that reaches it, the field tells which cells the snake leaves free and whether the snake fills it, and the score counts the meals every time the snake eats food.
- **Application**: Runs one use case per operation a player can trigger: start a new game, pause it, resume it, turn in each direction, show the game, and advance it on each tick. It also defines the clock it needs as a contract.
- **Infrastructure**: Ticks the game with a Swing timer behind the application's clock contract.
- **Presentation**: Draws the title screen, the board and the new game and pause dialogues, stacks the board over the title screen, and turns the player's clicks, arrow keys and Enter key into use case calls.
- **Core**: Creates every layer instance and wires them together when the application starts.

## Clean Architecture Structure

```
SnakeGame/
├── src/
│   ├── application/
│   │   ├── AdvanceGameUseCase.java                    # Moves the snake one cell on each tick and stops the clock when the game ends or the snake fills the field
│   │   ├── ClockListener.java                         # Listener the clock tells on each tick
│   │   ├── GameClock.java                             # Contract for the clock that starts and stops the ticks
│   │   ├── PauseGameUseCase.java                      # Stops the clock so the game waits where it is
│   │   ├── ResumeGameUseCase.java                     # Starts the clock again to keep playing
│   │   ├── ShowGameUseCase.java                       # Exports the snake, the food and the score to their builders
│   │   ├── StartGameUseCase.java                      # Respawns the snake with the food off its body, clears the score and starts the clock
│   │   ├── TurnDownUseCase.java                       # Turns the snake down
│   │   ├── TurnLeftUseCase.java                       # Turns the snake left
│   │   ├── TurnRightUseCase.java                      # Turns the snake right
│   │   └── TurnUpUseCase.java                         # Turns the snake up
│   ├── core/
│   │   ├── App.java                                   # Holds the game's settings and assembles every layer on the event dispatch thread
│   │   ├── ArrowKey.java                              # Creates the four arrow keys, each with its turn use case
│   │   ├── GameScreen.java                            # Creates the window, the board with its new game dialogue, the Enter key with its pause dialogue, and the title screen
│   │   └── Gameplay.java                              # Builds the field, the food, the snake and the clock, and creates the game use cases
│   ├── domain/
│   │   ├── Direction.java                             # Moves a cell one step
│   │   ├── Food.java                                  # Lies on a free cell of the field, feeds the snake when the head reaches it and picks a new free cell randomly, or leaves the field when none is left
│   │   ├── FoodListener.java                          # Hears each meal
│   │   ├── GameListener.java                          # Hears whether a step has advanced, ended or won the game
│   │   ├── PlayArea.java                              # Tells which cells are free and when the snake leaves or fills the field
│   │   ├── PlayAreaListener.java                      # Hears the free cells
│   │   ├── Position.java                              # Moves by an offset in the field and compares itself with another
│   │   ├── PositionBuilder.java                       # Receives a cell's column and row
│   │   ├── Score.java                                 # Counts the meals the snake eats
│   │   ├── ScoreBuilder.java                          # Receives the player's points
│   │   └── Snake.java                                 # Moves, turns, grows when it eats, keeps the food off its body and reports whether it hit itself
│   ├── infrastructure/
│   │   └── SwingClock.java                            # Ticks the game with a Swing timer
│   └── presentation/
│       ├── arrowkey/
│       │   ├── SwingDownArrowKey.java                 # Turns the snake down when the player presses the down arrow
│       │   ├── SwingLeftArrowKey.java                 # Turns the snake left when the player presses the left arrow
│       │   ├── SwingRightArrowKey.java                # Turns the snake right when the player presses the right arrow
│       │   └── SwingUpArrowKey.java                   # Turns the snake up when the player presses the up arrow
│       ├── board/
│       │   ├── FoodView.java                          # Draws the food with its glow and shine
│       │   ├── ScoreView.java                         # Writes the score in the top-left corner
│       │   ├── SnakeView.java                         # Draws each segment of the snake as a rounded cell
│       │   ├── SwingBoard.java                        # Draws the field and the game, repaints after each step and opens the new game dialogue when the snake crashes or wins
│       │   └── SwingGrid.java                         # Converts cells to pixels
│       ├── design/
│       │   ├── Ink.java                               # Tints shapes and text in the two shared colours
│       │   └── Typeface.java                          # Sets the font family based on a weight and size
│       ├── dialog/
│       │   ├── Headline.java                          # Writes a dialogue's message on its card
│       │   ├── SwingDialog.java                       # Dialogue that blocks the game, closes only through one of its options and answers only to the mouse
│       │   ├── SwingMessage.java                      # Paints a dialogue's message above its row of option buttons
│       │   └── SwingStillHeadline.java                # Writes a dialogue's message and centers it above its options
│       ├── newgame/
│       │   ├── SwingNewGameDialog.java                # Offers to try again or go back to the title screen after crashing, or celebrates with confetti when players win
│       │   └── SwingTryAgainOption.java               # Starts a new game
│       ├── pause/
│       │   ├── SwingEnterKey.java                     # Pauses the game and opens the pause dialogue when the player presses Enter
│       │   ├── SwingPauseDialog.java                  # Offers to resume the game or go back to the title screen while it's paused
│       │   └── SwingResumeOption.java                 # Resumes the game when it's paused
│       ├── title/
│       │   ├── SwingStartButton.java                  # Draws the Start button, shows the board on a click  and starts the game
│       │   ├── SwingTitleScreen.java                  # Draws the title, the instructions and the Start button
│       │   └── SwingTitleScreenOption.java            # Takes the player from the board back to the title screen
│       ├── victory/
│       │   ├── ConfettiColor.java                     # Tints each square of confetti
│       │   ├── ConfettiRange.java                     # Picks where a square of confetti starts, how far it falls and how much it turns
│       │   ├── SwingCheeringHeadline.java             # Bounces the win message for a few seconds until it rests
│       │   ├── SwingConfetti.java                     # Lets confetti fall over the win dialogue for a few seconds
│       │   ├── SwingConfettiParticle.java             # Falls and turns as one small square of confetti
│       │   └── SwingTimeline.java                     # Measures how long an animation has run and asks for its next frame
│       └── window/
│           ├── SwingOverlay.java                      # Fades a dark layer away over the window so each new screen appears gradually
│           └── SwingWindow.java                       # Application window that opens on the title screen, shows the board on top of it and goes back
└── test/
    ├── application/
    │   ├── integration/
    │   │   ├── AdvanceGameUseCaseTest.java            # Checks how each tick advances, ends or wins the game
    │   │   ├── PauseGameUseCaseTest.java              # Checks that pausing the game stops the clock
    │   │   ├── ResumeGameUseCaseTest.java             # Checks that resuming the game starts the clock
    │   │   ├── ShowGameUseCaseTest.java               # Checks that each builder receives its part of the game
    │   │   ├── StartGameUseCaseTest.java              # Checks that starting the game begins a new one and starts the clock
    │   │   ├── TurnDownUseCaseTest.java               # Checks that the snake turns down
    │   │   ├── TurnLeftUseCaseTest.java               # Checks that the snake turns left
    │   │   ├── TurnRightUseCaseTest.java              # Checks that the snake turns right
    │   │   └── TurnUpUseCaseTest.java                 # Checks that the snake turns up
    │   ├── ClockEvent.java                            # Clock events the mock clock waits for
    │   ├── DummyGameClock.java                        # Double for tests that don't check the clock
    │   └── MockGameClock.java                         # Checks that a use case starts or stops the clock, in order
    └── domain/
        ├── integration/
        │   ├── FoodTest.java                          # Checks that the food feeds only a snake whose head reaches it and lies only on a free cell
        │   └── SnakeTest.java                         # Checks every rule the snake follows on the field
        ├── unit/
        │   ├── DirectionTest.java                     # Checks that a heading moves a cell one step
        │   ├── PlayAreaTest.java                      # Checks which cells are free and when the snake leaves or fills the field
        │   ├── PositionTest.java                      # Checks how a cell moves and compares itself with others
        │   └── ScoreTest.java                         # Checks that the score counts meals and starts over
        ├── DummyGameListener.java                     # Double for tests that don't check game events
        ├── GameEvent.java                             # Game events the mock listener waits for
        ├── MockFoodListener.java                      # Fails if the food feeds anyone
        ├── MockGameListener.java                      # Checks the game events a step reports, in order
        ├── MockPlayAreaListener.java                  # Checks the free cells the field tells, in order
        ├── MockPositionBuilder.java                   # Checks the cells are added, in order
        └── MockScoreBuilder.java                      # Checks the points the score reports
```

## Design Patterns

| Pattern     | Usage                                                                                                                                                                                                         |
|-------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Builder** | `ShowGameUseCase` directs the snake, the food and the score to pass their cells and points to `PositionBuilder` and `ScoreBuilder`, which the views implement to render the game without accessors (getters). |
| **Adapter** | `SwingClock` adapts Swing's `Timer` to the application's `GameClock` contract, so the use cases start and stop the game without importing Swing.                                                               |

## Program Flow

1. When the application starts, `App` assembles every layer on the event dispatch thread and opens the window on the title screen once `Gameplay` creates a 30×20 field, the food on a random cell, the snake and the clock (it binds every tick to the advance use case).

2. Players can click on **Start** button to show the board on top of the title screen and start a new game, which respawns a snake, places the food on a free cell, clears the score and starts the clock every 100 milliseconds.

3. The snake moves one cell and bites on each tick, and players can turn the snake in any direction. If its head reaches the food, the food leaves the field and tells the snake to grow by one segment and score a point, and the snake hands its body to the food, which appears on a random cell the body leaves free.

4. After each tick, the snake reports whether the game goes on. If its head hits its own body or leaves the field, the advance use case stops the clock and the board opens the new game dialogue with a game over message. If the snake fills the field, no food appears, the clock stops and the same dialogue opens with a win message. Otherwise, the board repaints the checkerboard and draws the snake, the food and the score through their builders. 

5. Players can press **Enter** to pause the game and choose to go back to the **Title screen** or **Resume** the game (the resume use case starts the clock again and the snake goes on from where it stopped).

6. In the new game dialogue, players can choose to **Try again** (the start use case begins a new game on the same board) or go back to the **Title screen** (the board leaves the window and shows the title screen again).

## Libraries Used

### Java Standard Libraries

- **java.util.LinkedList**: Keeps the snake's segments in order from head to tail.
- **java.util.List**: Holds the segments behind the head, which the snake checks for a collision.
- **java.util.Random**: Picks the cell where the food appears.

### Swing and AWT

- **javax.swing.SwingUtilities**: Schedules the interface construction on the event dispatch thread.
- **javax.swing.JFrame**: Shows the application window.
- **javax.swing.JPanel**: Draws the title screen, the board and each dialogue's message.
- **java.awt.CardLayout**: Stacks the board on top of the title screen and takes it away to go back.
- **javax.swing.JDialog**: Shows the new game and pause dialogues as undecorated, modal windows.
- **javax.swing.JButton and AbstractAction**: Show each dialogue option with its label and run it on a click.
- **javax.swing.BorderFactory and java.awt.FlowLayout**: Place a dialogue's option buttons below its message.
- **javax.swing.Timer**: Ticks the game and the fade between screens at a fixed interval.
- **java.awt.Graphics and Graphics2D**: Draw the shapes and text of each screen.
- **java.awt.RenderingHints**: Smooths the edges of shapes and text.
- **java.awt.AlphaComposite**: Lets the dark layer over a new screen fade away.
- **java.awt.geom.AffineTransform**: Bounces and scales the win message and turns each square of confetti.
- **java.awt.Color**: Defines every colour in the game.
- **java.awt.Font**: Sets the typeface of every text in the game.
- **java.awt.FontMetrics**: Measures text so the title screen, the Start button and the dialogues can centre it.
- **java.awt.Dimension**: Sizes the window from the field's cells.
- **java.awt.Point**: Marks where the Start button sits.
- **java.awt.Component**: Reports the size of the screen the player clicked.
- **java.awt.event.KeyAdapter and KeyEvent**: Receive the arrow keys and the Enter key.
- **java.awt.event.ActionListener and ActionEvent**: Close a dialogue once one of its options is picked.
- **java.awt.event.MouseAdapter and MouseEvent**: Receive the click on the Start button.

## Quality Assurance

- The unit and integration tests check the domain and the use cases without the user interface. 
- The test doubles keep their expected calls in order, check each call as it arrives, and fail if one is missing at the end. 
- The snake tests always use a one-cell field to place food on a cell (0, 0) instead of a random one.

### Acceptance scenarios

The acceptance scenarios drive the user interface the way a player does and ensure everything works correctly:

1. **Starting a game:** the application opens on the title screen, and clicking on the `Start` button shows the board with the snake, the food and a score of zero.
2. **Turning:** each arrow key turns the snake, and the opposite arrow does nothing.
3. **Quick turns:** pressing two arrows between steps never makes the snake crash into its neck.
4. **Eating:** reaching the food adds one segment and one point, and the food appears on a new random cell, never on the snake's body.
5. **Crashing:** hitting the snake's own body or leaving the field opens the new game dialogue and shows "Game over!".
6. **Winning:** filling the whole field leaves no food on it, opens the new game dialogue and shows a bouncing "You win!" message while confetti falls around it.
7. **Trying again:** clicking on **Try again** starts a new game, respawns the snake, places the food and resets the score to zero.
8. **Leaving after a game over:** clicking on **Title screen** shows the title screen, and clicking on **Start** from there begins a new game, not the crashed one.
9. **Pausing:** pressing **Enter** stops the snake and opens the pause dialogue. Holding Enter or pressing it again doesn't pick an option.
10. **Resuming:** clicking on **Resume** makes the snake go on from where it stopped, with the same length and score.
11. **Leaving a paused game:** clicking on **Title screen** shows the title screen, and clicking on **Start** from there begins a new game, not the paused one.
12. **Unclosable dialogues:** neither dialogue has a close button, and Escape, Alt+F4, Space and Enter don't close it or pick an option.
13. **Keys on the title screen:** pressing Enter or an arrow key on the title screen does nothing.

## License

Creative Commons Attribution 4.0 International Licence (CC BY 4.0).

## Acknowledgements

This project takes design advice from *Clean Architecture* by Robert C. Martin, from Codigus and tech companies' official documentation.