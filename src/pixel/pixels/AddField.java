package pixel.pixels;

import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.Field;
import pixel.pixels.data.program.field.IntField;

import javax.swing.*;

public class AddField extends JFrame {
	
	private JPanel panel1;
	private JTextField name;
	private JComboBox<String> type;
	private JSpinner value;
	private JButton save;
	private JComboBox<String> value1;
	
	private Field element = null;
	
	private boolean isCorrectName = false;
	
	private static final String badSymbols = "1234567890+=!@#$%^&*()-~`<>,./?:;\\\"'[]{} \t|";
	
	public AddField() {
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
		name.addKeyListener(new KeyListener().addKeyReleasedListener(e -> {
			isCorrectName = !name.getText().isEmpty() && !badSymbols.contains(name.getText().split("")[0]);
			if (isCorrectName) for (var field : Main.m.popup.program.fields) if (field.name.equals(name.getText())) {
				isCorrectName = false;
				break;
			}
			save.setEnabled(isCorrectName);
			return true;
		}));
		save.addActionListener(e -> {
			Field f;
			if (type.getSelectedIndex()==0) f = new IntField(name.getText(), (Integer) value.getValue());
			else f = new BoolField(name.getText(), value1.getSelectedIndex() == 0);
			if (element == null) Main.m.popup.program.fields.add(f);
			else {
				Main.m.popup.program.fields.replaceAll(field -> field == element ? f : field);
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
	
	public void setVisible(Field field) {
		type.setSelectedIndex(field instanceof IntField ? 0 : 1);
		if (field instanceof IntField f1) value.setValue(f1.value);
		else if (field instanceof BoolField f1) value1.setSelectedIndex(f1.value ? 0 : 1);
		name.setText(field.name);
		this.element = field;
		save.setEnabled(true);
		name.setEnabled(false);
		super.setVisible(true);
	}
	
}
