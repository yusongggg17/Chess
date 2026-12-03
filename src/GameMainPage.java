import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import javax.sound.sampled.*;
public class GameMainPage extends JPanel{
    private static final Color BACKGROUND=new Color (170,255,195);
    private Clip bgmusic;
    private JPanel northPane=new JPanel();
    private JPanel north1= new JPanel();
    private JPanel north2= new JPanel();
    private JPanel westPane=new JPanel();
    private JPanel eastPane=new JPanel();
    private JLabel announcementLabel=new JLabel("Let's Play Chess!");
    private JButton startButton=new JButton("Start new Game");
    private JButton pauseButton=new JButton("Pause Game");
    private JButton drawButton=new JButton("Draw!");
    private JToggleButton muteMusicButton=new JToggleButton("Mute Background Music");
    private JToggleButton showPiecesRules=new JToggleButton("Show Movable Options");
    private boolean isPaused=false;
    private boolean isInGame=false;
    private Board board= new Board();

    private int player1Time=0;
    private int player2Time=0;
    private JLabel player1Timer=new JLabel();
    private JLabel player2Timer=new JLabel();
    private Timer timer= new Timer(1000,new ActionListener() {
        public void actionPerformed(ActionEvent e){
            if(!isPaused && isInGame && !board.isGameOver()){
                if(board.isCurrentPlayerWhite()){
                    player1Time++;
                    player1Timer.setText(String.format("%d:%02d", player1Time / 60, player1Time % 60));
                }else{
                    player2Time++;
                    player2Timer.setText(String.format("%d:%02d", player2Time / 60, player2Time % 60));
                }
            }
        }
    });

