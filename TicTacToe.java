import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char[][] board = new char[3][3];
        char again;

        do {
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    board[i][j] = ' ';

            char player = 'X';
            boolean gameOver = false;

            while (!gameOver) {

                System.out.println("-------------");
                for (int i = 0; i < 3; i++) {
                    System.out.print("| ");
                    for (int j = 0; j < 3; j++)
                        System.out.print(board[i][j] + " | ");
                    System.out.println("\n-------------");
                }

                System.out.println("Player " + player + " turn");
                System.out.print("Enter row (0-2): ");
                int r = sc.nextInt();
                System.out.print("Enter column (0-2): ");
                int c = sc.nextInt();

                if (r < 0 || r > 2 || c < 0 || c > 2 || board[r][c] != ' ') {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }

                board[r][c] = player;

                for (int i = 0; i < 3; i++)
                    if ((board[i][0]==player && board[i][1]==player && board[i][2]==player) ||
                        (board[0][i]==player && board[1][i]==player && board[2][i]==player))
                        gameOver = true;

                if ((board[0][0]==player && board[1][1]==player && board[2][2]==player) ||
                    (board[0][2]==player && board[1][1]==player && board[2][0]==player))
                    gameOver = true;

                boolean draw = true;
                for (int i = 0; i < 3; i++)
                    for (int j = 0; j < 3; j++)
                        if (board[i][j] == ' ')
                            draw = false;

                if (gameOver) {
                    System.out.println("Player " + player + " wins!");
                } else if (draw) {
                    System.out.println("It's a draw!");
                    gameOver = true;
                } else {
                    player = (player == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play again? (y/n): ");
            again = sc.next().charAt(0);

        } while (again == 'y' || again == 'Y');

        sc.close();
    }
}