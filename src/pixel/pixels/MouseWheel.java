package pixel.pixels;

import pixel.pixels.data.commands.mouse.WheelCommand;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class MouseWheel extends JFrame {
	
	private JPanel panel;
	private JButton b;
	private JComboBox<String> change;
	private JSpinner value;
	private JSpinner delay;
	private WheelCommand element = null;
	
	public MouseWheel() {
		super("Мастер по созданию новых элементов");
		setBounds(0, 0, 500, 210);
		add(panel);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		((SpinnerNumberModel) value.getModel()).setMinimum(1);
		b.addActionListener(e -> {
			if (element == null)
				m.popup.function.commands.add(new WheelCommand(Integer.parseInt(value.getValue().toString()), m.popup.function.commands.size(), Long.parseLong(delay.getValue().toString())));
			else {
				element.wheelCount = Integer.parseInt(value.getValue().toString());
				element.delay = Long.parseLong(delay.getValue().toString());
			}
			setVisible(false);
			m.popup.updateList();
		});
	}
	
	public void setVisible() {
		delay.setValue(5);
		value.setValue(1);
		change.setSelectedIndex(0);
		element = null;
		super.setVisible(true);
	}
	
	public void setVisible(WheelCommand cmd) {
		this.delay.setValue(cmd.delay);
		change.setSelectedIndex(0);
		if (cmd.wheelCount < 0) {
			change.setSelectedIndex(1);
			cmd.wheelCount *= -1;
		}
		this.value.setValue(cmd.wheelCount);
		this.element = cmd;
		super.setVisible(true);
	}
	
}
