package General;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JPanel;
import Pieces.*;

public class Board extends JPanel {
    public int tileSize = 85;
    int cols = 8;
    int rows = 8;
    public int enPassantTile = -1;
    ArrayList<Piece> piecesList = new ArrayList<>();
    public Piece selectedPiece;

    ///To start Game
    public Board() {
        this.setPreferredSize(new Dimension(this.cols * this.tileSize, this.rows * this.tileSize));
        this.addPiece();
    }

    ///To resume Game
    public Board(ArrayList<Piece> piecesList) {
        this.setPreferredSize(new Dimension(this.cols * this.tileSize, this.rows * this.tileSize));
        this.piecesList = piecesList;
    }


    public Piece getPiece(int col, int row) {
        Iterator var3 = this.piecesList.iterator();

        Piece piece;
        do {
            if (!var3.hasNext()) {
                return null;
            }

            piece = (Piece) var3.next();
        } while (piece == null || piece.col != col || piece.row != row);

        return piece;
    }

    public boolean isValidMove(Move move) {
        if (this.sameTeam(move.piece, move.capture)) {
            // System.out.println("Invalid Move: Same team piece.");
            return false;
        } else if (!move.piece.isValidMovement(move.newCol, move.newRow)) {
            //System.out.println("Invalid Move: Piece cannot move this way.");
            return false;
        } else if (move.piece.moveCollidesWithPiece(move.newCol, move.newRow)) {
            // System.out.println("Invalid Move: Move collides with another piece.");
            return false;
        } else {
            return true;
        }
    }

    ///Check if piece 1 and piece 2 are from same team --> true (so that no capture of same team)
    public boolean sameTeam(Piece p1, Piece p2) {
        if (p1 != null && p2 != null) {
            return p1.isWhite == p2.isWhite;
        } else {
            return false;
        }
    }

    public int getTitleNum(int col, int row) {
        return row * this.rows + col * this.cols;
    }

    /////Initial
    public void addPiece() {
        for (int col = 0; col < this.cols; ++col) {
            this.piecesList.add(new Pawn(this, col, 1, false));
            this.piecesList.add(new Pawn(this, col, 6, true));
        }

        this.piecesList.add(new Knight(this, 1, 0, false));
        this.piecesList.add(new Knight(this, 6, 0, false));
        this.piecesList.add(new Knight(this, 1, 7, true));
        this.piecesList.add(new Knight(this, 6, 7, true));
        this.piecesList.add(new King(this, 4, 0, false));
        this.piecesList.add(new King(this, 4, 7, true));
        this.piecesList.add(new Queen(this, 3, 0, false));
        this.piecesList.add(new Queen(this, 3, 7, true));
        this.piecesList.add(new Bishop(this, 2, 0, false));
        this.piecesList.add(new Bishop(this, 2, 7, true));
        this.piecesList.add(new Bishop(this, 5, 0, false));
        this.piecesList.add(new Bishop(this, 5, 7, true));
        this.piecesList.add(new Rook(this, 0, 0, false));
        this.piecesList.add(new Rook(this, 7, 0, false));
        this.piecesList.add(new Rook(this, 0, 7, true));
        this.piecesList.add(new Rook(this, 7, 7, true));
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        int r;
        int c;
        for (r = 0; r < this.rows; ++r) {
            for (c = 0; c < this.cols; ++c) {
                g2d.setColor((c + r) % 2 == 0 ? new Color(227, 198, 181) : new Color(157, 98, 53));
                g2d.fillRect(c * this.tileSize, r * this.tileSize, this.tileSize, this.tileSize);
            }
        }

        if (this.selectedPiece != null) {
            for (r = 0; r < this.rows; ++r) {
                for (c = 0; c < this.cols; ++c) {
                    if (this.isValidMove(new Move(this, this.selectedPiece, c, r))) {
                        g2d.setColor(new Color(68, 180, 57, 190));
                        g2d.fillRect(c * this.tileSize, r * this.tileSize, this.tileSize, this.tileSize);
                    }
                }
            }
        }

        Iterator var5 = this.piecesList.iterator();

        while (var5.hasNext()) {
            Piece piece = (Piece) var5.next();
            piece.paint(g2d);
        }

    }

    /// Used in Game class to reset game
    public void reset() {
        // Clear existing pieces
        this.piecesList.clear();

        // Re-add the pieces to the board
        addPiece();

        // Reset additional game states like En Passant
        enPassantTile = -1;

        // Ensure the selected piece is reset as well
        selectedPiece = null;

        // Repaint the board
        repaint();
    }


}