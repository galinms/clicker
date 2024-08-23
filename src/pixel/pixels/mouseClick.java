package pixel.pixels;

import pixel.pixels.datas.Commands;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class mouseClick extends JFrame {

    private JPanel panel;
    private JComboBox<String> click;
    private JButton b;
    private JSpinner delay;
    private JSpinner timer;

    public Commands.MouseClickCommand element = null;

    public mouseClick() {
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 400, 200);
        add(panel);
        delay.addChangeListener(e -> {
            if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
        });
        timer.addChangeListener(e -> {
            if (Integer.parseInt(timer.getValue().toString()) < 1) timer.setValue(1);
        });
        b.addActionListener(e -> {
            if (element == null) {
                m.popup.function.commands.add(new Commands.MouseClickCommand(
                        Long.parseLong(delay.getValue().toString()),
                        m.popup.function.commands.size(),
                        click.getSelectedIndex(),
                        (short) 0,
                        Long.parseLong(timer.getValue().toString())
                ));
            } else {
                element.delay = Long.parseLong(delay.getValue().toString());
                element.mode = 0;
                element.button = click.getSelectedIndex();
                element.clickDelay = Long.parseLong(timer.getValue().toString());
            }
            setVisible(false);
            m.popup.updateList();
        });
    }

    public void setVisible() {
        timer.setValue(5);
        delay.setValue(5);
        super.setVisible(true);
    }

    public void setVisible(Commands.MouseClickCommand cmd) {
        this.timer.setValue(cmd.clickDelay);
        this.delay.setValue(cmd.delay);
        click.setSelectedIndex(cmd.button);
        element = cmd;
        super.setVisible(true);
    }
}
