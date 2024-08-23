package pixel.pixels;

import pixel.pixels.datas.Commands;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class mouseWheel extends JFrame{
    private JPanel panel;
    private JButton b;
    private JComboBox<String> change;
    private JSpinner value;
    private JSpinner delay;
    private Commands.MouseWheelCommand element = null;

    public mouseWheel() {
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 500, 210);
        add(panel);
        delay.addChangeListener(e -> {
            if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
        });
        value.addChangeListener(e -> {
            if (Integer.parseInt(value.getValue().toString()) < 1) value.setValue(1);
        });
        b.addActionListener(e -> {
            if (element == null)
                m.popup.function.commands.add(new Commands.MouseWheelCommand(
                        Long.parseLong(delay.getValue().toString()),
                        m.popup.function.commands.size(),
                        Integer.parseInt(value.getValue().toString())
                ));
            else {
                element.count = Integer.parseInt(value.getValue().toString());
                element.delay = Long.parseLong(delay.getValue().toString());
            }
            setVisible(false);
            m.popup.updateList();
        });
    }

    public void setVisible(){
        delay.setValue(5);
        value.setValue(1);
        change.setSelectedIndex(0);
        element = null;
        super.setVisible(true);
    }
    public void setVisible(Commands.MouseWheelCommand cmd){
        this.delay.setValue(cmd.delay);
        change.setSelectedIndex(0);
        if (cmd.count<0) {
            change.setSelectedIndex(1);
            cmd.count*=-1;
        }
        this.value.setValue(cmd.count);
        this.element = cmd;
        super.setVisible(true);
    }

}
