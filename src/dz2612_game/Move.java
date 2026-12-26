package dz2612_game;

public class Move {
    private int row;

    private int column;

    private Cell value;

    public Move(int row, int column, Cell value) {

        this.row = row;

        this.column = column;

        this.value = value;

    }

    public int getRow() {

        return row;

    }

    public int getColumn() {

        return column;

    }

    public Cell getValue() {

        return value;

    }

    @Override

    public String toString() {

        return row + " " + column + " " + value;

    }
}
