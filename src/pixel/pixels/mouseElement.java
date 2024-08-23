package pixel.pixels;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class mouseElement extends JFrame {
    private JPanel panel;
    private JButton b1;
    private JButton b2;
    private JButton b3;

    public mouseElement() {
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 400, 100);
        add(panel);
        b1.addActionListener(e -> {
            m.popup.mouseMove.setVisible();
            setVisible(false);
        });
        b2.addActionListener(e -> {
            m.popup.mouseClick.setVisible();
            setVisible(false);
        });
        b3.addActionListener(e -> {
            m.popup.mouseWheel.setVisible();
            setVisible(false);
        });
    }
}
