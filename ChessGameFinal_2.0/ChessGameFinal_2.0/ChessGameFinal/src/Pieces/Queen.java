package Pieces;
import General.Board;

public class Queen extends Piece {
    public Queen(Board board, int col, int row, boolean isWhite) {
        super(board, col, row, isWhite);
        this.row = row;
        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;
        this.name = "Queen";
        this.isWhite = isWhite;
        this.sprite = this.sheet.getSubimage(1 * this.scale, isWhite ? 0 : this.scale, this.scale, this.scale).getScaledInstance(board.tileSize, board.tileSize, 4);
    }

    public boolean isValidMovement(int col, int row) {
        return this.col == col || this.row == row || Math.abs(this.col - col) == Math.abs(this.row - row);
    }

    public boolean moveCollidesWithPiece(int col, int row) {
        // scan diagonal
        if (Math.abs(this.col - col) == Math.abs(this.row - row)) {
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
            // scan straight
        } else if (this.col == col || this.row == row) {
            // scan collision left
            if (this.col > col)
                for (int c = this.col - 1; c > col; c--)
                    if (board.getPiece(c, this.row) != null)
                        return true;
            // scan collision right
            if (this.col < col)
                for (int c = this.col + 1; c < col; c++)
                    if (board.getPiece(c, this.row) != null)
                        return true;
            // scan collision up
            if (this.row > row)
                for (int r = this.row - 1; r > row; r--)
                    if (board.getPiece(this.col, r) != null)
                        return true;
            // scan collision down
            if (this.row < row)
                for (int r = this.row + 1; r < row; r++)
                    if (board.getPiece(this.col, r) != null)
                        return true;
        }
        return false;
    }

}

