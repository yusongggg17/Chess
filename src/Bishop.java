//package Chess.src;

import java.util.*;

public class Bishop extends PlayablePiece{
    public Bishop(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(int dest_r, int dest_c,PlayablePiece[][]pieces){
        List<int[]> options=new ArrayList<>();

        //check if the destination square is diagonally alligned from the current square
        //northwest
        checkIsSquareMovable(-1, -1, pieces, options);
        //northeast
        checkIsSquareMovable(-1,  1, pieces, options);
        //southwest
        checkIsSquareMovable( 1, -1, pieces, options);
        //southeast
        checkIsSquareMovable( 1,  1, pieces, options);
        return options;
    }

    private void checkIsSquareMovable(int dir_r, int dir_c, PlayablePiece[][]pieces, List<int[]>options){
        int r = getRow() + dir_r;
        int c = getColumn() + dir_c;
        while(r >= 0 && r < 8 && c >= 0 && c < 8){  //stop if out of border
            if(pieces[r][c] != null){   //hit a piece, if enemy, add as option
                if(pieces[r][c].isWhite() != this.isWhite())
                    options.add(new int[]{r, c});     
                break;  //if not enemy, stop
            }
            options.add(new int[]{r, c});
            r += dir_r;
            c += dir_c;
        }
    }
    public String getIconString(){
        if(this.isWhite()==true){
            return "w_bishop.png";
        }
        return "b_bishop.png";
    }
}
