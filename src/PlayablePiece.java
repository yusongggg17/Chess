//package Chess.src;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.List;

public abstract class PlayablePiece{
    boolean isWhite;
    boolean hasMoved;
    boolean isDead;
    private ImageIcon icon;
    private int row;
    private int column;
    public PlayablePiece(boolean isWhite,int r, int c){
        this.isWhite=isWhite;
        row=r;
        column=c;
    }

    //check available movable options for each type of pieces
    public abstract List<int[]> movableOption(int dest_r, int dest_c,PlayablePiece[][]pieces);

    public abstract boolean isMovable(int r, int c,PlayablePiece[][]pieces);

    public boolean isAvailable(){
        return !isDead;
    }

    public int getRow(){
        return row;
    }

    public void setPosition(int r,int c){
        row=r;
        column=c;
    }
    
    public int getColumn(){
        return column;
    }

    public boolean hasMoved(){
        return hasMoved;
    }

    public boolean isWhite(){
        return isWhite;
    }

    //when a piece is taken by others, we need to remove it from board
    public void removeFromBoard(){
        isDead=true;
        //remove the icon   
    }

    protected abstract String getIconString();
    public ImageIcon getIcon(){
        if(icon!=null){ //already loaded
            return icon;
        }
        
        URL url=PlayablePiece.class.getResource("/images/"+getIconString());
        
        if (url == null) {
            System.out.println("failed to get icon: " + getIconString());
            url = PlayablePiece.class.getResource("/images/empty.png");
        }
        Image scaled=new ImageIcon(url).getImage().getScaledInstance(48,48,Image.SCALE_REPLICATE);
        icon = new ImageIcon(scaled);
        return icon;
    }
}
