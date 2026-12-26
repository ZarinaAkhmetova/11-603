package dz2612_game;

public class Game {
    private Player player1, player2;

    public Game(Player player1, Player player2) {

        this.player1 = player1;

        this.player2 = player2;

    }

    public int play(Board board) {

        System.out.println("Доска:");

        System.out.println(board);

        while (true) {

            int result1 = move(board, player1, 1);

            if (result1 != -1) {

                return result1;

            }

            int result2 = move(board, player2, 2);

            if (result2 != -1) {

                return result2;

            }

        }

    }

    private int move(Board board, Player player, int playerNumber) {

        Move move = player.move(board.getStatus());

        Result result = board.makeMove(move);

        System.out.println("Игрок " + player + ", ход: " + move);

        System.out.println("Доска:\n" + board);

        if (result == Result.WIN) {

            System.out.println("Игрок " + player + " выиграл");

            return playerNumber;

        } else if (result == Result.LOSE) {

            System.out.println("Игрок " + player + " проиграл");

            return playerNumber == 1 ? 2 : 1;

        } else if (result == Result.DRAW) {

            System.out.println("Ничья");

            return 0;

        } else {

            return -1;

        }

    }
}
