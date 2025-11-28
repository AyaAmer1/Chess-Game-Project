package General;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import Pieces.Piece;

public class Input extends MouseAdapter{
    Game game;
    public Input(Game game) {
        this.game = game;
    }

    public void mousePressed(MouseEvent e) {
        int col = e.getX() / this.game.board.tileSize;
        int row = e.getY() / this.game.board.tileSize;
        Piece pieceXY = this.game.board.getPiece(col, row);
        if (pieceXY != null) {
            this.game.board.selectedPiece = pieceXY;
            System.out.println("SELECTED PIECE: " + pieceXY.name);
        } else if (this.game.board.selectedPiece != null) {
            Move move = new Move(this.game.board, this.game.board.selectedPiece, col, row);
            if (this.game.board.isValidMove(move) && (game.currentPlayer.isWhite == game.board.selectedPiece.isWhite)) {
                this.game.makeMove(move);
            }
        }
    }

    public void mouseReleased(MouseEvent e) {
        int col = e.getX() / this.game.board.tileSize;
        int row = e.getY() / this.game.board.tileSize;
        if (this.game.board.selectedPiece != null) {
            if(!(game.currentPlayer.isWhite == game.board.selectedPiece.isWhite)){
                System.out.println("Not Your Turn!!");
                return;
            }
            Move move = new Move(this.game.board, this.game.board.selectedPiece, col, row);
            if (this.game.board.isValidMove(move)) {
                if(!(game.currentPlayer.isWhite == game.board.selectedPiece.isWhite)){
                    System.out.println("Not Your Turn!!");
                    return;
                }
                this.game.makeMove(move);
            } else {
                this.game.board.selectedPiece.xPos = this.game.board.selectedPiece.col * this.game.board.tileSize;
                this.game.board.selectedPiece.yPos = this.game.board.selectedPiece.row * this.game.board.tileSize;
            }
        }

        this.game.board.selectedPiece = null;
        this.game.board.repaint();
    }

    public void mouseDragged(MouseEvent e) {
        if (this.game.board.selectedPiece != null) {
            if(!(game.currentPlayer.isWhite == game.board.selectedPiece.isWhite)){
                System.out.println("Not Your Turn!!");
                return;
            }
            this.game.board.selectedPiece.xPos = e.getX() - this.game.board.tileSize / 2;
            this.game.board.selectedPiece.yPos = e.getY() - this.game.board.tileSize / 2;
            this.game.board.repaint();
        }

    }
}

