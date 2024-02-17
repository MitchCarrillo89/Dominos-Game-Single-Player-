Dominos Game Project 2

Mitchell Carrillo

mcarrillo71@unm.edu

Spring 2024 semester

This is the README file that explains how the game should work overall:

# Domino Game

## Description
The `GameStart` class serves as the backbone for a console-based domino game where players take turns placing dominos on
a playing board. This game pits a human player against a computer player in a battle of strategy and luck.

## Features
- **Player Turns**: Alternates between human player and computer player turns.
- **Domino Placement**: Players can choose to place a domino on either the left or right side of the playing board.
- **Drawing from Boneyard**: Players can draw a domino from the boneyard if they don't have a valid move.
- **Rotation of Dominos**: Players can choose to rotate a domino before placing it on the playing board.
- **Game Over Conditions**: The game ends when either player has an empty tray or the boneyard is empty.

## Usage
To play the game, simply run the `main` method in the `GameStart` class or ran with jar file.

## Dependencies
This class relies on the following classes:
- `Player`: Represents a player in the game.
- `PlayingBoard`: Manages the state of the playing board.
- `BoneYard`: Represents the collection of dominos available for drawing.
- `Domino`: Represents an individual domino piece.

## How to Play
1. When prompted, choose an action:
   - Play a domino: `[P]`
   - Draw a domino from the boneyard: `[D]`
   - Quit the game: `[Q]`
2. If playing a domino, select a domino from your tray and specify the side (left or right) to place it on the playing board.
3. If drawing from the boneyard, a domino will be added to your tray.
4. Continue taking turns until the game ends.
5. The game ends when either player has an empty tray or the boneyard is empty.
6. The player with the lowest Domino total score or empty tray wins.

# Bugs in Dominos Game

1. **End Check**: The game doesn't properly check if a player or computer has attempted to play a domino before ending. 
It currently ends when the boneyard is empty and the human/computer player tray is empty.

2. **Incorrect User Input**: If a human player enters the wrong value, the recursion of the game play may not function 
properly. This can lead to unexpected behavior and disrupt the game flow. 
While it doesn't occur consistently, it's essential for users to make correct selections for the game to operate as intended.

3. **Input Registration Issue**: Sometimes, the game fails to register the player's input, particularly when selecting the left or right cue. 
Pressing the letters "l" or "r" may suddenly stop working, causing the previous recursion selection to interfere with the game. 
As a result, the displayed game board of dominos may become incorrect.

4. **Clarity of Domino Placement**: The instructions on how to play a domino on the right or left side of the domino board could be clearer. 
Providing clearer guidelines on this aspect of gameplay could enhance the user experience and reduce confusion.

5. **Index Out of Bounds Issue**: If the computer is unable to play a domino and attempts to pull from the boneyard, 
it might encounter an index out of bounds problem. This issue needs to be addressed to prevent unexpected errors during gameplay.

6. **Handling [0 0] Domino**: If the human player chooses a domino with values [0 0], the computer player may fail to select a domino to play. 

7. Proper handling of this scenario is necessary to ensure smooth gameplay and prevent potential disruptions.



