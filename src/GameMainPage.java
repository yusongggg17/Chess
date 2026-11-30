//package Chess.src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class GameMainPage extends JPanel{
    JPanel northPane=new JPanel();
    JLabel announcementLabel=new JLabel("Lets Play Chess!");
    JButton startButton=new JButton("Start new Game");
    JButton restartButton=new JButton("Restart Game");
    Board board= new Board();

    public GameMainPage(){
        BorderLayout layout=new BorderLayout();
        this.setLayout(layout);

        //center Panel
        board.setAnnouncementLabel(announcementLabel);
        this.add(board,BorderLayout.CENTER);
        
        //North Panel
        northPane.add(announcementLabel);
        startButton.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                announcementLabel.setText("Game started! Player 1(white) please go!");
                board.resetBoard();
            }
        });
        northPane.add(startButton);
        northPane.add(restartButton);
        northPane.setBackground(new Color(199, 255, 219));
        this.add(northPane,BorderLayout.NORTH);
        this.setBackground(new Color(199, 255, 219));
    }
    public static void main(String[] args){
        //setup jframe
        JFrame frame=new JFrame("Chess Game");
        frame.setContentPane(new GameMainPage());
        frame.setSize(500,500);
        frame.setVisible(true);
    }

}
