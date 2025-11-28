////////////HEND/////////////////

package Pieces;
import General.Board;


public class King extends Piece {


    public King(Board board, int col, int row, boolean isWhite) {
        super(board, col, row, isWhite);
        this.col = col;
        this.row = row;
        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;
        this.isWhite = isWhite;
        this.name = "King";
        this.sprite = this.sheet.getSubimage(0, isWhite ? 0 : this.scale, this.scale, this.scale).getScaledInstance(board.tileSize, board.tileSize, 4);
    }

    public boolean isValidMovement(int col, int row) {
        return Math.abs((col - this.col) * (row - this.row)) == 1 || Math.abs(col - this.col) + Math.abs(row - this.row) ==1;
    }          //Diagonally                                                                //straight                                 //||canCastle(col, row)
//
//
//    public boolean canCastle(int col, int row) {
//        if (this.row == row) {
//            Piece rook;
//            if (col == 6) { // King-side castling (to the right)
//                rook = board.getPiece(7, row);
//                if (rook != null && rook.isFirstMove && isFirstMove) {
//                    return board.getPiece(5, row) == null &&
//                            board.getPiece(6, row) == null;
////                            &&
////                            !board.game.isKingInCheck();
//                }
//            } else if (col == 2) { // Queen-side castling (to the left)
//                rook = board.getPiece(0, row);
//                if (rook != null && rook.isFirstMove && isFirstMove) {
//                    return board.getPiece(1, row) == null &&
//                            board.getPiece(2, row) == null &&
//                            board.getPiece(3, row) == null;
////                            &&
////                            !board.game.isKingInCheck();
//                }
//            }
//        }
//        return false;
//    }

}