    public GameMainPage(){
        BorderLayout layout=new BorderLayout();
        this.setLayout(layout);

        //center Panel: chess board
        board.setAnnouncementLabel(announcementLabel);
        this.add(board,BorderLayout.CENTER);
        board.setPauseBoard(true);
        
        //North Panel : announcment and buttons
        north1.setLayout(new FlowLayout());
        north2.setLayout(new FlowLayout());

        announcementLabel.setFont(new Font("Serif", Font.BOLD,18));;
        north1.add(announcementLabel);
        startButton.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                announcementLabel.setText("Game started! Player 1(white) please go!");
                player1Time=0;
                player1Timer.setText("0:00");
                player2Time=0;
                player2Timer.setText("0:00");
                isPaused=false;
                isInGame=true;
                board.setPauseBoard(false);
                board.resetBoard();
            }
        });
        pauseButton.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                //make it so that nobody can move (maybe freeze board?)
                if(isInGame&&!board.isGameOver()){
                    announcementLabel.setText(!isPaused? "Game Paused! Click again pause button to unpause!": "Game resumed");
                    isPaused = !isPaused;
                    board.setPauseBoard(isPaused? true : false);
                }
            }
        });
        showPiecesRules.setSelected(true);
        showPiecesRules.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                board.setShowPossibleMoves(showPiecesRules.isSelected());
            }
        });

        drawButton.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                player1Time=0;
                player1Timer.setText("0:00");
                player2Time=0;
                player2Timer.setText("0:00");
                isPaused=true;
                isInGame=false;
                board.setPauseBoard(true);
                board.resetBoard();
                announcementLabel.setText("Lets Draw! New Round?");
            }
        });

        muteMusicButton.setSelected(false);
        muteMusicButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                if(muteMusicButton.isSelected())
                     stopBackgroundMusic();
                else
                    startBackgroundMusic();
            }
        });
        north1.add(startButton);
        north1.add(pauseButton);
        north2.add(showPiecesRules);
        north2.add(drawButton);
        north2.add(muteMusicButton);
        northPane.setLayout(new BoxLayout(northPane,BoxLayout.PAGE_AXIS));
        northPane.add(north1);
        northPane.add(north2);
        north1.setBackground(BACKGROUND);
        north2.setBackground(BACKGROUND);
        northPane.setBackground(BACKGROUND);
        this.add(northPane,BorderLayout.NORTH);
        this.setBackground(BACKGROUND);

        //West Panel : timer
        player1Timer.setText("0:00");
        player1Timer.setForeground(Color.WHITE);
        player1Timer.setFont(player1Timer.getFont().deriveFont(16f));
        
        player2Timer.setText("0:00");
        player2Timer.setForeground(Color.WHITE);
        player2Timer.setFont(player2Timer.getFont().deriveFont(16f));

        FrameBorder timerBox = new FrameBorder();
        timerBox.setLayout(new GridLayout(0, 1));
        timerBox.setPreferredSize(new Dimension(320, 180));

        JLabel timerTitle= new JLabel("Timer");
        timerTitle.setForeground(Color.WHITE);
        timerTitle.setFont(timerTitle.getFont().deriveFont(24f));
        timerTitle.setHorizontalAlignment(SwingConstants.CENTER);
        timerTitle.setVerticalAlignment(SwingConstants.TOP);
        timerBox.add(timerTitle);

        JLabel p1Title = new JLabel("Player 1(white) used time: ");
        p1Title.setForeground(Color.WHITE);
        timerBox.add(p1Title);
        timerBox.add(player1Timer);
        JLabel p2Title = new JLabel("Player 2(black) used time: ");
        p2Title.setForeground(Color.WHITE);
        timerBox.add(p2Title);
        timerBox.add(player2Timer);

        westPane.add(timerBox);
        timer.restart();
        westPane.setBackground(BACKGROUND);
        westPane.setPreferredSize(new Dimension (340,400));
        this.add(westPane,BorderLayout.WEST);

        //East Panel : mode selection
        eastPane.setBackground(BACKGROUND);
        eastPane.setPreferredSize(new Dimension (300,400));
        FrameBorder modeBox = new FrameBorder();
        modeBox.setLayout(new GridLayout(3, 1));
        modeBox.setPreferredSize(new Dimension(180, 320));
        JLabel modeTitle = new JLabel("Mode");
        modeTitle.setForeground(Color.WHITE);
        modeTitle.setFont(modeTitle.getFont().deriveFont(24f));
        modeTitle.setHorizontalAlignment(SwingConstants.CENTER);

        JButton standardMode = new JButton("Standard Mode");
        standardMode.addActionListener(new ActionListener() {   // when click on standard mode, set isStandardMode to true
            public void actionPerformed(ActionEvent e){
                board.setIsStandardMode(true);
            }
        });
        JButton mysteryMode = new JButton("Mystery Mode");
        mysteryMode.addActionListener(new ActionListener() {   // when click on myster mode, set isStandardMode to Fakse
            public void actionPerformed(ActionEvent e){
                board.setIsStandardMode(false);
            }
        });
        modeBox.setBorder(BorderFactory.createEmptyBorder(24, 24, 45, 24));
        modeBox.add(modeTitle);
        modeBox.add(standardMode);
        modeBox.add(mysteryMode);
        eastPane.add(modeBox);
        
        this.add(eastPane,BorderLayout.EAST);
        startBackgroundMusic();

    }

    private void startBackgroundMusic(){
        try{
            URL url =GameMainPage.class.getResource("/sounds/bg_music.wav");
            AudioInputStream audio=AudioSystem.getAudioInputStream(url);
            bgmusic=AudioSystem.getClip();
            bgmusic.open(audio);
            bgmusic.loop(Clip.LOOP_CONTINUOUSLY);
        }catch(Exception e){
            System.out.print("Bg music failed: "+e.getMessage());
        }
    }

    private void stopBackgroundMusic(){
        if(bgmusic!=null){
            if (bgmusic.isOpen()){
                bgmusic.close();
            }
        }
    }
    public static void main(String[] args){
        //setup jframe
        JFrame frame=new JFrame("Chess Game");
        frame.setContentPane(new GameMainPage());
        frame.setSize(1200,650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}
