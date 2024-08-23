package pixel.pixels;

import com.jgoodies.forms.factories.CC;
import pixel.pixels.datas.Commands;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static pixel.pixels.Main.m;

public class mouseMove extends JFrame {

    private JPanel panel;
    private JButton b;
    private JComboBox<String> click;
    private JSpinner delay;
    private JSpinner speed;
    private JButton addNewElement;
    private JPanel p;
    private Commands.MouseMoveCommand element = null;
    public ArrayList<Commands.MouseMoveCommand.Point> list = new ArrayList<>();
    private final newPoint newpoint = new newPoint();

    public mouseMove() {
        super("Мастер по созданию новых элементов");
        setBounds(0, 0, 600, 400);
        add(panel);
        speed.addChangeListener(e -> {
            if (Double.parseDouble(speed.getValue().toString())>1000) speed.setValue(1000);
        });
        delay.addChangeListener(e -> {
            if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
        });
        speed.addChangeListener(e -> {
            if (Integer.parseInt(speed.getValue().toString()) < 1) speed.setValue(1);
        });
        b.addActionListener(e -> {
            int i = 0;
            if (click.getSelectedIndex()>0) i = 1;
            if (element == null) {
                int place = m.popup.function.commands.size();
                m.popup.function.commands.add(new Commands.MouseMoveCommand(
                        Long.parseLong(delay.getValue().toString()),
                        place,
                        list,
                        Short.parseShort(speed.getValue().toString()),
                        new Commands.MouseClickCommand(
                                0L,
                                0,
                                click.getSelectedIndex()-1,
                                (short) i,
                                0L
                        )
                ));
            } else {
                element.delay = Long.parseLong(delay.getValue().toString());
                element.cords = new ArrayList<>(list);
                element.speed = Short.parseShort(speed.getValue().toString());
                element.mouse = new Commands.MouseClickCommand(
                        0L,
                        0,
                        click.getSelectedIndex()-1,
                        (short) i,
                        0L
                );
            }
            setVisible(false);
            m.popup.updateList();
        });
        addNewElement.addActionListener(e -> newpoint.setVisible());
    }

    public void updateList() {
        for (Component c : p.getComponents()) p.remove(c);
        p.setLayout(new GridLayout(list.size() % 3, 3));
        p.updateUI();
        int i = 0;
        for (Commands.MouseMoveCommand.Point point : list) {
            JLabel l = new JLabel(point.x + " " + point.y);
            JButton b1 = new JButton("Изменить");
            JButton b2 = new JButton("Удалить");
            int finalI = i;
            b1.addActionListener(e -> newpoint.setVisible(point));
            b2.addActionListener(e -> {
                list.remove(finalI);
                updateList();
            });
            JPanel p1 = new JPanel(new com.jgoodies.forms.layout.FormLayout("50dlu, 3dlu, 50dlu", "20dlu, 3dlu, 20dlu"));
            p1.add(l, CC.xywh(1, 1, 3, 1));
            p1.add(b1, CC.xy(1, 3));
            p1.add(b2, CC.xy(3, 3));
            p.add(p1);
            i++;
        }
    }

    public void setVisible() {
        speed.setValue(10);
        delay.setValue(5);
        click.setSelectedIndex(0);
        list=new ArrayList<>();
        element = null;
        updateList();
        super.setVisible(true);
    }

    public void setVisible(Commands.MouseMoveCommand command) {
        this.speed.setValue(command.speed);
        this.delay.setValue(command.delay);
        this.click.setSelectedIndex(command.mouse.button+1);
        this.list = new ArrayList<>(command.cords);
        this.element = command;
        updateList();
        super.setVisible(true);
    }
}
