package dz2612_game;
import java.util.Scanner;
public class StudentPlayer extends Player {
    private Scanner scanner;

    public StudentPlayer(Cell cell, Scanner scanner) {

        super(cell);

        this.scanner = scanner;

    }

    @Override

    public Move move(Status status) {

        while (true) {

            System.out.println("Ваш ход, " + cell + ". Введите номер строки и столбца:");

            Move move = new Move(scanner.nextInt(), scanner.nextInt(), cell);

            if (status.isValid(move)) {

                return move;

            } else {

                System.out.println("Ход неправильный");

            }

        }

    }
}
