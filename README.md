❌⭕ Noughts and Crosses (Tic-Tac-Toe)

This project is a classic Noughts and Crosses (also known as Tic-Tac-Toe) game implemented as a desktop application using Java Swing. It features a 3x3 grid where two players, X and O, take turns to mark a space, aiming to get three of their marks in a row, column, or diagonal.

✨ Features

    Standard Gameplay: Implements the core rules of a 3x3 Noughts and Crosses game.

    Two-Player Mode: Allows two local players to compete.

    Graphical User Interface (GUI): Built with Java Swing for a responsive and intuitive interface.

    Turn Indicator: A display label clearly indicates whose turn it is ("X's turn" or "O's turn").

    Win/Draw Detection: Automatically checks for a winner (three in a row) or a draw (board full).

    Visual Feedback:

        X marks are displayed in a magenta color.

        O marks are displayed in a blue color.

        The winning/draw message is highlighted in green (Win) or orange (Draw).

    Game End State: Once the game is won or drawn, all board buttons are disabled.

🛠️ Technologies Used

    Java: The primary programming language.

    Java Swing (javax.swing): Used for creating the user interface components (e.g., JFrame, JButton, JLabel, JPanel).

    java.awt: Used for handling layout (BorderLayout, GridLayout), colors, and fonts.

🚀 How to Run

    Prerequisites: Ensure you have the Java Development Kit (JDK) installed.

    Compile: Compile the Game.java file using a Java compiler:
    Bash

javac Game.java

Run: Execute the compiled class file (assuming the main method is in a separate class or the snippet above is wrapped in a main method):
Bash

    java Game

    (Note: If the Game class does not contain the main method, you would need to run the class that initializes new Game()).

⚙️ Game Logic Highlights

Board Representation

The game state is managed using a 2D array:
Java

String[][] board = new String [3][3];

This array stores "X", "O", or null (empty) to track the state of the 9 cells.

Turn Management

The displayLabel text is used to track the current player's turn. Clicking an empty button updates the button's text, updates the board array, and switches the displayLabel text and color.

Winning Condition Check

The checkWinner() method contains the core game logic. It iterates through:

    Rows and Columns: It checks all three rows and all three columns for three matching, non-null symbols.

    Diagonals: It explicitly checks both main diagonals.

Game Termination

    If checkWinner() returns true, the winner is announced, and disableButtons() is called.

    If 9 moves have been made (movesCounter == 9) and no winner is found, the game is declared a draw.