//package Chess.src;

import java.util.ArrayList;
import java.util.List;

public class King extends PlayablePiece{
    public King(boolean isWhite, int r, int c){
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
            return "w_king.png";
        }
        return "b_king.png";
    }
}
