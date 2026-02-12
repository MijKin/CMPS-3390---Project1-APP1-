import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;


public class HelloWorldWindow {
    public JPanel panel1;
    private JButton OkButton;
    private JLabel imageLabel;
    private JLabel HelloWorld;

    public HelloWorldWindow() {
        OkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(panel1);
                frame.dispose();
            }
        });
        }
    }