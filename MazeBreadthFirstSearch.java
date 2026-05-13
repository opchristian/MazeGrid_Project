/**
 * Name: Christian Dwamenah Opoku
 * Course: CS231
 * Project: Searching through Grids
 * File: MazeBreadthFirstSearch.java
 * Purpose: Implements breadth-first search for a maze using a Queue.
 *          BFS explores cells level by level and usually finds the shortest
 *          path in an unweighted maze.
 */

import java.util.Queue;
import java.util.LinkedList;

public class MazeBreadthFirstSearch extends AbstractMazeSearch {

    // Queue stores the cells that still need to be explored
    private Queue<Cell> queue;

    /**
     * Constructor for MazeBreadthFirstSearch.
     * Calls the parent constructor and initializes the queue.
     *
     * @param maze the maze to search through
     */
    public MazeBreadthFirstSearch(Maze maze) {
        super(maze);
        this.queue = new LinkedList<Cell>();
    }

    /**
     * Removes and returns the next cell to explore.
     * Since this is BFS, we remove from the front of the queue.
     *
     * @return the next Cell to explore
     */
    public Cell findNextCell() {
        return this.queue.poll();
    }

    /**
     * Adds a cell to the back of the queue.
     * Since this is BFS, older cells are explored before newer cells.
     *
     * @param next the Cell to add
     */
    public void addCell(Cell next) {
        this.queue.offer(next);
    }

    /**
     * BFS does not need to update cells after they are already in the queue.
     *
     * @param next the Cell that would be updated
     */
    public void updateCell(Cell next) {
        // No update needed for BFS.
    }

    /**
     * Returns the number of cells still waiting to be explored.
     *
     * @return the size of the queue
     */
    public int numRemainingCells() {
        return this.queue.size();
    }
}