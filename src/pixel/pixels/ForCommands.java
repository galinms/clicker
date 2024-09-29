package pixel.pixels;

import pixel.pixels.data.commands.custom.BreakForCommand;

import javax.swing.*;

import static pixel.pixels.Main.m;

public class ForCommands extends JFrame {
	
	private JButton button1;
	private JPanel panel1;
	private JButton button2;
	private JButton button3;
	
	public ForCommands() {
		super("Мастер по циклам");
		add(panel1);
		
		setBounds(0, 0, 400, 100);
		
		button1.addActionListener(e -> {
			m.popup.forElement.setVisible(true);
			setVisible(false);
		});
		
		button2.addActionListener(e -> {
			m.popup.function.commands.add(new BreakForCommand(false, m.popup.function.commands.size(), 5));
			m.popup.updateList();
			super.setVisible(false);
		});
		button3.addActionListener(e -> {
			m.popup.function.commands.add(new BreakForCommand(true, m.popup.function.commands.size(), 5));
			m.popup.updateList();
			super.setVisible(false);
		});
		
	}
	
}
