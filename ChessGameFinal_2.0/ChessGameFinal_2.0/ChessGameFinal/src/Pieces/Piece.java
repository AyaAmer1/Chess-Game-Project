package Pieces;

import General.Board;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.IOException; //class that handles exceptions
import java.util.Objects;

public abstract class Piece { //field modifier
        public int col;
        public int row;
        public int xPos;
        public int yPos;
        public boolean isWhite;
        public String name;
        public int value;
        protected BufferedImage sheet;
        protected Image sprite;
        protected Board board;
        protected int scale;
        public boolean isFirstMove = true;
        public boolean isCaptured;




    public Piece(Board board, int col, int row, boolean isWhite) {
            this.board = board;
            this.col = col;
            this.row = row;
            this.isWhite = isWhite;
            this.xPos = col * board.tileSize;
            this.yPos = row * board.tileSize;

            try { //handle exception
                this.sheet = ImageIO.read(Objects.requireNonNull(ClassLoader.getSystemClassLoader().getResource("Pieces.png")));
                this.scale = this.sheet.getWidth() / 6;
            } catch (NullPointerException | IOException e) {
                e.printStackTrace();
                System.out.println("Failed to load image");
            }

        }

        public abstract boolean isValidMovement(int col, int row);

        public boolean moveCollidesWithPiece(int col, int row) {
            return false;
        }

        public void paint(Graphics g) {
            g.drawImage(this.sprite, this.xPos, this.yPos, this.board.tileSize, this.board.tileSize, (ImageObserver)null);
        }

    public boolean isCaptured() {
        return isCaptured;
    }

    }


