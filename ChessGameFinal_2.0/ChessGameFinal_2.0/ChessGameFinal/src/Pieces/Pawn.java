///////////KERMINA//////////////////

package Pieces;
import General.Board;

public class Pawn extends Piece {
    public Pawn(Board board, int col, int row, boolean isWhite) {
        super(board, col, row, isWhite);
        int scale = this.sheet.getWidth() / 6;
        this.name = "Pawn";
        this.sprite = this.sheet.getSubimage(5 * scale, isWhite ? 0 : scale, scale, scale).getScaledInstance(board.tileSize, board.tileSize, 4);
    }

    public boolean isValidMovement(int col, int row) {
        int direction = this.isWhite ? 1 : -1;
        if (this.col == col && row == this.row - direction && this.board.getPiece(col, row) == null) {
            return true;
        } else if (this.isFirstMove && this.col == col && row == this.row - 2 * direction && this.board.getPiece(col, row) == null && this.board.getPiece(col, this.row - direction) == null) {
            return true;
        } else if (col == this.col - 1 && row == this.row - direction && this.board.getPiece(col, row) != null) {
            return true;
        }
        else if(board.getTitleNum(col, row)==board.enPassantTile && col==this.col -1 && row==this.row - direction && board.getPiece(col, row + direction)!=null) {
            return true; //en passant left
        }
        else if(board.getTitleNum(col, row)==board.enPassantTile && col==this.col +1 && row==this.row - direction && board.getPiece(col, row + direction)!=null) {
            return true; //en passant right
        }else {
            return col == this.col + 1 && row == this.row - direction && this.board.getPiece(col, row) != null;
        }

    }
}
