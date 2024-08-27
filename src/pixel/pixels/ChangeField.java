package pixel.pixels;

import pixel.pixels.data.commands.custom.FieldCommand;
import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.Field;
import pixel.pixels.data.program.field.IntField;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static pixel.pixels.Main.m;

public class ChangeField extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> fieldName;
	private JComboBox<String> comboBox;
	private JComboBox<String> valueBool;
	private JSpinner valueInt;
	private JComboBox<String> comboBox1;
	private JButton save;
	private JSpinner delay;
	
	private Field field = null;
	
	private FieldCommand element = null;
	
	public ChangeField() {
		super("");
		add(panel1);
		setBounds(0, 0, 400, 200);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		fieldName.addActionListener(e -> {
			if (((String) Objects.requireNonNull(fieldName.getSelectedItem())).isEmpty()) return;
			field = null;
			for (var f1 : Main.m.popup.program.fields)
				if (f1.name.equals(fieldName.getSelectedItem())) {
					field = f1;
					break;
				}
			if (field == null) {
				comboBox.setEnabled(false);
				comboBox1.setEnabled(false);
				save.setEnabled(false);
				valueBool.setVisible(false);
				valueInt.setVisible(false);
				return;
			}
			if (field instanceof IntField) {
				comboBox.setEnabled(true);
				valueInt.setVisible(true);
				valueBool.setVisible(false);
			}
			else if (field instanceof BoolField) {
				comboBox.setEnabled(false);
				valueBool.setVisible(true);
				valueInt.setVisible(false);
			}
			comboBox1.setEnabled(true);
			comboBox.setSelectedIndex(0);
			comboBox1.setSelectedIndex(0);
			valueBool.setSelectedIndex(0);
			valueInt.setValue(0);
			save.setEnabled(!(((int) valueInt.getValue()) == 0 && comboBox.getSelectedIndex() == 4));
		});
		comboBox1.addActionListener(e -> {
			setValue(comboBox1.getSelectedIndex());
			valueBool.setSelectedIndex(0);
			if (field == null) return;
			if (field instanceof IntField) {
				if (comboBox1.getSelectedIndex() == 0) {
					valueInt.setVisible(true);
					valueBool.setVisible(false);
				}
				else {
					valueInt.setVisible(false);
					valueBool.setVisible(true);
				}
			}
			else if (field instanceof BoolField) {
				valueInt.setVisible(false);
				valueBool.setVisible(true);
			}
		});
		valueInt.addChangeListener(e -> save.setEnabled(!(((int) valueInt.getValue()) == 0 && comboBox.getSelectedIndex() == 4)));
		valueBool.addActionListener(e -> save.setEnabled(comboBox1.getSelectedIndex() == 1 && valueBool.getSelectedIndex() != 0 || comboBox1.getSelectedIndex() == 0));
		save.addActionListener(e -> {
			if (element == null) {
				int place = m.popup.function.commands.size();
				FieldCommand command = null;
				if (field instanceof IntField) {
					command = new FieldCommand(field.name, comboBox1.getSelectedIndex() == 0 ? valueBool.getItemAt(valueBool.getSelectedIndex()) : "", valueInt.getValue(), comboBox.getSelectedIndex(), place, (Integer) delay.getValue());
				}
				else if (field instanceof BoolField) {
					command = new FieldCommand(field.name, comboBox1.getSelectedIndex() == 0 ? valueBool.getItemAt(valueBool.getSelectedIndex()) : "", valueBool.getItemAt(valueBool.getSelectedIndex()), comboBox.getSelectedIndex(), place, (Integer) delay.getValue());
				}
				m.popup.function.commands.add(command);
			}
			else {
				if (field instanceof IntField) element.value = valueInt.getValue();
				else if (field instanceof BoolField) element.value = valueBool.getItemAt(valueBool.getSelectedIndex());
				element.fieldName2 = comboBox1.getSelectedIndex() == 1 ? valueBool.getItemAt(valueBool.getSelectedIndex()) : "";
				element.mode = comboBox.getSelectedIndex();
				element.delay = Integer.parseInt(delay.getValue().toString());
				element.fieldName = field.name;
			}
			super.setVisible(false);
			m.popup.updateList();
		});
	}
	
	private void setValue(int mode) {
		List<String> list = new ArrayList<>();
		if (mode == 0) {
			list.add("true");
			list.add("false");
		}
		else {
			list.add("");
			for (var f : Main.m.popup.program.fields)
				if (!f.name.equals(fieldName.getSelectedItem()) && f.getClass() == field.getClass()) list.add(f.name);
		}
		valueBool.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
	}
	
	@Override
	public void setVisible(boolean b) {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var field1 : Main.m.popup.program.fields) list.add(field1.name);
		
		fieldName.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		
		field = null;
		
		fieldName.setEnabled(true);
		comboBox1.setEnabled(false);
		
		comboBox.setSelectedIndex(0);
		comboBox1.setSelectedIndex(0);
		fieldName.setSelectedIndex(0);
		valueBool.setSelectedIndex(0);
		
		delay.setValue(5);
		
		save.setEnabled(false);
		
		super.setVisible(b);
	}
	
	public void setVisible(FieldCommand command) {
		List<String> list = new ArrayList<>();
		list.add("");
		for (var field1 : Main.m.popup.program.fields) list.add(field1.name);
		fieldName.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
		fieldName.setSelectedIndex(list.indexOf(command.fieldName));
		
		for (var f : Main.m.popup.program.fields)
			if (f.name.equals(command.fieldName)) {
				field = f;
				break;
			}
		
		if (field instanceof IntField) {
			comboBox.setEnabled(true);
			valueInt.setVisible(true);
			valueBool.setVisible(false);
			comboBox.setSelectedIndex(command.mode);
		}
		else if (field instanceof BoolField) {
			comboBox.setEnabled(false);
			valueBool.setVisible(true);
			valueInt.setVisible(false);
		}
		
		comboBox1.setEnabled(true);
		
		if (command.fieldName2.isEmpty()) {
			comboBox1.setSelectedIndex(0);
			setValue(0);
			if (field instanceof IntField f) valueInt.setValue(f.value);
			else if (field instanceof BoolField f) valueBool.setSelectedIndex(f.value ? 0 : 1);
		}
		else {
			comboBox1.setSelectedIndex(1);
			setValue(1);
			for (int i = 0; i < valueBool.getItemCount(); i++)
				if (valueBool.getItemAt(i).equals(command.fieldName2)) {
					valueBool.setSelectedIndex(i);
					break;
				}
		}
		
		this.element = command;
		
		delay.setValue(element.delay);
		
		save.setEnabled(true);
		
		super.setVisible(true);
	}
	
}
