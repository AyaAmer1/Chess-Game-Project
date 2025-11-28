package Pieces;
import General.Board;

public class Bishop extends Piece {
    public Bishop(Board board, int col, int row, boolean isWhite) {
        super(board, col, row, isWhite);
        this.row = row;
        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;
        this.name = "Bishop";
        this.isWhite = isWhite;
        this.sprite = this.sheet.getSubimage(2 * this.scale, isWhite ? 0 : this.scale, this.scale, this.scale).getScaledInstance(board.tileSize, board.tileSize, 4);
    }

    public boolean isValidMovement(int col, int row) {
        return Math.abs(this.col - col) == Math.abs(this.row - row);
    }

    public boolean moveCollidesWithPiece(int col, int row) {
        // scan collision up left
        if (this.col > col && this.row > row)
            for (int i = 1; i < Math.abs(this.col - col); i++)
                if (board.getPiece((this.col - i), (this.row - i)) != null)
                    return true;
        // scan collision up right
        if (this.col < col && this.row > row)
            for (int i = 1; i < Math.abs(this.col - col); i++)
                if (board.getPiece((this.col + i), (this.row - i)) != null)
                    return true;
        // scan collision down left
        if (this.col > col && this.row < row)
            for (int i = 1; i < Math.abs(this.col - col); i++)
                if (board.getPiece((this.col - i), (this.row + i)) != null)
                    return true;
        // scan collision down right
        if (this.col < col && this.row < row)
            for (int i = 1; i < Math.abs(this.col - col); i++)
                if (board.getPiece((this.col + i), (this.row + i)) != null)
                    return true;
        return false;
    }
}