# Pipe Grid

A small Java AWT desktop application for building a pipe layout on a square grid. Select a grid tile, choose one of the available pipe directions, and click **Add** to place that pipe.

## Features

- 5x5 editable pipe grid
- Directional pipe tiles with simple arrow indicators
- Animated water flow through connected pipe tiles
- AWT-based desktop UI with no external dependencies
- Java 25 compatible source code

## Project Structure

```text
src/lab/Application.java              Application entry point and UI controls
src/lab/Direction.java                Pipe direction model
src/lab/PipeGrid.java                 Grid state and tile replacement logic
src/lab/Tile.java                     Base tile drawing and selection behavior
src/lab/Pipe.java                     Base pipe tile
src/lab/*Pipe.java                    Direction-specific pipe drawings
src/lab/Wall.java                     Empty grid tile
src/lab/InvalidSelectionException.java Selection exception type
```

## Requirements

- JDK 25

## Build and Run

From the project root on Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force out
javac -d out src\lab\*.java
java -cp out lab.Application
```

On macOS, Linux, or Git Bash:

```bash
mkdir -p out
javac -d out src/lab/*.java
java -cp out lab.Application
```

## Usage

1. Click a grid tile.
2. Select a pipe direction.
3. Click **Add** to place the pipe.
4. Click a pipe tile and then **Run Water** to animate water from that pipe through connected pipes.

## Git Notes

Generated Java build outputs, compiled classes, Eclipse workspace settings, and ZIP archives are excluded through `.gitignore`.
