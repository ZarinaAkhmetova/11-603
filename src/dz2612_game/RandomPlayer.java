package dz2612_game;
import java.util.Random;
public class RandomPlayer extends Player {
    private Random random = new Random();

    public RandomPlayer(Cell cell) {

        super(cell);

    }

    @Override

    public Move move(Status status) {

        while (true) {

            int r = random.nextInt(status.getRows());

            int c = random.nextInt(status.getColumns());

            Move move = new Move(r, c, cell);

            if (status.isValid(move)) {

                return move;

            }

        }

    }
}
