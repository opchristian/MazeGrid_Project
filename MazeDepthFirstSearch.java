/**
 * Name: Christian Dwamenah Opoku
 * Course: CS231
 * Project: Searching through Grids
 * File: MazeDepthFirstSearch.java
 * Purpose: Implements depth-first search for a maze using a Stack.
 *          DFS explores deeply along one path before backtracking.
 */

import java.util.Stack;

public class MazeDepthFirstSearch extends AbstractMazeSearch {

    // Stack stores the cells that still need to be explored
    private Stack<Cell> stack;

    /**
     * Constructor for MazeDepthFirstSearch.
     * Calls the parent constructor and initializes the stack.
     *
     * @param maze the maze to search through
     */
    public MazeDepthFirstSearch(Maze maze) {
        super(maze);
        this.stack = new Stack<Cell>();
    }

    /**
     * Removes and returns the next cell to explore.
     * Since this is DFS, we pop from the top of the stack.
     *
     * @return the next Cell to explore
     */
    public Cell findNextCell() {
        return this.stack.pop();
    }

    /**
     * Adds a cell to the stack.
     * Since this is DFS, the most recently added cell is explored first.
     *
     * @param next the Cell to add
     */
    public void addCell(Cell next) {
        this.stack.push(next);
    }

    /**
     * DFS does not need to update cells after they are already in the stack.
     *
     * @param next the Cell that would be updated
     */
    public void updateCell(Cell next) {
        // No update needed for DFS.
    }

    /**
     * Returns the number of cells still waiting to be explored.
     *
     * @return the size of the stack
     */
    public int numRemainingCells() {
        return this.stack.size();
    }
}
