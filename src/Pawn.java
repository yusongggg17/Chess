import java.util.ArrayList;
import java.util.List;

public class Pawn extends PlayablePiece{

    public static Pawn lastDoubleStep;  //pawn that just moved 2 forward
    public Pawn(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(PlayablePiece[][]pieces){
        int current_r=this.getRow();
        int current_c=this.getColumn();
        List<int[]> options=new ArrayList<>();
        //normally can only move forward once, unless
        //1. first time moving, can either move forward once or twice
        //2. when there's an enemy piece northwest/northeast neightboring the pawn, it can move towards that direction once
        //3. when there's an enemy piece north neighboring the pawn, it can't move forward
        //4. promotion: if a pawn makes it to the end line of the enemy's base, it becomes a queen
        //5. En passant: if an enemy pawn move two forward right, landed right next to your pawn, in the immediate round after, 
        // the player's pawn can move diagonally to the square as if the enemy pawn has moved only one forward, and this eliminates the enemy pawn
        if(!hasMoved()){
            if(isWhite()){
                checkIsSquareMovable(current_r-1,current_c,pieces,options);
                if(pieces[current_r-1][current_c]==null)
                    checkIsSquareMovable(current_r-2,current_c,pieces,options);
            }else{
                checkIsSquareMovable(current_r+1,current_c,pieces,options);
                if(pieces[current_r+1][current_c]==null)
                    checkIsSquareMovable(current_r+2,current_c,pieces,options);
            }
        }else{
            if(isWhite()){
                checkIsSquareMovable(current_r-1,current_c,pieces,options);
            }else{
                checkIsSquareMovable(current_r+1,current_c,pieces,options);
            }
        }
        //if theres enemy pieces diagonally top of the pawn, it can move there
        int forward = isWhite() ? current_r-1 : current_r+1;
        if(forward>=0 && forward<8){
            if(current_c-1>=0 && pieces[forward][current_c-1]!=null && pieces[forward][current_c-1].isWhite() != this.isWhite()){
                options.add(new int[]{forward,current_c-1});
            }
            if(current_c+1<8 && pieces[forward][current_c+1]!=null && pieces[forward][current_c+1].isWhite() != this.isWhite()){
                options.add(new int[]{forward,current_c+1});
            }
        }
        //En passant: if thers's enemy pawn that double moved to right beside the pawn, add movable option of diagonal
        if(current_c-1>=0 && pieces[current_r][current_c-1]!=null && lastDoubleStep!=null && pieces[current_r][current_c-1]==lastDoubleStep&&lastDoubleStep.isWhite()!=this.isWhite()){   //left side check
            options.add(new int[]{forward,current_c-1});
        }else if (current_c+1<8 && pieces[current_r][current_c+1]!=null && lastDoubleStep!=null && pieces[current_r][current_c+1]==lastDoubleStep&&lastDoubleStep.isWhite()!=this.isWhite()) //right side chceck
            options.add(new int[]{forward,current_c+1});
        return options;
    }
    private void checkIsSquareMovable(int dest_r, int dest_c, PlayablePiece[][]pieces, List<int[]>options){
        if(dest_r < 0 || dest_r >= 8 || dest_c < 0 || dest_c >= 8) return;  //out of border, skip
        if(pieces[dest_r][dest_c]!=null){
            return; //if there's enemies pieces on the way of moving forward, it's not an option
        }
        else{
            options.add(new int[]{dest_r, dest_c});
        }
    }
    public String getIconString(){
        if(this.isWhite()==true){
            return "w_pawn.png";
        }
        return "b_pawn.png";
    }

    public static boolean isPawnAtEnd(PlayablePiece p){
        if(p.isWhite() ? p.getRow()==0: p.getRow()==7){
            return true;
        }
        return false;
    }

}