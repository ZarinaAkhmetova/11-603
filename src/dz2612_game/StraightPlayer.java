package dz2612_game;

public class StraightPlayer extends Player {
    public StraightPlayer(Cell cell) {

        super(cell);

    }

    @Override

    public Move move(Status status) {

        for (int r = 0; r < status.getRows(); ++r) {

            for (int c = 0; c < status.getColumns(); ++c) {

                Move move = new Move(r, c, cell);

                if (status.isValid(move)) {

                    return move;

                }

            }

        }

        throw new IllegalArgumentException("Нельзя сделать ход");

    }
}
