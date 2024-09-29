package pixel.pixels;

import pixel.pixels.data.commands.custom.Condition;
import pixel.pixels.data.commands.custom.ForCommand;
import pixel.pixels.data.program.field.IntField;
import pixel.pixels.data.program.field.StringField;
import pixel.pixels.data.program.field.fileFields.TextFileField;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

import static com.yellog.Utils.isNumber;

public class ForElement extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> clazz;
	private JTextField value;
	private JSpinner delay;
	private JButton save;
	private JComboBox<String> field1;
	private JComboBox<String> field2;
	
	private transient ForCommand element = null;
	
	public ForElement() {
		super("Мастер по циклам");
		setBounds(0, 0, 300, 250);
		add(panel1);
		
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		
		clazz.addActionListener(e -> updateEnabled());
		field1.addActionListener(e -> updateEnabled());
		
		save.addActionListener(e -> {
			if (element == null) {
				Main.m.popup.function.commands.add(new ForCommand(new Condition(field1.getItemAt(field1.getSelectedIndex()), field2.getItemAt(field2.getSelectedIndex()), value.getText()), clazz.getItemAt(clazz.getSelectedIndex()), Main.m.popup.function.commands.size(), Long.parseLong(delay.getValue().toString())));
			}
			else {
				element.condition = new Condition(field1.getItemAt(field1.getSelectedIndex()), field2.getItemAt(field2.getSelectedIndex()), value.getText());
				element.delay = Long.parseLong(delay.getValue().toString());
			}
			Main.m.popup.updateList();
			super.setVisible(false);
		});
		
	}
	
	private void updateEnabled() {
		boolean b = clazz.getSelectedIndex() != 0;
		field1.setEnabled(b);
		if (b && field1.getSelectedIndex() != 0) {
			for (var f : Main.m.popup.program.fields) {
				if (f.name.equals(field1.getItemAt(field1.getSelectedIndex()))) {
					value.setEnabled(f instanceof IntField);
					field2.setEnabled(!(f instanceof IntField));
				}
			}
			save.setEnabled(true);
		}
		else {
			value.setEnabled(false);
			field2.setEnabled(false);
			save.setEnabled(false);
		}
	}
	
	private void updateClassBox() {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var c : Main.m.popup.program.classes)
			if (!c.name.equals(Main.m.popup.function.name)) list.add(c.name);
		clazz.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		clazz.setSelectedIndex(0);
	}
	
	private void updateFieldList() {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields) if (f instanceof IntField || f instanceof TextFileField) list.add(f.name);
		field1.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields) if (f instanceof StringField) list.add(f.name);
		field2.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
	}
	
	@Override
	public void setVisible(boolean b) {
		this.element = null;
		updateClassBox();
		
		updateFieldList();
		
		value.setText("1");
		delay.setValue(5);
		
		clazz.setEnabled(true);
		updateEnabled();
		super.setVisible(b);
	}
	
	public void setVisible(ForCommand element) {
		this.element = element;
		updateClassBox();
		updateFieldList();
		for (int i = 0; i < clazz.getItemCount(); i++) {
			if (clazz.getItemAt(i).equals(element.programName)) {
				clazz.setSelectedIndex(i);
				break;
			}
		}
		clazz.setEnabled(false);
		
		for (int i = 0; i < field1.getItemCount(); i++) {
			if (field1.getItemAt(i).equals(element.condition.left)) {
				field1.setSelectedIndex(i);
				break;
			}
		}
		for (int i = 0; i < field2.getItemCount(); i++) {
			if (field2.getItemAt(i).equals(element.condition.middle)) {
				field2.setSelectedIndex(i);
				break;
			}
		}
		
		if (isNumber(element.condition.right)) value.setText(element.condition.right);
		
		delay.setValue(element.delay);
		
		updateEnabled();
		super.setVisible(true);
	}
	
}
