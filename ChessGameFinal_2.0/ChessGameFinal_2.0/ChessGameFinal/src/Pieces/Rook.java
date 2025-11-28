package Pieces;
import General.Board;

public class Rook extends Piece {
    public Rook(Board board, int col, int row, boolean isWhite) {
        super(board, col, row, isWhite);
        this.col = col;
        this.row = row;
        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;
        this.isWhite = isWhite;
        this.name = "Rook";
        this.sprite = this.sheet.getSubimage(4 * this.scale, isWhite ? 0 : this.scale, this.scale, this.scale).getScaledInstance(board.tileSize, board.tileSize, 4);
    }

    public boolean isValidMovement(int col, int row) {
        return this.col == col || this.row == row;
    }

    public boolean moveCollidesWithPiece(int col, int row) {
        int c;
        if (this.col > col) {
            for(c = this.col - 1; c > col; --c) {
                if (this.board.getPiece(c, this.row) != null) {
                    return true;
                }
            }
        }

        if (this.col < col) {
            for(c = this.col + 1; c < col; ++c) {
                if (this.board.getPiece(c, this.row) != null) {
                    return true;
                }
            }
        }

        if (this.row > row) {
            for(c = this.row - 1; c > row; --c) {
                if (this.board.getPiece(this.col, c) != null) {
                    return true;
                }
            }
        }

        if (this.row < row) {
            for(c = this.row + 1; c < row; ++c) {
                if (this.board.getPiece(this.col, c) != null) {
                    return true;
                }
            }
        }

        return false;
    }


}
