package pixel.pixels;

import pixel.pixels.datas.Program;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class addField extends JFrame {
	
	private JPanel panel1;
	private JTextField name;
	private JComboBox<String> type;
	private JSpinner value;
	private JButton save;
	private JComboBox<String> value1;
	
	private Program.Field element = null;
	
	private boolean isCorrectName = false;
	
	public addField() {
		super("Мастер по переменным");
		setBounds(0, 0, 330, 160);
		add(panel1);
		
		type.addActionListener(e -> {
			if (type.getSelectedIndex() == 0 && !value.isVisible()) {
				value1.setVisible(false);
				value.setVisible(true);
			}
			else if (type.getSelectedIndex() == 1 && !value1.isVisible()) {
				value.setVisible(false);
				value1.setVisible(true);
			}
		});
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
				isCorrectName = !name.getText().isEmpty() && !badSymbols.contains(name.getText().split("")[0]);
				if (isCorrectName) for (Program.Field field : Main.m.popup.program.fields) if (field.name.equals(name.getText())) {
					isCorrectName = false;
					break;
				}
				save.setEnabled(isCorrectName);
			}
		});
		save.addActionListener(e -> {
			if (element == null) {
				Main.m.popup.program.fields.add(new Program.Field(name.getText(), (Integer) value.getValue(), value1.getSelectedIndex() == 0, type.getSelectedIndex() == 0));
			}
			else {
				element.intValue = (int) value.getValue();
				element.boolValue = value1.getSelectedIndex()==0;
				element.isNum = type.getSelectedIndex()==0;
			}
			setVisible(false);
			Main.m.popup.fieldEditor.updateList();
		});
	}
	
	@Override
	public void setVisible(boolean b) {
		name.setText("");
		value.setValue(0);
		value1.setSelectedIndex(0);
		type.setSelectedIndex(0);
		element = null;
		name.setEnabled(true);
		save.setEnabled(false);
		isCorrectName = false;
		super.setVisible(b);
	}
	
	public void setVisible(Program.Field field) {
		type.setSelectedIndex(field.isNum ? 0 : 1);
		value.setValue(field.intValue);
		value1.setSelectedIndex(field.boolValue ? 0 : 1);
		name.setText(field.name);
		this.element = field;
		save.setEnabled(true);
		name.setEnabled(false);
		super.setVisible(true);
	}
	
}
