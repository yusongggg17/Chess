Project Name: Chess
Name: Yusong Liang (Solo)


1. Game rules:
- Standard rules for chess are all implemented, including Promotion, En Passant, and Castling.
The only exception is that promotion is slightly simplified like Chess.com, where it directly turns the pawn into Queen.

2.What the folder includes:
- README file
- Manifest.txt
- src/images :images Assets
- src/sounds : sound effects
- src: all the soure .java files

3. How to Run:
- run it with java -jar hwx.jar

4. How to compile from source:
- javac *.java
- java GameMainPage


5. How to Play:
- The interface has a few different playable options and buttons. In the north panel, there's all the game controlling buttons： 
    “Start new Game”: start a new game, reset the timers and board
    "Pause Game": while you are in a game, if you want to pause the timer and take a break, click pause game. Click again to resume
    "Show Movable Option": it's defaulted to be on, which grey out the options a piece and move to. Click again to toggle off.
    "Draw!": if both party mutually agree to draw, click this button to draw.
    "Mute Background Music": it's defaulted to be on, which loops background music. Click again to turn it off if you find the background music annoying...
- On the left panel, there's also a Timer panel. It shows the time each player has used.
- On the right panel, there's the Mode panel. The game start with standard mode, but if you are an advanced player and want to try the mystery mode, it hides all pieces' icon to make it more challenging!

6. Extra Features Implemented:
- I added prettier 2D assets for the pieces and border frames, and I also drew the mystery question mark asset
- I added all the optional buttons on the top panel that allows you to pause game, mute music, and decide whether or not to display possible movable options for each piece
- I added the timer panel that records each player's used time
- I added the mode panel that gives the player the mystery mode on top of the regular standard mode
- I added the clicking sound effects and background music.

7.Assets used:
-  Chess piece sprites: "Pixel Chess - Free asset pack" by Dani Maccari, https://dani-maccari.itch.io/pixel-chess
-  Border sprites: "Custom Border and Panels Menu All Part" by BDragon1727， https://bdragon1727.itch.io/custom-border-and-panels-menu-all-part
-  Background Music: "07 Afternoon Boredom (Loopable Version)" from "Towball's Crossing Deluxe!" by Towball, https://towball.itch.io/towballs-crossing-deluxe
-  Move piece Sound Effect: "UI Pop sound" from Pixabay. https://pixabay.com/sound-effects/film-special-effects-ui-pop-sound-316482/

