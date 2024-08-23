package pixel.pixels;

import pixel.pixels.datas.Commands;

import javax.swing.*;
import java.awt.*;

import static pixel.pixels.Main.m;

public class newPoint extends JDialog {
    private JPanel contentPane;
    private JButton b1;
    private JButton b2;
    private JSpinner x;
    private JSpinner y;
    private JButton b3;
    private JSpinner delay;

    Commands.MouseMoveCommand.Point element;

    public newPoint() {
        setContentPane(contentPane);
        setBounds(0, 0, 280, 180);
        delay.addChangeListener(e -> {
            if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
        });
        x.addChangeListener(e -> {
            if (Integer.parseInt(x.getValue().toString()) < 0) x.setValue(0);
        });
        y.addChangeListener(e -> {
            if (Integer.parseInt(y.getValue().toString()) < 0) y.setValue(0);
        });
        b1.addActionListener(e -> onOK());
        b2.addActionListener(e -> dispose());
        b3.addActionListener(e -> {
            try {Thread.sleep(3000);} catch (Exception ignored) {}
            x.setValue(MouseInfo.getPointerInfo().getLocation().x);
            y.setValue(MouseInfo.getPointerInfo().getLocation().y);
        });
    }

    private void onOK() {
        if (element == null)
            m.popup.mouseMove.list.add(new Commands.MouseMoveCommand.Point(
                    Integer.parseInt(x.getValue().toString()),
                    Integer.parseInt(y.getValue().toString()),
                    Long.parseLong(delay.getValue().toString())
                    ));
//        else m.popup.mouseMove.list.set(
//                element, x.getValue().toString() + " " + y.getValue().toString() + " " + delay.getValue().toString()
//        );
        else {
            element.x = Integer.parseInt(x.getValue().toString());
            element.y = Integer.parseInt(y.getValue().toString());
            element.delay = Long.parseLong(delay.getValue().toString());
        }
        m.popup.mouseMove.updateList();
        dispose();
    }

    public void setVisible() {
        x.setValue(0);
        y.setValue(0);
        delay.setValue(10);
        element = null;
        super.setVisible(true);
    }

    public void setVisible(Commands.MouseMoveCommand.Point p) {
        this.x.setValue(p.x);
        this.y.setValue(p.y);
        this.delay.setValue(p.delay);
        this.element=p;
        super.setVisible(true);
    }
}
