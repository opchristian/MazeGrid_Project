/**
 * Name: Christian Dwamenah Opoku
 * Course: CS231
 * Project: Searching through Grids
 * File: MazeExploration.java
 * Purpose: Runs experiments on DFS, BFS, and A* searches using different
 *          obstacle densities. The results help compare reachability,
 *          path length, and number of cells explored.
 */

public class MazeExploration {

    public static void main(String[] args) {

        // Number of trials to run for each density.
        int trials = 100;

        // Maze size used for the experiment.
        int rows = 30;
        int cols = 30;

        // Different obstacle densities to test.
        double[] densities = {
            0.0, 0.1, 0.2, 0.3, 0.4,
            0.5, 0.6, 0.7, 0.8, 0.9
        };

        // Print table header.
        System.out.println("Density, Reach Probability, DFS Path, BFS Path, A* Path, DFS Explored, BFS Explored, A* Explored");

        // Run the experiment for each density.
        for (double density : densities) {

            int reachableCount = 0;

            int totalDFSPath = 0;
            int totalBFSPath = 0;
            int totalAStarPath = 0;

            int totalDFSExplored = 0;
            int totalBFSExplored = 0;
            int totalAStarExplored = 0;

            for (int i = 0; i < trials; i++) {

                // Create a new maze with the current obstacle density.
                Maze maze = new Maze(rows, cols, density);

                // Use fixed start and target positions.
                Cell start = maze.get(1, 1);
                Cell target = maze.get(rows - 2, cols - 2);

                // Skip this trial if start or target is an obstacle.
                if (start.getType() == CellType.OBSTACLE || target.getType() == CellType.OBSTACLE) {
                    i--;
                    continue;
                }

                // Run DFS first.
                MazeDepthFirstSearch dfs = new MazeDepthFirstSearch(maze);
                LinkedList<Cell> dfsPath = dfs.search(start, target, false, 0);

                // Only compare path lengths if a path exists.
                if (dfsPath != null) {

                    reachableCount++;

                    totalDFSPath += dfsPath.size();
                    totalDFSExplored += maze.countVisitedCells();

                    // Reset before BFS.
                    maze.reset();

                    MazeBreadthFirstSearch bfs = new MazeBreadthFirstSearch(maze);
                    LinkedList<Cell> bfsPath = bfs.search(start, target, false, 0);

                    totalBFSPath += bfsPath.size();
                    totalBFSExplored += maze.countVisitedCells();

                    // Reset before A*.
                    maze.reset();

                    MazeAStarSearch astar = new MazeAStarSearch(maze);
                    LinkedList<Cell> astarPath = astar.search(start, target, false, 0);

                    totalAStarPath += astarPath.size();
                    totalAStarExplored += maze.countVisitedCells();
                }
            }

            // Avoid division by zero if no paths were found.
            double reachProbability = (double) reachableCount / trials;

            double avgDFSPath = reachableCount == 0 ? 0 : (double) totalDFSPath / reachableCount;
            double avgBFSPath = reachableCount == 0 ? 0 : (double) totalBFSPath / reachableCount;
            double avgAStarPath = reachableCount == 0 ? 0 : (double) totalAStarPath / reachableCount;

            double avgDFSExplored = reachableCount == 0 ? 0 : (double) totalDFSExplored / reachableCount;
            double avgBFSExplored = reachableCount == 0 ? 0 : (double) totalBFSExplored / reachableCount;
            double avgAStarExplored = reachableCount == 0 ? 0 : (double) totalAStarExplored / reachableCount;

            // Print one row of results.
            System.out.println(
                density + ", " +
                reachProbability + ", " +
                avgDFSPath + ", " +
                avgBFSPath + ", " +
                avgAStarPath + ", " +
                avgDFSExplored + ", " +
                avgBFSExplored + ", " +
                avgAStarExplored
            );
        }
    }
}
