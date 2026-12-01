//package Chess.src;

import java.util.ArrayList;
import java.util.List;

public class Knight extends PlayablePiece{
    public Knight(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(int dest_r, int dest_c,PlayablePiece[][]pieces){
        int current_r=this.getRow();
        int current_c=this.getColumn();
        List<int[]> options=new ArrayList<>();
        //knights have 8 posible moving options (L shape)
        //check each one, if has enemy, take
        checkIsSquareMovable(current_r-2,current_c+1,pieces,options);
        checkIsSquareMovable(current_r+1,current_c+2,pieces,options);
        checkIsSquareMovable(current_r+2,current_c-1,pieces,options);
        checkIsSquareMovable(current_r-1,current_c-2,pieces,options);

        checkIsSquareMovable(current_r-2,current_c-1,pieces,options);
        checkIsSquareMovable(current_r-1,current_c+2,pieces,options);
        checkIsSquareMovable(current_r+2,current_c+1,pieces,options);
        checkIsSquareMovable(current_r+1,current_c-2,pieces,options);
        return options;
    }

    private void checkIsSquareMovable(int dest_r, int dest_c, PlayablePiece[][]pieces, List<int[]>options){
        if(dest_r < 0 || dest_r >= 8 || dest_c < 0 || dest_c >= 8) return;  //out of border, skip
        if(pieces[dest_r][dest_c]!=null){
            if(pieces[dest_r][dest_c].isWhite() != this.isWhite())
                    options.add(new int[]{dest_r, dest_c});
        }
        else{

            options.add(new int[]{dest_r, dest_c});
        }
    }

    public String getIconString(){
        if(this.isWhite()==true){
            return "w_knight.png";
        }
        return "b_knight.png";
    }
}