/**
 * Name: Christian Dwamenah Opoku
 * Course: CS231
 * Project: Searching through Grids
 * File: MazeAStarSearch.java
 * Purpose: Implements A* search for a maze using a PriorityQueue.
 *          A* chooses the cell with the lowest estimated total path cost.
 */

import java.util.Comparator;


public class MazeAStarSearch extends AbstractMazeSearch {

    // PriorityQueue stores cells based on their A* priority
    private PriorityQueue<Cell> priorityQueue;

    /**
     * Constructor for MazeAStarSearch.
     * Calls the parent constructor and initializes the priority queue
     * using a Heap and a Comparator.
     *
     * @param maze the maze to search through
     */
    public MazeAStarSearch(Maze maze) {
        super(maze);

        // Create a priority queue using a Heap.
        // The comparator tells the Heap which Cell has higher priority.
        this.priorityQueue = new Heap<Cell>(new CellComparator());
    }

    /**
     * Comparator for comparing two Cells based on A* priority.
     * The cell with the smaller priority value should come first.
     */
    private class CellComparator implements Comparator<Cell> {

        /**
         * Compares two cells.
         *
         * @param cell1 the first Cell
         * @param cell2 the second Cell
         * @return a negative number if cell1 has higher priority,
         *         a positive number if cell2 has higher priority,
         *         or 0 if they have the same priority
         */
        public int compare(Cell cell1, Cell cell2) {
            int priority1 = getPriority(cell1);
            int priority2 = getPriority(cell2);

            return priority1 - priority2;
        }
    }

    /**
     * Calculates the A* priority of a cell.
     * Priority = distance from start + estimated distance to target.
     *
     * @param cell the Cell whose priority we want
     * @return the priority value
     */
    private int getPriority(Cell cell) {
        return getDistanceFromStart(cell) + getEstimatedDistanceToTarget(cell);
    }

    /**
     * Finds how many steps it took to reach this cell from the start.
     * We can use traceback because every visited cell stores its previous cell.
     *
     * @param cell the Cell to measure
     * @return the number of steps from start to this cell
     */
    private int getDistanceFromStart(Cell cell) {
        LinkedList<Cell> path = traceback(cell);

        // If there is no path yet, treat it as very expensive.
        if (path == null) {
            return Integer.MAX_VALUE;
        }

        // Path size counts cells, so steps are size - 1.
        return path.size() - 1;
    }

    /**
     * Estimates the distance from this cell to the target using Manhattan distance.
     *
     * @param cell the Cell to measure
     * @return the estimated distance to the target
     */
    private int getEstimatedDistanceToTarget(Cell cell) {
        Cell target = getTarget();

        int rowDifference = Math.abs(cell.getRow() - target.getRow());
        int colDifference = Math.abs(cell.getCol() - target.getCol());

        return rowDifference + colDifference;
    }

    /**
     * Removes and returns the cell with the best priority.
     *
     * @return the next Cell to explore
     */
    public Cell findNextCell() {
        return this.priorityQueue.poll();
    }

    /**
     * Adds a cell to the priority queue.
     *
     * @param next the Cell to add
     */
    public void addCell(Cell next) {
        this.priorityQueue.offer(next);
    }

    /**
     * Updates a cell's priority in the priority queue.
     * This matters for A* because a better path to the same cell may be found.
     *
     * @param next the Cell to update
     */
    public void updateCell(Cell next) {
        this.priorityQueue.updatePriority(next);
    }

    /**
     * Returns the number of cells still waiting to be explored.
     *
     * @return the size of the priority queue
     */
    public int numRemainingCells() {
        return this.priorityQueue.size();
    }
}
