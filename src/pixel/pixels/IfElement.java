package pixel.pixels;

import pixel.pixels.data.commands.custom.Condition;
import pixel.pixels.data.commands.custom.IfCommand;
import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.Field;
import pixel.pixels.data.program.field.IntField;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class IfElement extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> field1;
	private JComboBox<String> comboBox;
	private JSpinner value;
	private JButton save;
	private JSpinner delay;
	private JComboBox<String> field2;
	private JComboBox<String> comboBox1;
	private JComboBox<String> clazz;
	
	private IfCommand element = null;
	
	private Field field = null;
	
	public IfElement() {
		super("Мастер по условиям");
		add(panel1);
		setBounds(0, 0, 400, 250);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		
		field1.addActionListener(e -> {
			boolean b = !field1.getItemAt(field1.getSelectedIndex()).isEmpty();
			comboBox.setEnabled(b);
			field = null;
			if (b) {
				for (var f : Main.m.popup.program.fields)
					if (f.name.equals(field1.getItemAt(field1.getSelectedIndex()))) {
						field = f;
						break;
					}
				if (field == null) return;
				if (field instanceof IntField) {
					comboBox.setEnabled(true);
					comboBox1.setEnabled(true);
					comboBox1.setSelectedIndex(0);
					save.setEnabled(true);
				}
				else if (field instanceof BoolField) {
					field2.setModel(new DefaultComboBoxModel<>(new String[]{"true", "false"}));
					field2.setSelectedIndex(0);
					value.setVisible(false);
					field2.setVisible(true);
					comboBox.setSelectedIndex(0);
					comboBox.setEnabled(false);
				}
			}
			else {
				comboBox1.setEnabled(false);
				value.setVisible(false);
				field2.setVisible(false);
				save.setEnabled(false);
			}
		});
		comboBox1.addActionListener(e -> {
			if (comboBox1.getSelectedIndex() == 0) {
				if (field instanceof IntField) {
					value.setVisible(!clazz.getItemAt(clazz.getSelectedIndex()).isEmpty());
					field2.setVisible(false);
				}
				else if (field instanceof BoolField) {
					field2.setModel(new DefaultComboBoxModel<>(new String[]{"true", "false"}));
					field2.setSelectedIndex(0);
				}
			}
			else {
				value.setVisible(false);
				field2.setVisible(true);
				updateFieldList2();
				field2.setSelectedIndex(0);
				save.setEnabled(false);
			}
		});
		field2.addActionListener(e -> save.setEnabled(!field2.getItemAt(field2.getSelectedIndex()).isEmpty()));
		
		save.addActionListener(e -> {
			if (element == null) {
				Condition c = new Condition(field1.getItemAt(field1.getSelectedIndex()), comboBox.getItemAt(comboBox.getSelectedIndex()), "");
				if (comboBox1.getSelectedIndex() == 0 && field instanceof IntField) c.right = value.getValue().toString();
				else c.right = field2.getItemAt(field2.getSelectedIndex());
				Main.m.popup.function.commands.add(new IfCommand(c, clazz.getItemAt(clazz.getSelectedIndex()), Main.m.popup.function.commands.size(), Integer.parseInt(delay.getValue().toString())));
			}
			else {
				element.delay = Integer.parseInt(delay.getValue().toString());
				element.programName = clazz.getItemAt(clazz.getSelectedIndex());
				element.condition.left = field1.getItemAt(field1.getSelectedIndex());
				element.condition.middle = comboBox.getItemAt(comboBox.getSelectedIndex());
				if (comboBox1.getSelectedIndex() == 0 && field instanceof IntField)
					element.condition.right = value.getValue().toString();
				else element.condition.right = field2.getItemAt(field2.getSelectedIndex());
			}
			Main.m.popup.updateList();
			super.setVisible(false);
		});
	}
	
	private void updateFieldList() {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields) list.add(f.name);
		field1.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		field1.setSelectedIndex(0);
	}
	
	private void updateFieldList2() {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var f : Main.m.popup.program.fields)
			if (!f.name.equals(field1.getItemAt(field1.getSelectedIndex())) && f.getNameAsString().equals(field.getNameAsString())) list.add(f.name);
		field2.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
	}
	
	@Override
	public void setVisible(boolean b) {
		element = null;
		updateFieldList();
		
		comboBox.setEnabled(false);
		comboBox1.setEnabled(false);
		
		field2.setVisible(false);
		value.setVisible(false);
		
		value.setValue(0);
		
		delay.setValue(5);
		
		save.setEnabled(false);
		
		List<String> list = new ArrayList<>();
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
		
		for (int i = 0; i < field1.getItemCount(); i++)
			if (field1.getItemAt(i).equals(element.condition.left)) {
				field1.setSelectedIndex(i);
				break;
			}
		
		for (var f : Main.m.popup.program.fields)
			if (f.name.equals(field1.getItemAt(field1.getSelectedIndex()))) {
				field = f;
				break;
			}
		
		comboBox.setSelectedIndex(switch (element.condition.middle) {
			case "<=" -> 1;
			case ">=" -> 2;
			case "<" -> 3;
			case ">" -> 4;
			default -> 0;
		});
		
		if (isInt(element.condition.right)) {
			comboBox1.setSelectedIndex(0);
			value.setVisible(!clazz.getItemAt(clazz.getSelectedIndex()).isEmpty());
			field2.setVisible(false);
			value.setValue(Integer.parseInt(element.condition.right));
		}
		else if (element.condition.right.equals("true") || element.condition.right.equals("false")) {
			field2.setModel(new DefaultComboBoxModel<>(new String[]{"true", "false"}));
			field2.setSelectedIndex(element.condition.right.equals("true") ? 0 : 1);
			comboBox1.setSelectedIndex(0);
			comboBox1.setEnabled(false);
			value.setVisible(false);
			field2.setVisible(true);
		}
		else {
			updateFieldList2();
			comboBox1.setSelectedIndex(1);
			value.setVisible(false);
			field2.setVisible(true);
			for (int i = 0; i < field2.getItemCount(); i++)
				if (field2.getItemAt(i).equals(element.condition.right)) {
					field2.setSelectedIndex(i);
					break;
				}
		}
		
		delay.setValue(element.delay);
		
		save.setEnabled(true);
		
		super.setVisible(true);
	}
	
	private boolean isInt(String s) {
		try {
			Integer.parseInt(s);
			return true;
		} catch (NumberFormatException ignored) {
			return false;
		}
	}
	
}
