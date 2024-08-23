package pixel.pixels;

import pixel.pixels.datas.Program;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class AddClass extends JFrame {
	
	private JPanel panel1;
	private JCheckBox thread;
	private JButton save;
	private JTextField name;
	
	private Program.MyClass element = null;
	
	public AddClass() {
		super("Мастер по классам");
		setBounds(0, 0, 300, 200);
		add(panel1);
		name.addKeyListener(new KeyListener() {
			@Override
			public void keyTyped(KeyEvent e) {
			}
			
			@Override
			public void keyPressed(KeyEvent e) {
			
			}
			
			private static final String badSymbols = "1234567890+=!@#$%^&*()-~`<>,./?:;\\\"'[]{} 	|";
			
			@Override
			public void keyReleased(KeyEvent e) {
				boolean b = !name.getText().isEmpty() && !badSymbols.contains(name.getText().split("")[0]);
				if (b) for (Program.MyClass clazz : Main.m.popup.program.classes) if (clazz.name.equals(name.getText())) {
					b = false;
					break;
				}
				save.setEnabled(b);
			}
		});
		save.addActionListener(e -> {
			if (element == null) {
				Program.MyClass clazz = new Program.MyClass();
				clazz.thread = thread.isSelected();
				clazz.name = name.getText();
				clazz.other = new ArrayList<>();
				clazz.commands = new ArrayList<>();
				clazz.textCommands = new ArrayList<>();
				clazz.fieldCommands = new ArrayList<>();
				clazz.forCommands = new ArrayList<>();
				clazz.ifCommands = new ArrayList<>();
				clazz.mouseMoveCommands = new ArrayList<>();
				clazz.mouseClickCommands = new ArrayList<>();
				clazz.mouseWheelCommands = new ArrayList<>();
				Main.m.popup.program.classes.add(clazz);
			}
			else {
				element.thread = thread.isSelected();
			}
			super.setVisible(false);
			Main.m.popup.updateList2();
			Main.m.popup.classEditor.updateList();
		});
	}
	
	@Override
	public void setVisible(boolean b) {
		thread.setSelected(false);
		name.setText("");
		name.setEnabled(true);
		save.setEnabled(false);
		this.element = null;
		super.setVisible(b);
	}
	
	public void setVisible(Program.MyClass element) {
		thread.setSelected(element.thread);
		name.setText(element.name);
		name.setEnabled(false);
		save.setEnabled(true);
		this.element = element;
		super.setVisible(true);
	}
	
}
