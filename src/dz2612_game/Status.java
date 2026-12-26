package dz2612_game;

public interface Status extends Board {
    boolean isValid(Move move);

    Cell getCell(int r, int c);

    @Override

    public default Status getStatus() {

        return this;

    }
}
