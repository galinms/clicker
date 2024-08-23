package pixel.pixels;

import pixel.pixels.datas.Commands;
import pixel.pixels.datas.Program;

import javax.swing.*;
import java.util.Objects;
import java.util.Vector;

import static pixel.pixels.Main.m;

public class changeField extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> fieldName;
	private JComboBox<String> comboBox;
	private JComboBox<String> valueBool;
	private JSpinner valueInt;
	private JComboBox<String> comboBox1;
	private JButton save;
	private JSpinner delay;
	
	private Program.Field field = null;
	
	private Commands.FieldCommand element = null;
	
	public changeField() {
		super("");
		add(panel1);
		setBounds(0, 0, 400, 200);
		delay.addChangeListener(e -> {
			if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
		});
		fieldName.addActionListener(e -> {
			if (((String) Objects.requireNonNull(fieldName.getSelectedItem())).isEmpty()) return;
			field = null;
			for (Program.Field f1 : Main.m.popup.program.fields) if (f1.name.equals(fieldName.getSelectedItem())) {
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
			if (field.isNum) {
				comboBox.setEnabled(true);
				valueInt.setVisible(true);
				valueBool.setVisible(false);
			}
			else {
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
			if (field.isNum) {
				if (comboBox1.getSelectedIndex() == 0) {
					valueInt.setVisible(true);
					valueBool.setVisible(false);
				}
				else {
					valueInt.setVisible(false);
					valueBool.setVisible(true);
				}
			}
			else {
				valueInt.setVisible(false);
				valueBool.setVisible(true);
			}
		});
		valueInt.addChangeListener(e -> save.setEnabled(!(((int) valueInt.getValue()) == 0 && comboBox.getSelectedIndex() == 4)));
		valueBool.addActionListener(e -> save.setEnabled(comboBox1.getSelectedIndex() == 1 && valueBool.getSelectedIndex() != 0 || comboBox1.getSelectedIndex() == 0));
		save.addActionListener(e -> {
			if (element == null) {
				int place = m.popup.function.commands.size();
				Commands.FieldCommand command = null;
				if (field.isNum) {
					command = new Commands.FieldCommand(
							(int) delay.getValue(),
							place,
							field.name,
							(Integer) valueInt.getValue(),
							comboBox.getSelectedIndex(),
							comboBox1.getSelectedIndex()==0?"":valueBool.getItemAt(valueBool.getSelectedIndex())
					);
				}
				else {
					command = new Commands.FieldCommand(
							(int) delay.getValue(),
							place,
							field.name,
							valueBool.getSelectedIndex()==0,
							comboBox1.getSelectedIndex()==0?"":valueBool.getItemAt(valueBool.getSelectedIndex())
					);
				}
				m.popup.function.commands.add(command);
			}
			else {
				if (element.isNum) {
					if (comboBox1.getSelectedIndex() == 0) {
						element.intValue = (int) valueInt.getValue();
						element.field = "";
					}
					else element.field = valueBool.getItemAt(valueBool.getSelectedIndex());
					element.mode = comboBox.getSelectedIndex();
					element.delay = Integer.parseInt(delay.getValue().toString());
				}
				else {
					if (comboBox1.getSelectedIndex() == 0) {
						element.boolValue = valueBool.getSelectedIndex() == 0;
						element.field = "";
					}
					else element.field = valueBool.getItemAt(valueBool.getSelectedIndex());
				}
			}
			super.setVisible(false);
			m.popup.updateList();
		});
	}
	
	private void setValue(int mode) {
		Vector<String> vector = new Vector<>();
		if (mode == 0) {
			vector.add("true");
			vector.add("false");
		}
		else {
			vector.add("");
			for (Program.Field f : Main.m.popup.program.fields) if (!f.name.equals(fieldName.getSelectedItem()) && f.isNum==field.isNum) vector.add(f.name);
		}
		valueBool.setModel(new DefaultComboBoxModel<>(vector));
	}
	
	@Override
	public void setVisible(boolean b) {
		Vector<String> list = new Vector<>();
		list.add("");
		for (Program.Field field1 : Main.m.popup.program.fields) list.add(field1.name);
		fieldName.setModel(new DefaultComboBoxModel<>(list));
		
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
	
	public void setVisible(Commands.FieldCommand command) {
		
		Vector<String> list = new Vector<>();
		list.add(command.fieldName);
		fieldName.setModel(new DefaultComboBoxModel<>(list));
		
		for (Program.Field f : Main.m.popup.program.fields) if (f.name.equals(command.fieldName)) {
			field = f;
			break;
		}
		
		fieldName.setEnabled(false);
		
		if (command.isNum) {
			comboBox.setEnabled(true);
			valueInt.setVisible(true);
			valueBool.setVisible(false);
			comboBox.setSelectedIndex(command.mode);
		}
		else {
			comboBox.setEnabled(false);
			valueBool.setVisible(true);
			valueInt.setVisible(false);
		}
		
		comboBox1.setEnabled(true);
		
		if (command.field.isEmpty()) {
			comboBox1.setSelectedIndex(0);
			setValue(0);
			if (command.isNum) valueInt.setValue(command.intValue);
			else valueBool.setSelectedIndex(command.boolValue ? 0 : 1);
		}
		else {
			comboBox1.setSelectedIndex(1);
			setValue(1);
			for (int i = 0; i < valueBool.getItemCount(); i++) if (valueBool.getItemAt(i).equals(command.field)) {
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
