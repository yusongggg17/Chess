import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;
public class GameMainPage extends JPanel{
    JPanel northPane=new JPanel();
    JPanel westPane=new JPanel();
    JPanel eastPane=new JPanel();
    JLabel announcementLabel=new JLabel("Lets Play Chess!");
    JButton startButton=new JButton("Start new Game");
    JButton pauseButton=new JButton("Pause Game");
    boolean isPaused=false;
    boolean isInGame=false;
    Board board= new Board();

    int player1Time=0;
    int player2Time=0;
    JLabel player1Timer=new JLabel();
    JLabel player2Timer=new JLabel();
    Timer timer= new Timer(1000,new ActionListener() {
        public void actionPerformed(ActionEvent e){
            if(!isPaused && isInGame){
                if(board.isCurrentPlayerWhite){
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
        northPane.add(announcementLabel);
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
                if(isInGame){
                    announcementLabel.setText(!isPaused? "Game Paused! Click again pause button to unpause!": "Game resumed");
                    isPaused = !isPaused;
                    board.setPauseBoard(isPaused? true : false);
                }
            }
        });

        northPane.add(startButton);
        northPane.add(pauseButton);
        northPane.setBackground(new Color(170, 255, 195));
        this.add(northPane,BorderLayout.NORTH);
        this.setBackground(new Color(170, 255, 195));

        //West Panel : timer
        player1Timer.setText("0:00");
        player1Timer.setForeground(Color.WHITE);
        player1Timer.setFont(player1Timer.getFont().deriveFont(16f));
        
        player2Timer.setText("0:00");
        player2Timer.setForeground(Color.WHITE);
        player2Timer.setFont(player2Timer.getFont().deriveFont(16f));

        FramePanel timerBox = new FramePanel();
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
        westPane.setBackground(new Color(170, 255, 195));
        westPane.setPreferredSize(new Dimension (300,400));
        this.add(westPane,BorderLayout.WEST);

        //East Panel : mode selection
        eastPane.setBackground(new Color(170, 255, 195));
        eastPane.setPreferredSize(new Dimension (300,400));
        FramePanel modeBox = new FramePanel();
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

    }
    public static void main(String[] args){
        //setup jframe
        JFrame frame=new JFrame("Chess Game");
        frame.setContentPane(new GameMainPage());
        frame.setSize(1200,650);
        frame.setVisible(true);
    }

}
