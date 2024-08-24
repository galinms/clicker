package pixel.pixels;

import pixel.pixels.data.commands.mouse.ClickCommand;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class MouseClick extends JFrame {
	
	private JPanel panel;
	private JComboBox<String> click;
	private JButton b;
	private JSpinner delay;
	private JSpinner timer;
	
	public ClickCommand element = null;
	
	public MouseClick() {
		super("Мастер по созданию новых элементов");
		setBounds(0, 0, 400, 200);
		add(panel);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		((SpinnerNumberModel) timer.getModel()).setMinimum(1);
		b.addActionListener(e -> {
			if (element == null) {
				m.popup.function.commands.add(new ClickCommand(click.getSelectedIndex(), ClickCommand.Mode.click, Long.parseLong(timer.getValue().toString()), m.popup.function.commands.size(), Long.parseLong(delay.getValue().toString())));
			}
			else {
				element.delay = Long.parseLong(delay.getValue().toString());
				element.mode = ClickCommand.Mode.click;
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
	
	public void setVisible(ClickCommand cmd) {
		this.timer.setValue(cmd.clickDelay);
		this.delay.setValue(cmd.delay);
		click.setSelectedIndex(cmd.button);
		element = cmd;
		super.setVisible(true);
	}
	
}
