import javax.swing.*;
import java.awt.*;

public class FrameBorder extends JPanel {
    private final Image border;

    //for timer and mode frame border
    public FrameBorder(){
        //default settings
        border = new ImageIcon(FrameBorder.class.getResource("/images/timer_frame.png")).getImage();
        setOpaque(false);
        setPreferredSize(new Dimension(240, 240));
        setLayout(new GridLayout(4, 1));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
    }

    //called when frame changes
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(border, 0, 0, getWidth(), getHeight(), this);
    }
}