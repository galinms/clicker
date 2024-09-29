package pixel.pixels;

import com.yellog.KeyListener;
import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.Field;
import pixel.pixels.data.program.field.IntField;
import pixel.pixels.data.program.field.StringField;
import pixel.pixels.data.program.field.fileFields.ImageFileField;
import pixel.pixels.data.program.field.fileFields.TextFileField;

import javax.swing.*;
import java.util.Random;

public class AddField extends JFrame {
	
	private JPanel panel1;
	private JTextField name;
	private JComboBox<String> type;
	private JTextField value;
	private JButton save;
	
	private transient Field element = null;
	
	private boolean isCorrectName = false;
	
	private static final String badSymbols = "1234567890+=!@#$%^&*()-~`<>,./?:;\\\"'[]{} \t|";
	
	public AddField() {
		super("Мастер по переменным");
		setBounds(0, 0, 330, 160);
		add(panel1);
		
		type.addActionListener(e -> {
			switch (type.getSelectedIndex()) {
				case 1 -> value.setText("true");
				case 2, 3, 4 -> value.setText("");
				default -> value.setText("0");
			}
		});
		
		name.addKeyListener(new KeyListener().addKeyReleasedListener(e -> {
			isCorrectName = !name.getText().isEmpty() && !badSymbols.contains(name.getText().split("")[0]);
			if (isCorrectName) for (var field : Main.m.popup.program.fields)
				if (field.name.equals(name.getText())) {
					isCorrectName = false;
					break;
				}
			save.setEnabled(isCorrectName);
			return true;
		}));
		save.addActionListener(e -> {
			Field f = switch (type.getSelectedIndex()) {
				case 0 -> new IntField(name.getText(), Integer.parseInt(value.getText()));
				case 1 -> new BoolField(name.getText(), value.getText().equalsIgnoreCase("true"));
				case 2 -> new StringField(name.getText(), value.getText());
				case 3 -> new TextFileField(name.getText(), value.getText());
				case 4 -> new ImageFileField(name.getText(), value.getText());
				default -> null;
			};
			if (element == null) Main.m.popup.program.fields.add(f);
			else {
				Main.m.popup.program.fields.replaceAll(field -> field == element ? f : field);
			}
			setVisible(false);
			Main.m.popup.fieldEditor.updateList();
		});
	}
	
	private static final Random random = new Random();
	
	@Override
	public void setVisible(boolean b) {
		element = null;
		
		type.setSelectedIndex(0);
		name.setText("newField_" + random.nextInt(1000));
		value.setText("0");
		
		name.setEnabled(true);
		
		super.setVisible(b);
	}
	
	public void setVisible(Field field) {
		this.element = field;
		
		if (field instanceof IntField) type.setSelectedIndex(0);
		else if (field instanceof BoolField) type.setSelectedIndex(1);
		else if (field instanceof StringField) type.setSelectedIndex(2);
		else if (field instanceof TextFileField) type.setSelectedIndex(3);
		else if (field instanceof ImageFileField) type.setSelectedIndex(4);
		
		value.setText(field.getValue().toString());
		name.setText(field.name);
		
		save.setEnabled(true);
		name.setEnabled(false);
		
		super.setVisible(true);
	}
	
}
