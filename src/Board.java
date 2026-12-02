import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Board extends JPanel{
    private PlayablePiece[][] pieces=new PlayablePiece[8][8];    //where each piece is curretly at
    private JPanel[][] squares=new JPanel[8][8];    //the 8*8 board

    Player w_player= new Player(true);  //first player, goes first, white
    Player b_player= new Player(false); //second player, goes second, black
    public boolean isCurrentPlayerWhite;

    private PlayablePiece previouslySelected;
    private boolean isGamePaused;

    private boolean isStandardMode=true;

    private JLabel  announcementLabel;
    public Board(){
        //draw the board GUI
        this.setLayout(new GridBagLayout());
        JPanel board =new JPanel(new GridLayout(8,8));
        board.setPreferredSize(new Dimension (400,400));
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JPanel square = new JPanel();
                square.setBackground((i + j) % 2 == 0 ? Color.WHITE : new Color(92, 64, 51));
                
                final int row = i;
                final int col = j;
                //add listener for each small square, when mouse pressed, check if its currently the correct player
                square.addMouseListener(new MouseAdapter() {
                    @Override 
                    public void mousePressed(MouseEvent c){
                        if(isGamePaused){
                            return;
                        }
                        //-----if click on empty slot -----
                        if(pieces[row][col]==null){
                            //check if previously selected a piece
                            if(previouslySelected!=null){
                                //check if this empty slot is a movable option for the previously selected piece
                                if(isSquareMovable(row,col)){
                                    //if movable move the piece, remove previous location storage
                                    pieces[row][col]=previouslySelected;
                                    pieces[previouslySelected.getRow()][previouslySelected.getColumn()]=null;
                                    previouslySelected.setPosition(row,col);
                                    isCurrentPlayerWhite=!isCurrentPlayerWhite;
                                    announcementLabel.setText(isCurrentPlayerWhite? "Player 1(white) go!" : "Player 2(black) go!");
                                }
                            }
                            previouslySelected=null;
                            drawBoard();
                            return;
                        }

                        //-----if click on a piece------

                        //check whether or not the current pressed piece belongs to the current player
                        //if so, set previously selected piecce to be the current selected piece
                        if (isCurrentPlayerWhite && pieces[row][col].isWhite()){
                            previouslySelected=pieces[row][col];
                        }else if(!isCurrentPlayerWhite && !pieces[row][col].isWhite()){
                            previouslySelected=pieces[row][col];
                        }else{
                            //if don't belong, check for preivously selected piece, if previously selected a piece, check if it's movable to this location, if so remove the the piece at the location (dead)
                            //if not, set previously selected to null
                            if(previouslySelected!=null){
                                if(isSquareMovable(row,col)){
                                    pieces[row][col]=previouslySelected;
                                    pieces[previouslySelected.getRow()][previouslySelected.getColumn()]=null;
                                    previouslySelected.setPosition(row,col);
                                    isCurrentPlayerWhite=!isCurrentPlayerWhite;
                                    announcementLabel.setText(isCurrentPlayerWhite? "Player 1(white) go!" : "Player 2(black) go!");
                                } 
                                previouslySelected=null;
                            }else{
                                previouslySelected=null;
                            }
                        }
                        drawBoard();
                    }
                });
                squares[i][j]=square;
                board.add(square);
            }
        }
        this.add(board);
        this.setBackground(new Color(170, 255, 195));
    
        //reset all pieces to correct location
        resetBoard();
    }

    //call each pieces' isMovable function to check if clicked square is an movable option
    public boolean isSquareMovable(int row, int column){
        return previouslySelected.isMovable(row, column,pieces);
    }

    public void setPauseBoard(boolean freeze){
        isGamePaused=freeze;
    }

    //called by gamemainpage when player clicks a mode button
    public void setIsStandardMode(boolean isStandard){
        isStandardMode=isStandard;
        drawBoard();
    }

    //reset the whole board to new
    public void resetBoard(){
        //clean out board first
        for(int i =0;i<8;i++){
            for(int j=0;j<8;j++){
                pieces[i][j]=null;
            }
        }

        //black at top
        pieces[0][0]=new Rook(false,0,0);
        pieces[0][1]=new Knight(false,0,1);
        pieces[0][2]=new Bishop(false,0,2);
        pieces[0][3]=new Queen(false,0,3);
        pieces[0][4]=new King(false,0,4);
        pieces[0][5]=new Bishop(false,0,5);
        pieces[0][6]=new Knight(false,0,6);
        pieces[0][7]=new Rook(false,0,7);

        //white at bottom
        pieces[7][0]=new Rook(true,7,0);
        pieces[7][1]=new Knight(true,7,1);
        pieces[7][2]=new Bishop(true,7,2);
        pieces[7][3]=new Queen(true,7,3);
        pieces[7][4]=new King(true,7,4);
        pieces[7][5]=new Bishop(true,7,5);
        pieces[7][6]=new Knight(true,7,6);
        pieces[7][7]=new Rook(true,7,7);

        //set the two rows of pawns
        for(int r=1;r<8;r+=5){
            for(int c=0;c<8;c++){
                if(r==1){
                    pieces[r][c]=new Pawn(false,r,c);
                }else{
                    pieces[r][c]=new Pawn(true,r,c);
                }
            }
        }
        isCurrentPlayerWhite=true;    //reset it to white player (first)
        if (announcementLabel != null) {
            announcementLabel.setText("Game started! Player 1(white) please go!");
        }
        drawBoard();
    }
    public void drawBoard(){
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                JPanel s= squares[i][j];
                s.removeAll();
                if(pieces[i][j]!=null){
                    s.add(new JLabel(isStandardMode? pieces[i][j].getIcon(true) : pieces[i][j].getIcon(false)));
                }

                //highlight border onclick
                if(previouslySelected!=null && pieces[i][j]==previouslySelected){
                    s.setBorder(BorderFactory.createLineBorder(new Color(170, 255, 195),3));
                }else{
                    s.setBorder(null);
                }
                s.revalidate();
                s.repaint();
            }
        }
    }

    //check whether or not game has started
    public boolean hasGameStarted(){
        return true;
    }

    public void setAnnouncementLabel(JLabel label){
        announcementLabel=label;
    }

    



}
