# Snake Game

This Java desktop application recreates the famous Snake Game to allow players steer a snake across a grid to eat food and gain points.

## Features

- Title screen with the game's name, the instructions and a Start button to play.
- Arrow keys for turning the snake at any direction.
- Food that appears on a random cell and moves to another one after each meal.
- One extra segment and one point for every meal.
- Game over message when the snake hits its own body or leaves the field.
- Game-over dialogue for starting again or closing the program.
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

- **Domain**: Holds the business rules of the game. The snake moves, turns, grows and crashes, the food lies on a cell of the field and feeds the snake that reaches it, and the score counts the meals every time the snake eats food.
- **Application**: Runs one use case per operation a player can trigger: start, restart, turn in each direction, show the game, and advance it on each tick. It also defines the clock it needs as a contract.
- **Infrastructure**: Ticks the game with a Swing timer behind the application's clock contract.
- **Presentation**: Draws the title screen, the board and the game-over dialog, and turns the player's clicks and arrow keys into use case calls.
- **Core**: Creates every layer instance and wires them together when the application starts.

## Clean Architecture Structure

```
SnakeGame/
├── src/
│   ├── application/
│   │   ├── AdvanceGameUseCase.java                    # Moves the snake one cell on each tick and stops the clock when the game ends
│   │   ├── ClockListener.java                         # Listener the clock tells on each tick
│   │   ├── GameClock.java                             # Contract for the clock that starts and stops the ticks
│   │   ├── RestartGameUseCase.java                    # Respawns the snake, relocates the food and starts the clock again
│   │   ├── ShowGameUseCase.java                       # Hands the snake, the food and the score to their visitors
│   │   ├── StartGameUseCase.java                      # Starts the clock
│   │   ├── TurnDownUseCase.java                       # Turns the snake down
│   │   ├── TurnLeftUseCase.java                       # Turns the snake left
│   │   ├── TurnRightUseCase.java                      # Turns the snake right
│   │   └── TurnUpUseCase.java                         # Turns the snake up
│   ├── core/
│   │   ├── App.java                                   # Holds the game's settings and assembles every layer on the event dispatch thread
│   │   ├── ArrowKey.java                              # Creates the four arrow keys, each with its turn use case
│   │   ├── GameScreen.java                            # Creates the window, the board with its game-over dialog, and the title screen
│   │   └── Gameplay.java                              # Builds the field, the food, the snake and the clock, and creates the game use cases
│   ├── domain/
│   │   ├── visitor/
│   │   │   ├── FoodVisitor.java                       # Visitor contract for reading the food
│   │   │   ├── PositionVisitor.java                   # Visitor contract for reading a cell's column and row
│   │   │   ├── ScoreVisitor.java                      # Visitor contract for reading the points
│   │   │   └── SnakeVisitor.java                      # Visitor contract for reading the snake
│   │   ├── Direction.java                             # Heading that moves a cell one step
│   │   ├── Food.java                                  # Lies on a cell of the field, feeds the snake when the head reaches it and relocates it randomly
│   │   ├── FoodListener.java                          # Hears each meal
│   │   ├── GameListener.java                          # Hears whether a step advanced or ended the game
│   │   ├── PlayArea.java                              # Tells whether a cell lies inside the field and picks a random one
│   │   ├── Position.java                              # Cell on the field that moves by an offset and compares itself with another
│   │   ├── Score.java                                 # Counts the meals the snake eats
│   │   └── Snake.java                                 # Moves, turns, grows when it eats and reports whether it crashed
│   ├── infrastructure/
│   │   └── SwingClock.java                            # Ticks the game with a Swing timer
│   └── presentation/
│       ├── design/
│       │   ├── Ink.java                               # Tints shapes and text in the two shared colours
│       │   ├── Smoothness.java                        # Smooths the edges of shapes and text
│       │   └── Typeface.java                          # Sets the font family based on a weight and size
│       ├── FoodView.java                              # Draws the food with its glow and shine
│       ├── ScoreView.java                             # Writes the score in the top-left corner
│       ├── SnakeView.java                             # Draws each segment of the snake as a rounded cell
│       ├── SwingBoard.java                            # Draws the field and the game, repaints after each step and opens the dialog at the end
│       ├── SwingDownArrowKey.java                     # Turns the snake down when the player presses the down arrow
│       ├── SwingGameOverDialog.java                   # Asks whether to try again, then restarts the game or closes the program
│       ├── SwingGrid.java                             # Converts cells to pixels
│       ├── SwingLeftArrowKey.java                     # Turns the snake left when the player presses the left arrow
│       ├── SwingRightArrowKey.java                    # Turns the snake right when the player presses the right arrow
│       ├── SwingStartButton.java                      # Draws the Start button, shows the board on a click  and starts the game
│       ├── SwingTitleScreen.java                      # Draws the title, the instructions and the Start button
│       ├── SwingUpArrowKey.java                       # Turns the snake up when the player presses the up arrow
│       └── SwingWindow.java                           # Application window that opens on the title screen and switches to the board
└── test/
    ├── application/
    │   ├── integration/
    │   │   ├── AdvanceGameUseCaseTest.java            # Checks how each tick either advances or ends the game
    │   │   ├── RestartGameUseCaseTest.java            # Checks that restarting the game begins a new one
    │   │   ├── ShowGameUseCaseTest.java               # Checks that each visitor receives its part of the game
    │   │   ├── StartGameUseCaseTest.java              # Checks that starting the game starts the clock
    │   │   ├── TurnDownUseCaseTest.java               # Checks that the snake turns down
    │   │   ├── TurnLeftUseCaseTest.java               # Checks that the snake turns left
    │   │   ├── TurnRightUseCaseTest.java              # Checks that the snake turns right
    │   │   └── TurnUpUseCaseTest.java                 # Checks that the snake turns up
    │   ├── ClockEvent.java                            # Clock events the mock clock waits for
    │   ├── DummyGameClock.java                        # Double for tests that don't check the clock
    │   └── ExpectingGameClock.java                    # Checks that a use case starts or stops the clock, in order
    └── domain/
        ├── integration/
        │   ├── FoodTest.java                          # Checks that the food feeds only a snake whose head reaches it
        │   └── SnakeTest.java                         # Checks every rule the snake follows on the field
        ├── unit/
        │   ├── DirectionTest.java                     # Checks that a heading moves a cell one step
        │   ├── PlayAreaTest.java                      # Checks which cells belong to the field
        │   ├── PositionTest.java                      # Checks how a cell moves and compares itself with others
        │   └── ScoreTest.java                         # Checks that the score counts meals and starts over
        ├── DummyGameListener.java                     # Double for tests that don't check game events
        ├── ExpectingFoodVisitor.java                  # Checks the cell where the food lies
        ├── ExpectingGameListener.java                 # Checks the game events a step reports, in order
        ├── ExpectingPositionVisitor.java              # Checks the cells are visited, in order
        ├── ExpectingScoreVisitor.java                 # Checks the points the score reports
        ├── ExpectingSnakeVisitor.java                 # Checks the cells of the snake from head to tail
        └── GameEvent.java                             # Game events the mock listener waits for
```

