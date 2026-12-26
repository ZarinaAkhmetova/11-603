package dz2612_game;

public interface Board {
    int getRows();

    int getColumns();

    Status getStatus();

    Result makeMove(Move move);
}
