package dz2612_game;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        int winsX = 0, winsO = 0, draws = 0;

        Scanner scanner = new Scanner(System.in);

        Game game = new Game(new RandomPlayer(Cell.X), new StraightPlayer(Cell.O));

        int i = 0;

        int result;

        do {

            System.out.println("Игра номер " + (i+1));

            result = game.play(new MNKBoard(3, 3, 3));

            if (result == 1) {

                ++winsX;

            } else if (result == 2) {

                ++winsO;

            } else {

                ++draws;

            }

            ++i;

        } while (i < 10);

        System.out.println();

        System.out.println("Итог:");

        System.out.println("Х выиграл: " + winsX + " раз(а)");

        System.out.println("O выиграл: " + winsO + " раз(а)");

        System.out.println("Ничья: " + draws + " раз(а)");

    }
}