## Design Patterns

| Pattern     | Usage                                                                                                                                                                                                         |
|-------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Visitor** | `Snake`, `Food` and `Score` hand their cells and points to `SnakeVisitor`, `FoodVisitor` and `ScoreVisitor`. `SnakeView`, `FoodView` and `ScoreView` draw them, and no domain class exposes its fields through getters. |
| **Adapter** | `SwingClock` adapts Swing's `Timer` to the application's `GameClock` contract, so the use cases start and stop the game without importing Swing.                                                               |

## Program Flow

1. When the application starts, `App` assembles every layer on the event dispatch thread. `Gameplay` creates a 30×20 field, the food on a random cell, the snake and the clock, and binds the clock's ticks to the advance use case. The window then opens on the title screen.

2. The player clicks **Start**, the window switches to the board, and the clock starts ticking every 100 milliseconds.

3. The snake moves one cell and bites on each tick. If its head reaches the food, the food moves to a random cell and tells the snake, which grows by one segment and scores a point.

4. The snake then reports the step. If its head hit its own body or left the field, the use case stops the clock and the board opens the game-over dialog. Otherwise, the board repaints the checkerboard, then the snake, the food and the score through their visitors.

5. Each arrow key turns the snake through its own use case. The snake refuses a turn that would take its head onto its neck, so two quick presses between steps can never reverse it.

6. In the game-over dialogue, **Yes** respawns the snake, moves the food, clears the score and starts the clock again, while **No** closes the program.

## Libraries Used

### Java Standard Libraries

- **java.util.LinkedList**: Keeps the snake's segments in order from head to tail.
- **java.util.List**: Holds the segments behind the head, which the snake checks for a collision.
- **java.util.Random**: Picks the cell where the food appears.

### Swing and AWT

- **javax.swing.SwingUtilities**: Schedules the interface construction on the event dispatch thread.
- **javax.swing.JFrame**: Shows the application window.
- **javax.swing.JPanel**: Draws the title screen and the board.
- **javax.swing.JOptionPane**: Asks whether to try again when the game ends.
- **javax.swing.Timer**: Ticks the game at a fixed interval.
- **java.awt.Graphics and Graphics2D**: Draw the shapes and text of each screen.
- **java.awt.RenderingHints**: Smooths the edges of shapes and text.
- **java.awt.Color**: Defines every colour in the game.
- **java.awt.Font**: Sets the typeface of every text in the game.
- **java.awt.FontMetrics**: Measures text so the title screen and the Start button can centre it.
- **java.awt.Dimension**: Sizes the window from the field's cells.
- **java.awt.Point**: Marks where the Start button sits.
- **java.awt.Component**: Reports the size of the screen the player clicked.
- **java.awt.event.KeyAdapter and KeyEvent**: Receive the arrow keys.
- **java.awt.event.MouseAdapter and MouseEvent**: Receive the click on the Start button.

## Quality Assurance

- The unit and integration tests check the domain and the use cases without the interface. 
- The test doubles keep their expected calls in order, check each call as it arrives, and fail if one is missing at the end. 
- A one-cell field places the food on a known cell, so the tests can feed the snake without depending on chance.

### Acceptance scenarios

The acceptance scenarios drive the interface the way a player does and check only what appears on screen:

1. **Starting a game:** the application opens on the title screen, and clicking Start shows the board with the snake, the food and a score of zero.
2. **Turning:** each arrow key turns the snake, and the opposite arrow does nothing.
3. **Quick turns:** pressing two arrows between steps never makes the snake crash into its neck.
4. **Eating:** reaching the food adds one segment and one point, and the food appears on a new random cell.
5. **Crashing:** hitting the snake's own body or leaving the field opens the game-over dialog.
6. **Restarting:** answering Yes starts a new game with the starting snake and a score of zero.
7. **Exiting:** answering No closes the program.

## License

Creative Commons Attribution 4.0 International Licence (CC BY 4.0).

## Acknowledgements

This project applies clean code principles. It uses Clean Architecture to keep Swing apart from the domain and the use cases, and it takes design advice from *Clean Architecture* by Robert C. Martin and from Codigus.
