package pixel.pixels;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class createNewElement extends JFrame {

    private JPanel panel1;
    private JButton b1;
    private JButton b2;
    private JButton commandButton;

    public createNewElement(){
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 300, 100);
        add(panel1);
        b1.addActionListener(e -> m.popup.mouseElement.setVisible(true));
        b2.addActionListener(e -> m.popup.keyBoard.setVisible());
        commandButton.addActionListener(e -> m.popup.commandElement.setVisible(true));
    }

}
