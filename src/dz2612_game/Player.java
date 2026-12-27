package dz2612_game;

public abstract class Player {
    protected Cell cell;

    public Player(Cell cell) {

        this.cell = cell;

    }

    public abstract Move move(Status status);

    @Override

    public String toString() {

        return cell.toString();

    }
}
