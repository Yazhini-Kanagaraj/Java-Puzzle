import java.util.Scanner;

public class MazeSolverCLI {

    static char[][] maze = {
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', 'S', '.', '.', '#', '.', '#'},
            {'#', '#', '#', '.', '#', '.', '#'},
            {'#', '.', '.', '.', '.', '.', '#'},
            {'#', '.', '#', '#', '#', 'E', '#'},
            {'#', '#', '#', '#', '#', '#', '#'}
    };

    static int playerRow = 1;
    static int playerCol = 1;
    static int steps = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean gameRunning = true;

        System.out.println("🧩 MAZE SOLVER GAME 🧩");
        System.out.println("Controls: W A S D | Q to quit\n");

        while (gameRunning) {
            printMaze();

            System.out.print("Move: ");
            char move = sc.next().toUpperCase().charAt(0);

            int newRow = playerRow;
            int newCol = playerCol;

            switch (move) {
                case 'W': newRow--; break;
                case 'S': newRow++; break;
                case 'A': newCol--; break;
                case 'D': newCol++; break;
                case 'Q':
                    System.out.println("👋 Game exited.");
                    return;
                default:
                    System.out.println("❌ Invalid move!");
                    continue;
            }

            if (maze[newRow][newCol] == '#') {
                System.out.println("🚫 Obstacle! Can't move.");
                continue;
            }

            if (maze[newRow][newCol] == 'E') {
                steps++;
                int score = Math.max(0, 100 - steps);
                System.out.println("\n🎉 YOU REACHED THE END!");
                System.out.println("Steps taken: " + steps);
                System.out.println("Score: " + score);
                break;
            }

            maze[playerRow][playerCol] = '.';
            playerRow = newRow;
            playerCol = newCol;
            maze[playerRow][playerCol] = 'P';
            steps++;
        }

        sc.close();
    }

    static void printMaze() {
        System.out.println();
        for (char[] row : maze) {
            for (char cell : row) {
                if (cell == 'S') {
                    System.out.print('P' + " ");
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
        System.out.println("\nSteps: " + steps);
    }
}
