/**
 * Name: Christian Dwamenah Opoku
 * Course: CS231
 * Project: Searching through Grids
 * File: AbstractMazeSearch.java
 * Purpose: Provides the general maze-searching structure that DFS, BFS,
 *          and A* will inherit from. This class stores the maze, start cell,
 *          target cell, and current cell, and it contains the shared search,
 *          traceback, and visualization logic.
 */


import java.awt.Graphics;
import java.awt.Color;

public abstract class AbstractMazeSearch {

    // The maze being searched
    private Maze maze;

    // The starting cell of the search
    private Cell start;

    // The target cell that the search is trying to reach
    private Cell target;

    // The current cell being explored
    private Cell cur;

    /**
     * Constructor for AbstractMazeSearch.
     * Saves the maze and initializes start, target, and cur to null.
     *
     * @param maze the maze to search through
     */
    public AbstractMazeSearch(Maze maze) {
        this.maze = maze;
        this.start = null;
        this.target = null;
        this.cur = null;
    }

    /**
     * Returns the next cell to explore.
     * DFS, BFS, and A* will each implement this differently.
     *
     * @return the next Cell to explore
     */
    public abstract Cell findNextCell();

    /**
     * Adds a cell to the search structure.
     * DFS, BFS, and A* will each implement this differently.
     *
     * @param next the Cell to add
     */
    public abstract void addCell(Cell next);

    /**
     * Updates a cell in the search structure.
     * This is mainly useful for A* search.
     *
     * @param next the Cell to update
     */
    public abstract void updateCell(Cell next);

    /**
     * Returns the number of cells still waiting to be explored.
     *
     * @return the number of remaining cells
     */
    public abstract int numRemainingCells();

    /**
     * Returns the maze being searched.
     *
     * @return the Maze object
     */
    public Maze getMaze() {
        return this.maze;
    }

    /**
     * Returns the target cell.
     *
     * @return the target Cell
     */
    public Cell getTarget() {
        return this.target;
    }

    /**
     * Sets the current cell.
     *
     * @param cell the Cell to set as current
     */
    public void setCur(Cell cell) {
        this.cur = cell;
    }

    /**
     * Returns the current cell.
     *
     * @return the current Cell
     */
    public Cell getCur() {
        return this.cur;
    }

    /**
     * Returns the starting cell.
     *
     * @return the start Cell
     */
    public Cell getStart() {
        return this.start;
    }

    /**
     * Resets the search fields and resets the maze.
     */
    public void reset() {
        this.cur = null;
        this.start = null;
        this.target = null;
        this.maze.reset();
    }


    /**
     * Traces a path backward from the given cell to the start cell
     * by following each cell's previous pointer.
     *
     * @param cell the ending cell of the path
     * @return a LinkedList containing the path from start to cell
     */
    public LinkedList<Cell> traceback(Cell cell) {
        LinkedList<Cell> path = new LinkedList<Cell>();

        // If the given cell is null, there is no path.
        if (cell == null) {
            return null;
        }

        Cell current = cell;

        // Follow the previous links back to the start.
        while (current != null && current != this.start) {

            // Add to the FRONT of the list.
            // This replaces addFirst(current).
            path.add(0, current);

            current = current.getPrev();
        }

        // If we reached the start, add it to the front of the path.
        if (current == this.start) {
            path.add(0, this.start);
            return path;
        }

        // If we did not reach the start, no valid path was found.
        return null;
    }
    /**
     * Searches without visualization.
     * This keeps the simple two-parameter search method available.
     *
     * @param start the starting Cell
     * @param target the target Cell
     * @return the path from start to target if found, otherwise null
     */
    public LinkedList<Cell> search(Cell start, Cell target) {
        return search(start, target, false, 0);
    }

    /**
     * Searches for a path from the start cell to the target cell.
     * If display is true, it visualizes the search while it runs.
     *
     * @param start the starting Cell
     * @param target the target Cell
     * @param display whether to show the visualization
     * @param delay delay in milliseconds between visualization updates
     * @return the path from start to target if found, otherwise null
     */
    public LinkedList<Cell> search(Cell start, Cell target, boolean display, int delay) {

        // Reset any old search information before starting a new search.
        reset();

        // Save the start and target cells.
        this.start = start;
        this.target = target;

        // Set the current cell to the starting cell.
        setCur(start);

        // This helps the drawing/visualization work correctly.
        start.setPrev(start);

        // Create the display window only if display is true.
        MazeSearchDisplay searchDisplay = null;

        if (display) {
            searchDisplay = new MazeSearchDisplay(this, 20);
        }

        // If the start is already the target, return immediately.
        if (start == target) {
            return traceback(target);
        }

        // Add the starting cell to the search structure.
        addCell(start);

        // Continue searching while there are still cells left to explore.
        while (numRemainingCells() > 0) {

            // Slow down and repaint the visualization if display is on.
            if (display) {
                try {
                    Thread.sleep(delay);
                }
                catch (InterruptedException e) {
                    // Nothing needs to happen here for this project.
                }

                searchDisplay.repaint();
            }

            // Get the next cell based on the specific search algorithm.
            setCur(findNextCell());

            // Look through all valid neighbors of the current cell.
            for (Cell neighbor : maze.getNeighbors(getCur())) {

                // If the neighbor has not been visited yet, visit it.
                if (neighbor.getPrev() == null) {

                    // Mark where we came from.
                    neighbor.setPrev(getCur());

                    // Add this neighbor to the search structure.
                    addCell(neighbor);
                }

                // This is mainly useful for A* if a better path is found.
                else if (traceback(getCur()) != null 
                        && traceback(neighbor) != null
                        && traceback(getCur()).size() + 1 < traceback(neighbor).size()) {

                    // Update the previous pointer to the better path.
                    neighbor.setPrev(getCur());

                    // Update the cell's priority in the structure.
                    updateCell(neighbor);
                }

                // If this neighbor is the target, return the path.
                if (neighbor == target) {
                    return traceback(target);
                }
            }
        }

        // If the loop ends, no path was found.
        return null;
    }

    /**
     * Draws the maze search visualization.
     *
     * @param g the Graphics object
     * @param scale the scale of the drawing
     */
    public void draw(Graphics g, int scale) {

        // Draws the base version of the maze.
        getMaze().draw(g, scale);

        // Draws the paths taken by the searcher.
        getStart().drawAllPrevs(getMaze(), g, scale, Color.RED);

        // Draws the start cell.
        getStart().draw(g, scale, Color.BLUE);

        // Draws the target cell.
        getTarget().draw(g, scale, Color.RED);

        // Draws the current cell.
        getCur().draw(g, scale, Color.MAGENTA);

        /*
         * If the target has been found, draw the final path taken
         * by following previous pointers back to the start.
         */
        if (getTarget().getPrev() != null) {
            Cell traceBackCur = getTarget().getPrev();

            while (!traceBackCur.equals(getStart())) {
                traceBackCur.draw(g, scale, Color.GREEN);
                traceBackCur = traceBackCur.getPrev();
            }

            getTarget().drawPrevPath(g, scale, Color.BLUE);
        }
    }
}