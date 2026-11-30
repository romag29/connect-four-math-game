# Connect Four Math Game

A terminal-based Connect Four game in Java featuring an interactive math challenge before every move.

## The Problem

There are not many free study games that have a variety of games other than matching games 
like Quizlet and Blooket and Kahoot.

## How It Works

Math Connect Four blends classic four-in-a-row strategy with arithmetic practice. 
Players choose their own names and terminal characters, then take turns claiming 
a spot on a 6x7 grid, with a twist: before every move, they must pass a math question
by solving a randomly generated addition problem (numbers 1 to 500). If they answer right, 
they pick a column (1–7) to drop their piece; if they answer wrong, their turn is skipped. 
The game checks for vertical, horizontal, and diagonal four-in-a-row wins as well as ties 
when the board fills up.

![System diagram](System%20Diagram.png)
![Eisenhower diagram](Eisenhower%20Matrix.docx)

## Tech Stack

- **Language:** Java
- **Libraries:** Purdue `IO` class, `java.lang.Math`
- **External Tools:** IntelliJ IDEA, Git & GitHub
- **Data Storage:** In-memory 2D `String[][]` array for the game board

## Setup

1. Make sure you have Java (JDK) set up with the Purdue `IO` class and Git installed.
2. Clone the repository and open the folder:

```bash
git clone [https://github.com/romag29/connect-four-math-game.git](https://github.com/romag29/connect-four-math-game.git)
cd connect-four-math-game
````

## Usage

Run the program from your terminal or IDE runner. The game will prompt you for player names,
 piece characters, the Math-Gate challenge, and column choices interactively.

### Example Input and Output

```text
Welcome to Connect Four!
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
Enter Player 1 name:
Roma
Enter Roma's piece character:
X
Enter Player 2 name:
Alex
Enter Alex's piece character:
O
Roma (X) - Solve to take your turn: 14 + 28 =
42
Correct!
Roma (X) - Choose a column:
4
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . X . . .
```

## Roadmap

- [x] Set up 6x7 board and terminal display

- [x] Implement alternating two-player turns and column drop logic

- [x] Add pre-turn math question addition challenge (Math.random() 1–500)

- [x] Handle four-in-a-row wins and full-board ties

- [x] Player customization (custom names and terminal characters)

- [ ] Single player vs AI player

## Demo

[Link to Video Demo](https://drive.google.com/file/d/1jd9bQudanVBBkbvsVAn4i_52ZRATl1-3/view?usp=sharing)

## Author

[Roma Ghosh](https://github.com/romag29)