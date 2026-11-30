//package Chess.src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class GameMainPage extends JPanel{
    JPanel northPane=new JPanel();
    JLabel announcementLabel=new JLabel("Lets Play Chess!");
    JButton startButton=new JButton("Start new Game");
    JButton restartButton=new JButton("Restart Game");
    Board board= new Board();

    public GameMainPage(){
        this.setLayout(new BorderLayout());

        //center Panel
        this.add(board,BorderLayout.CENTER);
        
        //North Panel
        northPane.add(announcementLabel);
        startButton.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                announcementLabel.setText("Game started!");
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
