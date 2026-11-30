//package Chess.src;

import java.util.*;

public class Bishop extends PlayablePiece{
    public Bishop(boolean isWhite, int r, int c){
        super(isWhite,r,c);
    }
    public List<int[]> movableOption(int dest_r, int dest_c,PlayablePiece[][]pieces){
        int current_r=this.getRow();
        int current_c=this.getColumn();
        
        List<int[]> options=new ArrayList<>();

        //check if the destination square is diagonally alligned from the current square
        //check northwest
        int temp_r=current_r-1;
        int temp_c=current_c-1;
        while(temp_r>=0 &&temp_c>=0){   //if out of boundary, stop
            if (pieces[temp_r][temp_c]!=null){  //if hit another piece, stop adding to the list
                //if the hit piece is an enemy piece, add it to the movable option
                if(pieces[temp_r][temp_c].isWhite && pieces[current_r][current_c].isWhite || !pieces[temp_r][temp_c].isWhite && !pieces[current_r][current_c].isWhite)
                    options.add(new int[]{temp_r, temp_c});
                break;  //else, stop
            }
            options.add(new int[]{temp_r, temp_c});
            temp_r--;
            temp_c--;
        }

        //check northeast
        temp_r=current_r-1;
        temp_c=current_c+1;
        while(temp_r>=0 &&temp_c<8){   //if out of boundary, stop
            if (pieces[temp_r][temp_c]!=null){  //if hit another piece, stop adding to the list
                //if the hit piece is an enemy piece, add it to the movable option
                if(pieces[temp_r][temp_c].isWhite && pieces[current_r][current_c].isWhite || !pieces[temp_r][temp_c].isWhite && !pieces[current_r][current_c].isWhite)
                    options.add(new int[]{temp_r, temp_c});
                break;  //else, stop
            }
            options.add(new int[]{temp_r, temp_c});
            temp_r--;
            temp_c++;
        }
        temp_r=current_r;
        temp_c=current_c;

        //check southwest
        temp_r=current_r+1;
        temp_c=current_c-1;
        while(temp_r<8 &&temp_c>=0){   //if out of boundary, stop
            if (pieces[temp_r][temp_c]!=null){  //if hit another piece, stop adding to the list
                //if the hit piece is an enemy piece, add it to the movable option
                if(pieces[temp_r][temp_c].isWhite && pieces[current_r][current_c].isWhite || !pieces[temp_r][temp_c].isWhite && !pieces[current_r][current_c].isWhite)
                    options.add(new int[]{temp_r, temp_c});
                break;  //else, stop
            }
            options.add(new int[]{temp_r, temp_c});
            temp_r++;
            temp_c--;
        }

        //check southeast
        temp_r=current_r+1;
        temp_c=current_c+1;
        while(temp_r<8 &&temp_c<8){   //if out of boundary, stop
            if (pieces[temp_r][temp_c]!=null){  //if hit another piece, stop adding to the list
                //if the hit piece is an enemy piece, add it to the movable option
                if(pieces[temp_r][temp_c].isWhite && pieces[current_r][current_c].isWhite || !pieces[temp_r][temp_c].isWhite && !pieces[current_r][current_c].isWhite)
                    options.add(new int[]{temp_r, temp_c});
                break;  //else, stop
            }
            options.add(new int[]{temp_r, temp_c});
            temp_r++;
            temp_c++;
        }
        return options;
    }

    public boolean isMovable(int dest_r, int dest_c,PlayablePiece[][]pieces){
        for (int[] option: movableOption(dest_r, dest_c, pieces)){
            if(option[0]==dest_r && option[1]==dest_c){
                return true;
            }
        } 
        return false;
    }

    public String getIconString(){
        if(this.isWhite()==true){
            return "w_bishop.png";
        }
        return "b_bishop.png";
    }
}
