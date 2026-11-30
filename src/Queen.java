//package Chess.src;

import java.util.ArrayList;
import java.util.List;

public class Queen extends PlayablePiece{
    public Queen(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(){
        return new ArrayList<>();
    }

    //check if the selected move is an option, if so make the move
    public boolean makeMove(int[] destination){
        return false;
    }

    public String getIconString(){
        if(this.isWhite()==true){
            return "w_queen.png";
        }
        return "b_queen.png";
    }
}