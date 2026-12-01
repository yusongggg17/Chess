//package Chess.src;

import java.util.ArrayList;
import java.util.List;

public class King extends PlayablePiece{
    public King(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(int dest_r, int dest_c,PlayablePiece[][]pieces){
        int current_r=this.getRow();
        int current_c=this.getColumn();
        List<int[]> options=new ArrayList<>();

        //kings can move 1 space in any direction, and can not move in to checkmate/check
        //Castling: when all squares between rook and king is clear, and both king and rook have not moved at all
        //king can't currently be in check or land in check, king can also not move through squares that can be attacked by enemy pieces
        // king moves two square towards rook, and rook jumps over king and land on square besides king
        //check northwest
        checkIsSquareMovable(current_r-1,current_c-1,pieces,options);

        //check northeast
        checkIsSquareMovable(current_r-1,current_c+1,pieces,options);

        //check southwest
        checkIsSquareMovable(current_r+1,current_c-1,pieces,options);

        //check southeast
        checkIsSquareMovable(current_r+1,current_c+1,pieces,options);

        //check north
        checkIsSquareMovable(current_r-1,current_c,pieces,options);

        //check east
        checkIsSquareMovable(current_r,current_c+1,pieces,options);

        //check south
        checkIsSquareMovable(current_r+1,current_c,pieces,options);

        //check west
        checkIsSquareMovable(current_r,current_c-1,pieces,options);
        
        return options;
    }

    private void checkIsSquareMovable(int dest_r, int dest_c, PlayablePiece[][]pieces, List<int[]>options){
        if(dest_r < 0 || dest_r >= 8 || dest_c < 0 || dest_c >= 8) return;  //out of border, skip
        if(pieces[dest_r][dest_c]!=null){
            if(pieces[dest_r][dest_c].isWhite() != this.isWhite())
                    options.add(new int[]{dest_r, dest_c});
        }
        else{
            //TODO: check for check mate

            options.add(new int[]{dest_r, dest_c});
        }
    }

    public String getIconString(){
        if(this.isWhite()==true){
            return "w_king.png";
        }
        return "b_king.png";
    }
}
