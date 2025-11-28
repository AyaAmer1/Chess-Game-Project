package General;

import Pieces.Piece;
import java.util.ArrayList;

public  class Player {
    //attributes//access modifier

    private String name;
    boolean isWhite; //true or false //no-acc mod = default acc mod //true = white , false =black
    ArrayList<Piece> capturedPieces = new ArrayList<>(); //Generic <>: any data types //new keyword: memory

    public Player(String name, boolean isWhite){ //(parameters) //initialize attributes
        this.name = name;
        this.isWhite = isWhite;
    }

    //Method

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



}
