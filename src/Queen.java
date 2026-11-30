//package Chess.src;

import java.util.ArrayList;
import java.util.List;

public class Queen extends PlayablePiece{
    public Queen(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(int dest_r, int dest_c,PlayablePiece[][]pieces){
        return new ArrayList<>();
    }

    public boolean isMovable(int r, int c,PlayablePiece[][]pieces){
        return true;
    }


    public String getIconString(){
        if(this.isWhite()==true){
            return "w_queen.png";
        }
        return "b_queen.png";
    }
}