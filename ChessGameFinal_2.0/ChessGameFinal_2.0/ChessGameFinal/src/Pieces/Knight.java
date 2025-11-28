/// ////////JOY//////////////////////

package Pieces;
import General.Board;

public class Knight extends Piece {
    public Knight(Board board, int col, int row, boolean isWhite) {
        super(board, col, row, isWhite);
        this.row = row;
        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;
        this.name = "Knight";
        this.isWhite = isWhite;
        this.sprite = this.sheet.getSubimage(3 * this.scale, isWhite ? 0 : this.scale, this.scale, this.scale).getScaledInstance(board.tileSize, board.tileSize, 4);
    }

    public boolean isValidMovement(int col, int row) {
        return Math.abs(col - this.col) * Math.abs(row - this.row) == 2;
    }
}