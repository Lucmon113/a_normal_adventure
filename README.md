# A normal adventure
just a small project in java
A text-based survival game played entirely in the console.
You find a cave in the forest. You go in. Things do not go as planned.

Project Structure
Inventory.java -- the backpack: item storage, capacity, add/has/remove
UserInput.java -- console input helpers: yes/no prompts, validated choice prompts
Player.java -- the player's state for a single run: inventory, injury, held items
GameState.java -- state that persists across loops: loop count, loop status
Main.java -- the game itself: scenes, story, endings

How to Run

Requirements: Java 17 or newer (uses switch expressions).
Compiler: your favorite Java compiler
Run Main.java 
The game reads from standard input and prints to standard output. Any terminal works.

How To Play
The game is entirely menu-driven. Every prompt shows you the valid keys in brackets
Invalid input is rejected and re-prompted -- you can't break the game by typing nonsense.

Status
The game is complete and playable from start to finish, including all endings.

If you find a bug or an ending that doesn't feel right, the whole game lives in
Main.java --- it's meant to be read and edited.

Designed and built as a small Java project to prove my understanding of Java.

Thanks to my friends for helping test it and giving advice.
