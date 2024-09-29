package pixel.pixels;

import pixel.pixels.data.commands.custom.FieldCommand;
import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.IntField;
import pixel.pixels.data.program.field.StringField;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class ChangeField extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> fieldName;
	private JButton save;
	private JSpinner delay;
	private JTextField condition;
	private JTextField value;
	
	private transient FieldCommand element = null;
	
	public ChangeField() {
		super("");
		add(panel1);
		setBounds(0, 0, 400, 200);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		fieldName.addActionListener(e -> {
			updateEnabled();
			if (fieldName.getSelectedIndex() != 0) {
				for (var f : Main.m.popup.program.fields) if (f.name.equals(fieldName.getItemAt(fieldName.getSelectedIndex()))) {
					condition.setText("=");
					value.setText(f.getValue().toString());
					break;
				}
			}
		});
		
		save.addActionListener(e -> {
			if (element == null) {
				Main.m.popup.function.commands.add(new FieldCommand(
						fieldName.getItemAt(fieldName.getSelectedIndex()),
						condition.getText(),
						value.getText(),
						Main.m.popup.function.commands.size(),
						Long.parseLong(delay.getValue().toString())
				));
			}
			else {
				element.fieldName = fieldName.getItemAt(fieldName.getSelectedIndex());
				element.condition = condition.getText();
				element.value = value.getText();
				element.delay = Long.parseLong(delay.getValue().toString());
			}
			Main.m.popup.updateList();
			super.setVisible(false);
		});
		
	}
	
	private void updateEnabled() {
		boolean b = fieldName.getSelectedIndex() != 0;
		condition.setEnabled(b);
		value.setEnabled(b);
		save.setEnabled(b);
	}
	
	@Override
	public void setVisible(boolean b) {
		element = null;
		
		List<String> list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields) if (f instanceof IntField || f instanceof BoolField || f instanceof StringField) list.add(f.name);
		fieldName.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		fieldName.setSelectedIndex(0);
		
		condition.setText("");
		value.setText("");
		delay.setValue(5);
		
		updateEnabled();
		
		super.setVisible(b);
	}
	
	public void setVisible(FieldCommand element) {
		this.element = element;
		
		List<String> list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields) if (f instanceof IntField || f instanceof BoolField || f instanceof StringField) list.add(f.name);
		fieldName.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		fieldName.setSelectedIndex(list.indexOf(element.fieldName));
		
		condition.setText(this.element.condition);
		value.setText(this.element.value);
		
		delay.setValue(this.element.delay);
		
		updateEnabled();
		
		super.setVisible(true);
	}
	
}
