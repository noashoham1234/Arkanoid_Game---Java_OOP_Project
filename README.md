🎮 Arkanoid Game — Java OOP Project
Overview

This project is a full implementation of the classic Arkanoid / Breakout game written in Java.

The game was developed incrementally across multiple assignments as part of an Object-Oriented Programming course, while focusing on:

Object-Oriented Design
Collision Detection
Animation Systems
Game Architecture
Design Patterns
File I/O
Event Listeners
GUI Programming

The final result is a modular and extensible game engine supporting multiple levels, menus, score tracking, pause screens, animations, and external level configuration files.

✨ Features
🧱 Core Gameplay
Paddle controlled with keyboard arrows
Ball collision physics
Block destruction system
Multiple levels
Score tracking
Lives system
Pause functionality
🎨 Graphics & Animation
Smooth animation loop (60 FPS)
Countdown screens
Pause screen
Win / Game Over screens
Custom level backgrounds
🏗️ Architecture

The project is fully object-oriented and divided into logical packages:

Package	Responsibility
geometry	Point, Line, Rectangle, Velocity
collision	Collision detection system
sprites	Drawable game objects
animation	Animation framework
listeners	Event & hit listeners
levels	Level definitions
game	Main game flow
util	Utilities and helpers
🧠 OOP Concepts Used
Interfaces
Inheritance
Composition
Observer / Listener Pattern
Factory Pattern
Generics
Encapsulation
Polymorphism
📂 Level System

Levels are loaded dynamically from external text files.

This allows:

Easy creation of new levels
Separation between game logic and game design
Reusable block definitions
💾 High Scores

The game stores the highest score inside:

highscore.txt

The score persists between runs using Java File I/O.

▶️ How to Run
Requirements
Java 17+ (or your course version)
IntelliJ IDEA recommended
Run From IntelliJ

Run:

Ass5Game.java
Run From Terminal

Compile:

javac -cp "libs/biuoop-1.4.jar:src" src/Ass5Game.java

Run:

java -cp "libs/biuoop-1.4.jar:src" Ass5Game
🎮 Controls
Key	Action
← / →	Move paddle
P	Pause game
Space	Continue
📚 Development Stages

The game was developed gradually through 5 assignments:

Geometry & animation basics
Collision detection & paddle system
Block removal, lives & score system
Multiple levels & pause screens
Menus, high scores & level file parsing
🛠️ Technologies
Java
biuoop GUI library
Java Collections
Java File I/O
📸 Screenshots

(Add screenshots here later)

🚀 Future Improvements

Possible future extensions:

Sound effects
Power-ups
Better graphics
Mouse support
Save/load system
Level editor
👩‍💻 Author

Developed by Noa Shoham as part of an Object-Oriented Programming course project.


commit message:
Clean project structure and improve repository organization
