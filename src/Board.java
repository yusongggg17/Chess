import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.sound.sampled.*;
import java.net.URL;

public class Board extends JPanel{
    //Colors:
    private static final Color WHITE_SQUARE=Color.WHITE;
    private static final Color BROWN_SQUARE=new Color(92,64,51);
    private static final Color LIGHT_GREY=new Color (180,178,175);
    private static final Color DARK_GREY=new Color (72,60,50);
    private static final Color BACKGROUND=new Color (170,255,195);


    private Clip moveSound;
    private PlayablePiece[][] pieces=new PlayablePiece[8][8];    //where each piece is curretly at
    private JPanel[][] squares=new JPanel[8][8];    //the 8*8 board

    private boolean CurrentPlayerWhite;

    private PlayablePiece previouslySelected;
    private boolean isGamePaused;
    private boolean isGameOver;

    private boolean isStandardMode=true;
    private boolean showPossibleMoves=true;
    private int moveCount50=0;  //numbers of moves of each side since no pawn move and no capture

    private JLabel  announcementLabel;
    public Board(){
        loadMoveSound();
        //draw the board GUI
        this.setLayout(new GridBagLayout());
        JPanel board =new JPanel(new GridLayout(8,8));
        board.setPreferredSize(new Dimension (400,400));
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JPanel square = new JPanel();
                final int row = i;
                final int col = j;
                //add listener for each small square, when mouse pressed, check if its currently the correct player
                square.addMouseListener(new MouseAdapter() {
                    @Override 
                    public void mousePressed(MouseEvent c){
                        handleClicking(row, col);
                    }
                });
                squares[i][j]=square;
                board.add(square);
            }
        }
        this.add(board);
        this.setBackground(BACKGROUND);
    
        //reset all pieces to correct location
        resetBoard();
    }

    //call each pieces' isMovable function to check if clicked square is an movable option & not place king in check
    public boolean isSquareMovable(int row, int column){
        if(!previouslySelected.isMovable(row, column,pieces)){
            announcementLabel.setText("Illegal move!");
            return false;
        }else if(leavesKingInCheck(previouslySelected, row, column)){
            announcementLabel.setText("Illegal move! Leave king in check!");
            return false;
        }else if(previouslySelected instanceof King && Math.abs(column-previouslySelected.getColumn())==2){ ////Castling check: if previously selected king and cliked on an empty 
                if(isInCheck(previouslySelected.isWhite()) || leavesKingInCheck(previouslySelected, row, (column+previouslySelected.getColumn())/2)){ //king can't castle out of check or through check
                    announcementLabel.setText("Illegal move! Can't castle out of or through check!");
                    return false;
                }
            }
        return true;
    }

    private void handleClicking(int r,int c){
        if(isGamePaused){
            return;
        }
        PlayablePiece currentlyClick =pieces[r][c];
        //clicking own piece
        if(currentlyClick!=null && currentlyClick.isWhite()==CurrentPlayerWhite){
            previouslySelected=currentlyClick;
        }else{
            //ifclicking somewhere else and previously selected
            if(previouslySelected!=null && isSquareMovable(r, c)){
                movePiece(r,c);
            }
            previouslySelected=null;
        }
        drawBoard();
    }

    private void movePiece(int r,int c){
        int oldRow=previouslySelected.getRow();
        int oldColumn=previouslySelected.getColumn();
        boolean isCapture=pieces[r][c]!=null;   //if the slot currently clicking on has an enemy piece or not

        //move the piece
        pieces[r][c]=previouslySelected;
        pieces[oldRow][oldColumn]=null;
        previouslySelected.setPosition(r,c);
        CurrentPlayerWhite=!CurrentPlayerWhite;

        if(previouslySelected instanceof Pawn){
            //promotion
            if(Pawn.isPawnAtEnd(previouslySelected)){
                pieces[r][c]= new Queen (previouslySelected.isWhite(),r,c);
            }else if (c!=oldColumn && !isCapture){  //en passant
                pieces[oldRow][c]=null;
            }
        }

        //castling
        if(previouslySelected instanceof King && Math.abs(c-oldColumn)==2){
            int rookOldCol=(c==6)? 7: 0;
            int rookNewCol=(c==6)? 5: 3;
            pieces[r][rookNewCol]=pieces[r][rookOldCol];
            pieces[r][rookOldCol]=null;
            pieces[r][rookNewCol].setPosition(r, rookNewCol);
        }
        //en passant store
        if(previouslySelected instanceof Pawn && Math.abs(r-oldRow)==2){
            Pawn.lastDoubleStep=(Pawn)previouslySelected;
        }else{
            Pawn.lastDoubleStep=null;
        }

        //set 50move count
        if(previouslySelected instanceof Pawn || isCapture){
            moveCount50=0;  //reset if pawn moved or captured enemy
        }else{
            moveCount50++;
        }
        playMoveSound();
        updateGameStatus();
    }

    public boolean isCurrentPlayerWhite(){
        return CurrentPlayerWhite;
    }

    public boolean isGameOver(){
        return isGameOver;
    }
    private void loadMoveSound(){
        try{
            URL url =Board.class.getResource("/sounds/clicking_sound.wav");
            AudioInputStream audio=AudioSystem.getAudioInputStream(url);
            moveSound=AudioSystem.getClip();
            moveSound.open(audio);
        }catch(Exception e){
            System.out.print("move sound failed: "+e.getMessage());
        }
    }

    private void playMoveSound(){
        if(moveSound!=null){
            if(moveSound.isOpen()){
                moveSound.stop();
                moveSound.setFramePosition(0);
                moveSound.start();
            }
        }
    }

    public void setPauseBoard(boolean freeze){
        isGamePaused=freeze;
    }

    //called by gamemainpage when player clicks a mode button
    public void setIsStandardMode(boolean isStandard){
        isStandardMode=isStandard;
        drawBoard();
    }

    public void setShowPossibleMoves(boolean isShowToggled){
        showPossibleMoves=isShowToggled;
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

        //reset evrything
        CurrentPlayerWhite=true;    //reset it to white player (first)
        isGameOver=false;
        moveCount50=0;
        Pawn.lastDoubleStep=null;
        previouslySelected=null;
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

                //change movable option squares when selecting a piece
                if(showPossibleMoves &&previouslySelected!=null && previouslySelected.isMovable(i,j,pieces) && !leavesKingInCheck(previouslySelected, i, j)){
                    s.setBackground((i + j) % 2 == 0 ?LIGHT_GREY:DARK_GREY);
                }else{
                    s.setBackground((i + j) % 2 == 0 ? WHITE_SQUARE : BROWN_SQUARE);
                }

                //highlight border onclick
                if(previouslySelected!=null && pieces[i][j]==previouslySelected){
                    s.setBorder(BorderFactory.createLineBorder(BACKGROUND,3));
                }else{
                    s.setBorder(null);
                }
                s.revalidate();
                s.repaint();
            }
        }
    }

    //after each move check for checkmate/ stalemate /check 
    private void updateGameStatus(){
        boolean inCheck=isInCheck(CurrentPlayerWhite);
        if(!hasAnyLegalMove(CurrentPlayerWhite)){
            isGameOver=true;
            isGamePaused=true;
            announcementLabel.setText(inCheck?"Checkmate!" + (CurrentPlayerWhite? " Player 2(black) wins!": " Player 1(white) wins!"): "Stalemate! Draw!");
        }else if(isInsufficientMaterial()||moveCount50>=100 ){
            isGameOver=true;
            isGamePaused=true;
            announcementLabel.setText("Draw!"+ (isInsufficientMaterial()? " Insufficient Materials": " 50 moves rule"));
        }else if(inCheck){
            announcementLabel.setText(CurrentPlayerWhite ? "player 1(white) is in check!" : "player 2(black) is in check!");
        }else {
            announcementLabel.setText(CurrentPlayerWhite ? "player 1(white) go!" : "player 2(black) go!");
        }
    }

    //check if the king is in check. change announcement and the next movable option must save king out of check
    public boolean isInCheck(boolean isWhitePlayer){
        int[] king=findKing(isWhitePlayer);
        //if any enemy pieces' movable options overlapps with the king's position, 
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                PlayablePiece p=pieces[i][j];
                    if(p!=null && p.isWhite()!=isWhitePlayer && p.isMovable(king[0],king[1],pieces))
                        return true;
            }
        }
        return false;
    }

    private int[] findKing(boolean white){
        for(int i=0;i<8;i++){
            for(int j =0;j<8;j++){
                    if(pieces[i][j] instanceof King && pieces[i][j].isWhite()==white)
                        return new int[]{i,j};
            }
        }
        return null;
    }

    //check if there's still more legal moves options left for the player
    private boolean hasAnyLegalMove(boolean white){
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                PlayablePiece p=pieces[i][j];
                if(p!=null&& p.isWhite()==white){   
                    for(int[]m:p.movableOption(pieces)){    //for each pair of coordinates in movableOptions
                                                            //if any option doesn't leave king into check, return true
                        //if selected king ,skip if king is in check or going through check
                        if(p instanceof King && Math.abs(m[1]-p.getColumn())==2){
                            if(isInCheck(white) || leavesKingInCheck(p, m[0], (m[1]+p.getColumn())/2)){
                                continue;
                            }
                        }
                        if(!leavesKingInCheck(p,m[0],m[1])) return true;
                    }
                }
            }
        }
        return false;
    }

    //try the move and see if it leads to king in check, then undo the move
    private boolean leavesKingInCheck(PlayablePiece p, int r, int c){
        int oldRow=p.getRow();
        int oldColumn=p.getColumn();
        PlayablePiece destimationPiece=pieces[r][c];    //move to new destination
        pieces[r][c]=p;
        pieces[oldRow][oldColumn]=null; //remove old piece
        boolean inCheck=isInCheck(p.isWhite());
        //undo
        pieces[oldRow][oldColumn]=p;
        pieces[r][c]=destimationPiece;
        return inCheck;
    }


    public void setAnnouncementLabel(JLabel label){
        announcementLabel=label;
    }

    //draw condition insufficient material: K vs K, K+B vs K,K+N vs K
    private boolean isInsufficientMaterial(){
        int materials=0;
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                PlayablePiece p= pieces[i][j];
                if(p instanceof Pawn || p instanceof Rook ||p instanceof Queen){
                    return false;
                }
                if(p instanceof Bishop || p instanceof Knight){
                    materials++;
                }
            }
        }
        return materials<=1;
    }
}
