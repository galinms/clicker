package pixel.pixels;

import com.yellog.vector.vector2.Vector2S;
import pixel.pixels.data.commands.mouse.Point;

import javax.swing.*;
import java.awt.*;

import static pixel.pixels.Main.m;

public class NewPoint extends JDialog {
	
	private JPanel contentPane;
	private JButton b1;
	private JButton b2;
	private JTextField x;
	private JTextField y;
	private JButton b3;
	private JSpinner delay;
	
	Point element;
	
	public NewPoint() {
		setContentPane(contentPane);
		setBounds(0, 0, 280, 180);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		b1.addActionListener(e -> onOK());
		b2.addActionListener(e -> dispose());
		b3.addActionListener(e -> {
			try {
				Thread.sleep(3000);
			} catch (Exception ignored) {
			}
			x.setText(String.valueOf(MouseInfo.getPointerInfo().getLocation().x));
			y.setText(String.valueOf(MouseInfo.getPointerInfo().getLocation().y));
		});
	}
	
	private void onOK() {
		if (element == null)
			m.popup.mouseMove.list.add(new Point(new Vector2S(x.getText(), y.getText()), Long.parseLong(delay.getValue().toString())));
		else {
			element.cords.setX(x.getText());
			element.cords.setY(y.getText());
			element.delay = Long.parseLong(delay.getValue().toString());
		}
		m.popup.mouseMove.updateList();
		dispose();
	}
	
	public void setVisible() {
		x.setText("0");
		y.setText("0");
		delay.setValue(10);
		element = null;
		super.setVisible(true);
	}
	
	public void setVisible(Point p) {
		this.x.setText(p.cords.getX());
		this.y.setText(p.cords.getY());
		this.delay.setValue(p.delay);
		this.element = p;
		super.setVisible(true);
	}
	
}
