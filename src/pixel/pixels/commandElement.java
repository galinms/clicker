package pixel.pixels;

import javax.swing.*;

public class commandElement extends JFrame {

    private JPanel p;
    private JButton fieldButton;
    private JButton ifButton;
    private JButton forButton;

    public commandElement() {
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 300, 100);
        add(p);
        
        fieldButton.addActionListener(e -> {
            Main.m.popup.changeField.setVisible(true);
            super.setVisible(false);
        });
        ifButton.addActionListener(e -> {
            Main.m.popup.ifElement.setVisible(true);
            super.setVisible(false);
        });
        forButton.addActionListener(e -> {
            Main.m.popup.forElement.setVisible(true);
            super.setVisible(false);
        });
    }

}
