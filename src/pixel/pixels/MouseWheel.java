package pixel.pixels;

import pixel.pixels.data.commands.mouse.WheelCommand;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class MouseWheel extends JFrame {
	
	private JPanel panel;
	private JButton b;
	private JTextField value;
	private JSpinner delay;
	private transient WheelCommand element = null;
	
	public MouseWheel() {
		super("Мастер по созданию новых элементов");
		setBounds(0, 0, 500, 210);
		add(panel);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		b.addActionListener(e -> {
			if (element == null)
				m.popup.function.commands.add(new WheelCommand(value.getText(), m.popup.function.commands.size(), Long.parseLong(delay.getValue().toString())));
			else {
				element.wheelCount = value.getText();
				element.delay = Long.parseLong(delay.getValue().toString());
			}
			setVisible(false);
			m.popup.updateList();
		});
	}
	
	public void setVisible() {
		delay.setValue(5);
		value.setText("1");
		element = null;
		super.setVisible(true);
	}
	
	public void setVisible(WheelCommand cmd) {
		this.delay.setValue(cmd.delay);
		this.value.setText(cmd.wheelCount);
		this.element = cmd;
		super.setVisible(true);
	}
	
}
