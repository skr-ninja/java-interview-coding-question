package sample4;

public class TicToc {
    int[][] board;
    int row;
    int col;

    TicToc() {
        board = new int[3][3];
        this.row = 0;
        this.col = 0;
    }
    public TicToc(int row, int col) {
        board = new int[3][3];
        this.row = row;
        this.col = col;

    }
}
