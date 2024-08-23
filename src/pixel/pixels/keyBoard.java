package pixel.pixels;

import pixel.pixels.datas.Commands;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class keyBoard extends JFrame{
    private JPanel panel;
    private JTextArea text;
    private JComboBox<String> serviceCommand;
    private JComboBox<String> serviceCommand2;
    private JButton doneButton;
    private JSpinner delay;
    private Commands.TextCommand element = null;

    keyBoard() {
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 600, 400);
        add(panel);
        delay.setValue(5);
        delay.addChangeListener(e -> {
            if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
        });
        for (String s : Popup.serviceCommands) serviceCommand.addItem(s);

        serviceCommand.addActionListener(e -> text.append("~~~" + Popup.serviceCommands[serviceCommand.getSelectedIndex()] + "~~" + serviceCommand2.getSelectedIndex() + "~~~"));

        doneButton.addActionListener(e -> {
            if (element == null)
                m.popup.function.commands.add(new Commands.TextCommand(
                        Long.parseLong(delay.getValue().toString()),
                        m.popup.function.commands.size(),
                        text.getText()
                ));
            else {
                element.delay = Long.parseLong(delay.getValue().toString());
                element.text = text.getText();
            }
            setVisible(false);
            m.popup.updateList();
        });

    }

    public void setVisible() {
        delay.setValue(5);
        text.setText("");
        element = null;
        super.setVisible(true);
    }
    public void setVisible(Commands.TextCommand cmd) {
        this.element = cmd;
        this.delay.setValue(cmd.delay);
        this.text.setText(cmd.text);
        super.setVisible(true);
    }
}
