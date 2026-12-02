import javax.swing.*;
import java.awt.*;

//a panel that draws the pixel-art frame image as its background
public class FramePanel extends JPanel {
    private final Image frame;

    public FramePanel(){
        frame = new ImageIcon(FramePanel.class.getResource("/images/timer_frame.png")).getImage();
        setOpaque(false);
        setPreferredSize(new Dimension(240, 240));
        setLayout(new GridLayout(4, 1));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.drawImage(frame, 0, 0, getWidth(), getHeight(), this);
    }
}