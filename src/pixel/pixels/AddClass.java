package pixel.pixels;

import com.yellog.KeyListener;
import pixel.pixels.data.program.MyClass;

import javax.swing.*;
import java.util.ArrayList;

public class AddClass extends JFrame {
	
	private JPanel panel1;
	private JCheckBox thread;
	private JButton save;
	private JTextField name;
	
	private MyClass element = null;
	
	private static final String badSymbols = "1234567890+=!@#$%^&*()-~`<>,./?:;\\\"'[]{} \t|";
	
	public AddClass() {
		super("Мастер по классам");
		setBounds(0, 0, 300, 200);
		add(panel1);
		name.addKeyListener(new KeyListener().addKeyReleasedListener(e -> {
			boolean b = !name.getText().isEmpty() && !badSymbols.contains(name.getText().split("")[0]);
			if (b) for (MyClass clazz : Main.m.popup.program.classes)
				if (clazz.name.equals(name.getText())) {
					b = false;
					break;
				}
			save.setEnabled(b);
			return true;
		}));
		save.addActionListener(e -> {
			if (element == null) {
				MyClass clazz = new MyClass(name.getText(), thread.isSelected());
				clazz.breakForCommands = new ArrayList<>();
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
	
	public void setVisible(MyClass element) {
		thread.setSelected(element.thread);
		name.setText(element.name);
		name.setEnabled(false);
		save.setEnabled(true);
		this.element = element;
		super.setVisible(true);
	}
	
}
