package pixel.pixels;

import pixel.pixels.data.commands.custom.Condition;
import pixel.pixels.data.commands.custom.IfCommand;
import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.IntField;
import pixel.pixels.data.program.field.StringField;
import pixel.pixels.data.program.field.fileFields.ImageFileField;
import pixel.pixels.data.program.field.fileFields.TextFileField;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class IfElement extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> field;
	private JTextField value;
	private JButton save;
	private JSpinner delay;
	private JComboBox<String> clazz;
	private JTextField condition;
	private JLabel conditionName;
	private JLabel valueName;
	
	private transient IfCommand element = null;
	
	public IfElement() {
		super("Мастер по условиям");
		add(panel1);
		setBounds(0, 0, 400, 250);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		
		clazz.addActionListener(e -> updateEnabled());
		field.addActionListener(e -> {
			updateEnabled();
			if (field.getSelectedIndex() != 0) for (var f : Main.m.popup.program.fields) if (f.name.equals(field.getItemAt(field.getSelectedIndex()))) {
				if (f instanceof IntField) {
					condition.setText("==");
					value.setText("0");
				}
				else if (f instanceof StringField) {
					condition.setText("==");
					value.setText("");
				}
				else if (f instanceof BoolField) {
					condition.setText("==");
					value.setText("true");
				}
				else if (f instanceof ImageFileField) {
					condition.setText("0");
					value.setText("0");
				}
				
				if (f instanceof ImageFileField) {
					conditionName.setText("x начала");
					valueName.setText("y начала");
				}
				else {
					conditionName.setText("Условие");
					valueName.setText("Значение");
				}
				break;
			}
		});
		
		save.addActionListener(e -> {
			if (element == null) {
				Main.m.popup.function.commands.add(new IfCommand(
						new Condition(
								field.getItemAt(field.getSelectedIndex()),
								condition.getText(),
								value.getText()
						),
						clazz.getItemAt(clazz.getSelectedIndex()),
						Main.m.popup.function.commands.size(),
						Long.parseLong(delay.getValue().toString())
						)
				);
			}
			else {
				element.condition.middle = condition.getText();
				element.condition.right = value.getText();
				element.delay = Long.parseLong(delay.getValue().toString());
			}
			Main.m.popup.updateList();
			super.setVisible(false);
		});
		
	}
	
	private void updateEnabled() {
		field.setEnabled(clazz.getSelectedIndex() != 0);
		boolean b = clazz.getSelectedIndex() != 0 && field.getSelectedIndex() != 0;
		condition.setEnabled(b);
		value.setEnabled(b);
		save.setEnabled(b);
	}
	
	private void updateFieldList() {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields) if (!(f instanceof TextFileField)) list.add(f.name);
		field.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		field.setSelectedIndex(0);
	}
	
	@Override
	public void setVisible(boolean b) {
		element = null;
		updateFieldList();
		updateEnabled();
		
		condition.setText("");
		value.setText("");
		
		conditionName.setText("Условие");
		valueName.setText("Значение");
		
		delay.setValue(5);
		
		List<String> list = new ArrayList<>();
		list.add("");
		for (var c : Main.m.popup.program.classes)
			if (!c.name.equals(Main.m.popup.function.name)) list.add(c.name);
		clazz.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		clazz.setEnabled(true);
		
		super.setVisible(b);
	}
	
	
	public void setVisible(IfCommand element) {
		this.element = element;
		
		updateFieldList();
		
		clazz.setModel(new DefaultComboBoxModel<>(new String[]{element.programName}));
		clazz.setSelectedIndex(0);
		clazz.setEnabled(false);
		
		for (int i = 0; i < field.getItemCount(); i++)
			if (field.getItemAt(i).equals(element.condition.left)) {
				field.setSelectedIndex(i);
				break;
			}
		
		condition.setText(element.condition.middle);
		value.setText(element.condition.right);
		
		delay.setValue(element.delay);
		
		condition.setEnabled(true);
		value.setEnabled(true);
		save.setEnabled(true);
		
		super.setVisible(true);
	}
	
}
