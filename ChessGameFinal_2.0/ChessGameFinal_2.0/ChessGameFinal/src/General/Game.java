package General;

import Exceptions.GameStateException;
import Pieces.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class Game {
    Player wPlayer;
    Player bPlayer;
    Player currentPlayer;
    Board board;
    Input input;
    JLabel gameTurn;
    JLabel gameStatus;
    JButton resignButton;
    boolean inCheck = false;

    /// JOY :) ////////
    //Scanner scanner;
    public Game(String action) throws GameStateException {
        wPlayer = new Player("Player 1", true);
        bPlayer = new Player("Player 2", false);
        if(action.equals("New Game")) {
            currentPlayer = wPlayer;
            board = new Board();
        }
        else if(action.equals("Load Game")) {
            File file = new File("gameState.txt");
            if (!file.exists()) {
                System.out.println("No saved game found. Starting a new game.");
                currentPlayer = wPlayer;
                board = new Board();
            } else {
                loadGameState("gameState.txt");
            }
        }
        else {
            throw new GameStateException("The chess board is improperly configured.");
        }

        resignButton = new JButton("Resign");
        resignButton.addActionListener(e -> handleResignation());
        input = new Input(this);
        this.board.addMouseListener(input);
        this.board.addMouseMotionListener(input);
        if (board == null || board.rows != 8 || board.cols != 8) {
            throw new GameStateException("The chess board is improperly configured.");
        }

    }

//    private void handleTextDisplay() {
//        if (this.currentPlayer == wPlayer) {
//            gameTurn.setText("White's Turn");
//            if (isKingInCheck()) {
//                gameStatus.setText("King in Check");
//            } else {
//                gameStatus.setText(" ");
//            }
//        } else {
//            gameTurn.setText("Black's Turn");
//            if (isKingInCheck()) {
//                gameStatus.setText("King in Check");
//            } else {
//                gameStatus.setText(" ");
//            }
//        }
//
//    }
/// KERMINA ///
    private void handleResignation() {
        String winner = currentPlayer == wPlayer ? "Black" : "White";
        int option = JOptionPane.showConfirmDialog(null, winner + " wins by resignation! Would you like to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        } else {
            System.exit(0);
        }
    }


//////////////Rinad/////////////////////
    public void makeMove(Move move) {
        if (!isMoveSafe(move)) {
            // If the move is unsafe, show a message and don't allow the move
            gameStatus.setText("Move results in check. Try again.");
            return;
        }

        if (move.piece.name.equals("Pawn")) {
            movePawn(move);

//        }else if(move.piece.name.equals("King")){
//            moveKing(move);

       }else{
            move.piece.col = move.newCol;
            move.piece.row = move.newRow;
            move.piece.xPos = move.newCol * board.tileSize;
            move.piece.yPos = move.newRow * board.tileSize;
            move.piece.isFirstMove = false;
            this.capture(move.capture);
        }
        changeTurns();
        inCheck = isKingInCheck();


        this.saveGameState("gameState.txt");
        saveMoveHistory();
        checkGameEnd();
        board.repaint();
    }

    ///////////kermina//////////////
    // Save the move to the move history for threefold repetition
    private void saveMoveHistory() {
        StringBuilder boardState = new StringBuilder();
        for (Piece piece : board.piecesList) {
            boardState.append(piece.name).append(piece.col).append(piece.row).append(",");
        }
        moveHistory.add(boardState.toString());
        System.out.println("Move saved to history: " + boardState); // Debug log


    }


/// ///////JOY :)/////////////////
    public boolean isKingInCheck() {
        King king = getKingPiece();
        if (king != null) {
            for (Piece piece : this.board.piecesList) {
                if (piece.isWhite != currentPlayer.isWhite) {
                    ArrayList<Move> validMoves = calculateValidMoves(piece);
                    for (Move move : validMoves) {
                        if (king.row == move.newRow && king.col == move.newCol) {
                            System.out.println("Your King is in Check");
                            gameStatus.setText("Your King is in Check");
                            return true;
                        }
                    }
                }
            }
            gameStatus.setText(" ");
            return false;
        } else {
            System.out.println("King was not found");
            return false;
        }
    }

    public King getKingPiece() {
        for (Piece piece : this.board.piecesList) {
            if (piece.isWhite == currentPlayer.isWhite && piece.name.equals("King")) {
                return (King) piece;
            }
        }
        return null;
    }

     private ArrayList<Move> calculateValidMoves(Piece piece) {
        ArrayList<Move> validMoves = new ArrayList<>();
        for (int row = 0; row < board.rows; row++) {
            for (int col = 0; col < board.cols; col++) {
                if (this.board.isValidMove(new Move(this.board, piece, col, row))) {
                    validMoves.add(new Move(this.board, piece, col, row));
                }
            }
        }
        return validMoves;
    }

////////////////////////////////////////////////////////////
///////////Kermina//////////////////////////
public boolean isMoveSafe(Move move) {
    // Save original piece state
    Piece originalPiece = board.getPiece(move.newCol, move.newRow);

    // Temporarily mark the original piece as captured
    if (originalPiece != null) {
        originalPiece.isCaptured = true;
    }

    // Simulate the move
    int originalCol = move.piece.col;
    int originalRow = move.piece.row;
    move.piece.col = move.newCol;
    move.piece.row = move.newRow;
    move.piece.xPos = move.newCol * board.tileSize;
    move.piece.yPos = move.newRow * board.tileSize;
    move.piece.isFirstMove = false;



    // Check if king would be in check after this move
    boolean kingUnderAttack = false;
    King king = getKingPiece();
    if (king != null) {
        for (Piece opponentPiece : new ArrayList<>(board.piecesList)) {  // Copy list to avoid concurrent modification
            if (opponentPiece.isWhite != currentPlayer.isWhite && !opponentPiece.isCaptured) {
                ArrayList<Move> opponentMoves = calculateValidMoves(opponentPiece);
                for (Move opponentMove : opponentMoves) {
                    if (opponentMove.newCol == king.col && opponentMove.newRow == king.row) {
                        kingUnderAttack = true;
                        break;
                    }
                }
            }
        }
    }

    // Undo the move and restore the original piece state
    move.piece.col = originalCol;
    move.piece.row = originalRow;
    move.piece.xPos = originalCol * board.tileSize;
    move.piece.yPos = originalRow * board.tileSize;
    move.piece.isFirstMove = true;
    if (originalPiece != null) {
        originalPiece.isCaptured = false;  // Reset captured flag
    }

    if (kingUnderAttack) {
        return false;  // The move is not safe if the king is under attack
    }

    return !kingUnderAttack;
}

/// ///////////HEND/////////////////
    public void promotePawn(Move move) {
        // Show promotion dialog
        String[] pieces = {"Queen", "Rook", "Bishop", "Knight"};
        String choice = (String) JOptionPane.showInputDialog( //pop-up
                null,
                "Choose piece to promote to:",
                "Pawn Promotion",
                JOptionPane.PLAIN_MESSAGE,
                null,
                pieces,
                pieces[0]
        );

        switch (choice) {
            case "Queen" -> this.board.piecesList.add(new Queen(this.board, move.newCol, move.newRow, move.piece.isWhite));
            case "Rook" -> this.board.piecesList.add(new Rook(this.board, move.newCol, move.newRow, move.piece.isWhite));
            case "Bishop" -> this.board.piecesList.add(new Bishop(this.board, move.newCol, move.newRow, move.piece.isWhite));
            case "Knight" -> this.board.piecesList.add(new Knight(this.board, move.newCol, move.newRow, move.piece.isWhite));
        }

        this.capture(move.piece);
        board.repaint();
    }


    public void movePawn(Move move) {
        int colorIndex = move.piece.isWhite ? 1 : -1; //like direction in pieces

        // To check and capture en passant
        if (board.getTitleNum(move.newCol, move.newRow) == board.enPassantTile) {
            move.capture = board.getPiece(move.newCol, move.newRow + colorIndex);
        }//If the target matches the current passant tile --> the move is  passant capture.


        // Set en passant tile when the pawn moves two squares
        if (Math.abs(move.piece.row - move.newRow) == 2) { //skipped over tile is an enPassant Tile
            board.enPassantTile = board.getTitleNum(move.newCol, move.newRow + colorIndex);
        } else {
            board.enPassantTile = -1; // Reset enPassantTile if no pawn has just moved two squares
        }

        colorIndex = move.piece.isWhite ? 0 : 7;
        if (move.newRow == colorIndex) {//check if reached row 0 or 7 depending on colour
            this.promotePawn(move);
        }

        move.piece.col = move.newCol;
        move.piece.row = move.newRow;
        move.piece.xPos = move.newCol * board.tileSize;
        move.piece.yPos = move.newRow * board.tileSize;
        move.piece.isFirstMove = false;
        this.capture(move.capture);
    }

    ////////JOY///////////////////////////

    public void capture(Piece piece) {
        if (wPlayer == currentPlayer) {
            wPlayer.capturedPieces.add(piece);
        } else {
            bPlayer.capturedPieces.add(piece);
        }
        this.board.piecesList.remove(piece);
    }

    public void changeTurns() {
        if (currentPlayer == wPlayer) {
            gameTurn.setText("Black's Turn");
            currentPlayer = bPlayer;
        } else {
            gameTurn.setText("White's Turn");
            currentPlayer = wPlayer;
        }
    }

    //////////////////////Kermina///////////////////////////
    public void saveGameState(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Save the current player
            writer.write("currentPlayer=" + (currentPlayer.isWhite ? "White" : "Black"));
            writer.newLine();

            // Save En Passant state
            writer.write("enPassantTile=" + board.enPassantTile);
            writer.newLine();

            // Save all pieces
            for (Piece piece : board.piecesList) {
                writer.write(piece.getClass().getSimpleName() + "," + (piece.isWhite ? "White" : "Black") + "," + piece.col + "," + piece.row + "," + piece.isFirstMove);
                writer.newLine();
            }

            System.out.println("Game state saved successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void loadGameState(String filePath) {
        ArrayList<Piece> loadedPieces = new ArrayList<>();
        this.board = new Board(loadedPieces);
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("currentPlayer=")) {
                    this.currentPlayer = line.split("=")[1].equals("White") ? wPlayer : bPlayer;
                } else if (line.startsWith("enPassantTile=")) {
                    this.board.enPassantTile = Integer.parseInt(line.split("=")[1]);
                } else {

                    String[] parts = line.split(",");
                    String name = parts[0];
                    boolean isWhite = parts[1].equals("White");
                    int col = Integer.parseInt(parts[2]);
                    int row = Integer.parseInt(parts[3]);
                    boolean isFirstMove = Boolean.parseBoolean(parts[4]);


                    Piece piece = null;
                    switch (name) {
                        case "Pawn":
                            piece = new Pawn(this.board, col, row, isWhite);
                            break;
                        case "Rook":
                            piece = new Rook(this.board, col, row, isWhite);
                            break;
                        case "Knight":
                            piece = new Knight(this.board, col, row, isWhite);
                            break;
                        case "Bishop":
                            piece = new Bishop(this.board, col, row, isWhite);
                            break;
                        case "Queen":
                            piece = new Queen(this.board, col, row, isWhite);
                            break;
                        case "King":
                            piece = new King(this.board, col, row, isWhite);
                            break;
                    }
                    if (piece != null) {
                        piece.isFirstMove = isFirstMove;
                        loadedPieces.add(piece);
                    }
                }
            }

            System.out.println("Game state loaded successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void resetGame() {
        resetSavedGameFile();
        moveHistory.clear();
        //Reinitialize the board and pieces
        board.reset();

        // Reinitialize players and game state
        wPlayer = new Player("Player 1", true);
        bPlayer = new Player("Player 2", false);
        currentPlayer = wPlayer;  // Start with white player

        // Reset game state variables
        inCheck = false;
        gameTurn.setText("White's Turn");
        gameStatus.setText(" ");

        // Ensure the UI is updated after the reset
        board.repaint();


    }

    private void resetSavedGameFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("gameState.txt"))) {
            // Write the initial game state
            writer.write("currentPlayer=White");  // White player starts
            writer.newLine();

            writer.write("enPassantTile=-1");  // No en passant at the start
            writer.newLine();

            // Write the initial pieces
            for (Piece piece : board.piecesList) {
                writer.write(piece.getClass().getSimpleName() + "," + (piece.isWhite ? "White" : "Black") + ","
                        + piece.col + "," + piece.row + "," + piece.isFirstMove);
                writer.newLine();
            }
            System.out.println("Saved game file has been reset with initial game state.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /// ////HEND//////////////
    public void checkGameEnd() {
        if (isCheckmate()) {
            String winner = currentPlayer.isWhite ? "Black" : "White";
            int option = JOptionPane.showConfirmDialog(null, winner + " wins by checkmate! Would you like to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetGame(); // Reset the game
            } else {
                System.exit(0); // Exit the game
            }

        }else if (isStalemate()) {  //ISSUE : PAWN ON FIRST COLUMN KEEPS MOVING TWICE AT A TIME
            int option = JOptionPane.showConfirmDialog(null, "The game is a draw by stalemate! Would you like to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetGame();  // Reset the game
            } else {
                System.exit(0);  // Exit the game
            }

        } else if (isKingCaptured()) {
            String winner = currentPlayer.isWhite ? "Black" : "White";
            int option = JOptionPane.showConfirmDialog(null, winner + " wins by checkmate! Would you like to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetGame(); // Reset the game
            } else {
                System.exit(0); // Exit the game
            }
        } else if (isThreefoldRepetition()) {
            int option = JOptionPane.showConfirmDialog(null, "The game is a draw by threefold repetition! Would you like to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetGame();
            } else {
                System.exit(0);
            }
        }else if(isInsufficientMaterial()){
            int option = JOptionPane.showConfirmDialog(null, "The game is a draw due to insufficient material! Would you like to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetGame();
            } else {
                System.exit(0);
            }

        }
    }

    public boolean isCheckmate() {
        if (!isKingInCheck()) {
            return false; // Not a checkmate if the king is not in check
        }

        ArrayList<Move> allMoves = new ArrayList<>();
        for (Piece piece : board.piecesList) {
            if (piece.isWhite == currentPlayer.isWhite) {
                allMoves.addAll(calculateValidMoves(piece)); // Get all possible moves for current player
            }
        }

        for (Move move : allMoves) {
            if (isMoveSafe(move)) {
                return false; // If at least one move is safe, it's not checkmate
            }
        }

        return true; // No safe moves available, checkmate
    }


    public boolean isStalemate() {
        if (isKingInCheck()) {
            return false;
        }

        for (Piece piece : board.piecesList) {
            if (piece.isWhite == currentPlayer.isWhite) {
                ArrayList<Move> moves = calculateValidMoves(piece);
                for (Move move : moves) {
                    if (isMoveSafe(move)) {
                        return false; // A legal move exists, not a stalemate
                    }
                }
            }
        }

        return true; // No legal moves, and the king is not in check
    }


    public boolean isKingCaptured() {                   //illegal but for clarification
        boolean whiteKingPresent = false;
        boolean blackKingPresent = false;

        for (Piece piece : board.piecesList) {
            if (piece.name.equals("King")) {
                if (piece.isWhite) {
                    whiteKingPresent = true;
                } else {
                    blackKingPresent = true;
                }
            }
        }

        return !(whiteKingPresent && blackKingPresent);
    }

    private ArrayList<String> moveHistory = new ArrayList<>();

    private boolean isThreefoldRepetition() {
        if (moveHistory.isEmpty()) {
            return false; // No moves made yet, so threefold repetition isn't possible
        }

        int repetitionCount = 0;
        String lastMove = moveHistory.get(moveHistory.size() - 1); // Safely access the last move

        for (String move : moveHistory) {
            if (move.equals(lastMove)) {
                repetitionCount++;
            }
        }

        return repetitionCount >= 3;
    }


    public boolean isInsufficientMaterial() {
        // Variables to track pieces for both sides
        int whitePieceCount = 0;
        int blackPieceCount = 0;
        boolean whiteHasBishop = false;
        boolean blackHasBishop = false;
        boolean whiteHasKnight = false;
        boolean blackHasKnight = false;

        // Iterate through the board to identify pieces
        for (int row = 0; row < board.rows; row++) {
            for (int col = 0; col < board.cols; col++) {
                Piece piece = board.getPiece(row, col);
                if (piece != null) {
                    if (piece instanceof King) {
                        // Kings are always present, no need to add count
                        continue;
                    }
                    if (piece.isWhite) {
                        whitePieceCount++;
                        if (piece instanceof Bishop) {
                            whiteHasBishop = true;
                        } else if (piece instanceof Knight) {
                            whiteHasKnight = true;
                        }
                    } else {
                        blackPieceCount++;
                        if (piece instanceof Bishop) {
                            blackHasBishop = true;
                        } else if (piece instanceof Knight) {
                            blackHasKnight = true;
                        }
                    }
                }
            }
        }

        // Check for insufficient material
        if ((whitePieceCount == 0 && blackPieceCount == 0) || // Both lone kings
                (whitePieceCount == 1 && whiteHasBishop && blackPieceCount == 0) || // White king + w bishop + black king
                (whitePieceCount == 1 && whiteHasKnight && blackPieceCount == 0) || // White king + w knight + black king
                (blackPieceCount == 1 && blackHasBishop && whitePieceCount == 0) || // Black king + b bishop + white king
                (blackPieceCount == 1 && blackHasKnight && whitePieceCount == 0) || // Black king + b knight + white king
                (whitePieceCount == 1 && whiteHasBishop && blackPieceCount == 1 && blackHasKnight) || // White king +w bishop, Black king + b knight
                (whitePieceCount == 1 && whiteHasKnight && blackPieceCount == 1 && blackHasBishop) || // white king + w knight + black king + b bishop
                (whitePieceCount == 1 && whiteHasBishop && blackPieceCount == 1 && blackHasBishop) || // white king + w bishop + black king + b bishop
                (whitePieceCount == 1 && whiteHasKnight && blackPieceCount == 1 && blackHasKnight)) { // White king + w knight + Black king + b knight
            return true; // Draw by insufficient material
        }

        return false; // Game continues
    }

    ///////////////////////////////////////////////////////////////////
    /////////castling Trial - HEND ////////////////////////////////

//  public void moveKing(Move move){
//    if(Math.abs(move.piece.col - move.newCol) == 2){ //king attempting castling
//        Piece rook;
//        if(move.piece.col <move.newCol){
//            rook = board.getPiece(7, move.piece.row);
//            rook.col=5;
//            rook.xPos= rook.col*board.tileSize;
//
//        }else{
//            rook = board.getPiece(0, move.piece.row);
//            rook.col=3;
//            rook.xPos= rook.col*board.tileSize;
//        }
//        move.piece.col = move.newCol;
//        move.piece.xPos = move.newCol * board.tileSize;
//        // Set the isFirstMove flag to false for both pieces after castling
//        move.piece.isFirstMove = false;
//        rook.isFirstMove = false;
//    }
//
//
//}

}


