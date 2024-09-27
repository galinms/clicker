package pixel.pixels;

import pixel.pixels.data.commands.TextCommand;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class KeyBoard extends JFrame {
	
	private JPanel panel;
	private JTextArea text;
	private JComboBox<String> serviceCommand;
	private JComboBox<String> serviceCommand2;
	private JButton doneButton;
	private JSpinner delay;
	private TextCommand element = null;
	
	private static final String[] serviceCommands = {"enter", "ctrl", "shift", "alt", "tab", "caps", "backspace", "esc", "f1", "f2", "f3", "f4", "f5", "f6", "f7", "f8", "f9", "f10", "f11", "f12", "insert", "print screen", "home", "scroll lock", "page up", "pause", "delete", "end", "page down", "left", "down", "right", "up"};
	
	KeyBoard() {
		super("Мастер по созданию новых элементов");
		setBounds(0, 0, 600, 400);
		add(panel);
		delay.setValue(5);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		for (String s : serviceCommands) serviceCommand.addItem(s);
		
		serviceCommand.addActionListener(e -> text.append("~~~" + serviceCommands[serviceCommand.getSelectedIndex()] + "~~" + serviceCommand2.getSelectedIndex() + "~~~"));
		
		doneButton.addActionListener(e -> {
			if (element == null)
				m.popup.function.commands.add(new TextCommand(text.getText(), m.popup.function.commands.size(), Long.parseLong(delay.getValue().toString())));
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
	
	public void setVisible(TextCommand cmd) {
		this.element = cmd;
		this.delay.setValue(cmd.delay);
		this.text.setText(cmd.text);
		super.setVisible(true);
	}
	
}
