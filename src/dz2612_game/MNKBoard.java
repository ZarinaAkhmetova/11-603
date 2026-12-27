package dz2612_game;

public class MNKBoard implements Status {
    private Cell[][] cells;

    private int k;

    private Cell turn;

    private int emptyCells;

    public MNKBoard(int rows, int columns, int k) {

        this.cells = new Cell[rows][columns];

        for (int r = 0; r < rows; ++r) {

            for (int c = 0; c < columns; ++c) {

                cells[r][c] = Cell.E;

            }

        }

        emptyCells = rows * columns;

        this.k = k;

        turn = Cell.X;

    }

    private Cell another(Cell c) {

        if (c == Cell.X) {

            return Cell.O;

        } else if (c == Cell.O) {

            return Cell.X;

        }

        return Cell.E;

    }

    private static char getSymbol(Cell cell) {

        if (cell.equals(Cell.X)) {

            return 'X';

        } else if (cell.equals(Cell.O)) {

            return 'O';

        } else {

            return '.';

        }

    }

    @Override

    public int getRows() {

        return cells.length;

    }

    @Override

    public int getColumns() {

        return cells[0].length;

    }

    @Override

    public Result makeMove(Move move) {

        if (!isValid(move)) {

            return Result.LOSE;

        }

        cells[move.getRow()][move.getColumn()] = move.getValue();

        --emptyCells;

        if (whoIsWinner() == turn) {

            return Result.WIN;

        } else if (whoIsWinner() == another(turn)) {

            return Result.LOSE;

        }

        if (emptyCells == 0) {

            return Result.DRAW;

        }

        turn = another(turn);

        return Result.UNKNOWN;

    }

    private Cell whoIsWinner() {

        for (int i = 0; i < getRows(); ++i) {

            for (int j = 0; j < getColumns(); ++j) {

                Cell b = cells[i][j];

                if (b == Cell.E) {

                    continue;

                }

                boolean flag = false;

                if (j + (k - 1) < getColumns()) { // есть смысл проверять k клеток по горизонтали вправо, не выйдем за пределы доски

                    flag = true;

                    for (int q = 1; q < k; ++q)

                        if (cells[i][j + q] != b) {

                            flag = false;

                            break;

                        }

                    if (flag) {

                        return b;

                    }

                    if (i + (k - 1) < getRows()) { // есть смысл проверять k клеток по диагонали вправо вниз, не выйдем за пределы доски

                        flag = true;

                        for (int q = 1; q < k; ++q)

                            if (cells[i + q][j + q] != b) {

                                flag = false;

                                break;

                            }

                    }

                    if (flag) {

                        return b;

                    }

                    if (i - (k - 1) >= 0) { // есть смысл проверять k клеток по диагонали вправо вверх, не выйдем за пределы доски

                        flag = true;

                        for (int q = 1; q < k; ++q) {

                            if (cells[i - q][j + q] != b) {

                                flag = false;

                                break;

                            }

                        }

                    }

                    if (flag) {

                        return b;

                    }

                }

                if (j - (k + 1) >= 0) { // есть смысл проверять k клеток по горизонтали влево, не выйдем за пределы доски

                    flag = true;

                    for (int q = 1; q < k; ++q)

                        if (cells[i][j - q] != b) {

                            flag = false;

                            break;

                        }

                    if (flag) {

                        return b;

                    }

                    if (i + (k - 1) < getRows()) { // есть смысл проверять k клеток по диагонали влево вниз, не выйдем за пределы доски

                        flag = true;

                        for (int q = 1; q < k; ++q)

                            if (cells[i + q][j - q] != b) {

                                flag = false;

                                break;

                            }

                    }

                    if (flag) {

                        return b;

                    }

                    if (i - (k - 1) >= 0) { // есть смысл проверять k клеток по диагонали влево вверх, не выйдем за пределы доски

                        flag = true;

                        for (int q = 1; q < k; ++q) {

                            if (cells[i - q][j - q] != b) {

                                flag = false;

                                break;

                            }

                        }

                    }

                    if (flag) {

                        return b;

                    }

                }

                if (i + (k - 1) < getRows()) { // есть смысл проверять k клеток по вертикали вверх, не выйдем за пределы доски

                    flag = true;

                    for (int q = 1; q < k; ++q) {

                        if (cells[i + q][j] != b) {

                            flag = false;

                            break;

                        }

                    }

                }

                if (flag) {

                    return b;

                }

                if (i - (k - 1) >= 0) { // есть смысл проверять k клеток по вертикали вниз, не выйдем за пределы доски

                    flag = true;

                    for (int q = 1; q < k; ++q) {

                        if (cells[i - q][j] != b) {

                            flag = false;

                            break;

                        }

                    }

                }

                if (flag) {

                    return b;

                }

            }

        }

        return Cell.E;

    }

    @Override

    public boolean isValid(Move move) {

        return 0 <= move.getRow() && move.getRow() < getRows()

                && 0 <= move.getColumn() && move.getColumn() < getColumns()

                && cells[move.getRow()][move.getColumn()] == Cell.E;

    }

    @Override

    public Cell getCell(int r, int c) {

        return cells[r][c];

    }

    @Override

    public String toString() {

        StringBuilder sb = new StringBuilder();

        for (int r = 0; r < getRows(); r++) {

            sb.append(r + " ");

            for (int c = 0; c < getColumns(); c++) {

                sb.append(getSymbol(cells[r][c]));

            }

            sb.append("\n");

        }

        return sb.toString();

    }
}
