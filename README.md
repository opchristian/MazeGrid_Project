# MazeGrid Project

A Java-based maze pathfinding visualizer that demonstrates how graph search algorithms explore a grid, track visited cells, and reconstruct a path between two points.

## Tech Stack

- **Java** — core language and standard library (`Stack`, `Queue`, comparators)
- **Java Swing** — windowing and 2D drawing for live search visualization (`JFrame`, `JPanel`, `Graphics`)
- **Object-oriented programming** — abstract base class, concrete search strategies, clear separation of model vs. visualization
- **Data structures & algorithms** — stacks, queues, heaps, priority queues, linked lists; DFS, BFS, and A*

## Project Overview

The maze is modeled as a **two-dimensional grid of `Cell` objects**. Each cell knows its **row** and **column**, whether it is **free** or an **obstacle**, and—during a search—which **previous cell** first reached it (or, for A*, a better predecessor if a shorter route is found).

The grid is treated as an **implicit graph**: neighbors are the four orthogonal adjacent cells that are not walls. Search algorithms **expand** from a start cell toward a target by repeatedly dequeuing the next cell to visit, examining neighbors, and **recording discovery** via the previous-cell link. When the target is reached, the program **walks backward** along those links to **reconstruct** the route from start to goal. An optional Swing display paints the maze, the exploration trail, and the final path so you can see how each algorithm behaves.

## How to Run

Make sure **Java** (JDK 8 or newer) is installed on your computer. Verify with `java -version` and `javac -version`.

### 1. Clone the repository

```bash
git clone https://github.com/opchristian/MazeGrid_Project.git
cd MazeGrid_Project
```

*(If you already have the project locally, open a terminal in the folder that contains the `.java` files.)*

### 2. Compile

```bash
javac *.java
```

### 3. Run

From the same directory:

| Command | What it does |
|--------|----------------|
| `java MazeExploration` | Prints experiment output (densities, paths, cells explored) |
| `java SearchTests` | Runs the bundled search checks |
| `java Maze` | Sample maze printed to the console |
| `java HeapTests` | Heap / priority-queue tests |

**Swing visualization** needs a graphical desktop. Call `search(start, target, true, delayMs)` on any searcher (for example in a small `main` you add) so `AbstractMazeSearch` opens `MazeSearchDisplay` and steps with the given delay in milliseconds.

## Algorithms Implemented

- **Depth-First Search (DFS)** — Uses a **last-in, first-out** discipline (stack). It pushes deep along one direction before **backtracking**, which can yield long, winding paths but fully explores branches in a depth-priority order on finite grids.

- **Breadth-First Search (BFS)** — Uses a **first-in, first-out** discipline (queue). It expands **level by level** from the start. In this **unweighted** grid (each step costs the same), BFS finds a **shortest path** in terms of the number of cells traversed.

- **A* Search** — Uses a **priority queue** (backed by a **binary heap**) so the cell with the best **estimated total cost** (distance from start plus **heuristic** distance toward the goal) is expanded next. That guides exploration **toward the goal** and typically reduces unnecessary expansion compared to uninformed search while still finding an optimal path when the heuristic is appropriate for this grid setting.

## How the System Works

1. **`Maze.java`** builds the maze: a rectangular grid with configurable size and **obstacle density**, and helpers to access cells, list neighbors, and reset search state.

2. Each grid location is a **`Cell`**: position, **`CellType`** (free vs. obstacle), and a **`prev`** reference used only during/after search.

3. A concrete searcher (`MazeDepthFirstSearch`, `MazeBreadthFirstSearch`, or `MazeAStarSearch`) receives the maze; **`AbstractMazeSearch`** holds shared **start**, **target**, and **current** cell and drives the main loop.

4. From the **current cell**, the algorithm considers **valid neighbors** (in-bounds, not obstacles, per `Maze`).

5. **Unvisited** neighbors are enqueued (or pushed) according to the algorithm’s data structure; **A*** may also **update** priority if a **better** path to an already-seen cell is found.

6. Each newly discovered cell stores **`prev`** pointing to the cell that found it, forming a **reverse linked chain** from any visited cell back toward the start.

7. When the **target** is reached, **`traceback`** follows **`prev`** from target to start and returns a **`LinkedList<Cell>`** representing the final path (or `null` if no path exists).

8. **`MazeSearchDisplay.java`** opens a Swing window and, when visualization is enabled, **repaints** the maze and overlays start, target, exploration, and the reconstructed path.

## System Design Diagram

```mermaid
flowchart TD
    A[Maze.java<br/>Creates and manages the maze grid] --> B[Cell.java<br/>Stores row, column, type, and previous cell]
    A --> C[MazeSearchDisplay.java<br/>Displays the maze visually]

    D[AbstractMazeSearch.java<br/>Base search logic] --> E[MazeDepthFirstSearch.java<br/>DFS Search]
    D --> F[MazeBreadthFirstSearch.java<br/>BFS Search]
    D --> G[MazeAStarSearch.java<br/>A* Search]

    E --> H[Uses stack-style exploration]
    F --> I[Uses Queue.java]
    G --> J[Uses PriorityQueue.java]
    J --> K[Uses Heap.java]

    H --> L[Explore valid neighboring cells]
    I --> L
    K --> L

    L --> M[Mark cells as explored]
    M --> N[Store previous cell]
    N --> O[Reconstruct final path]
    O --> C
```

This system design shows how the maze search project is organized around a shared abstract search class. DFS, BFS, and A* each extend the base search behavior but use different data structures to decide which cell to explore next. As the search moves through valid neighboring cells, each cell stores a reference to the previous cell, allowing the program to trace backward and reconstruct the final path once the target is reached.

*CS231 — Maze grid search. Course starter code may appear in display-related files; see individual source headers for authorship.*
