package pixel.pixels;

import pixel.pixels.datas.Commands;
import pixel.pixels.datas.Program;

import javax.swing.*;
import java.util.Vector;

public class ifElement extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> field1;
	private JComboBox<String> comboBox;
	private JSpinner value;
	private JButton save;
	private JSpinner delay;
	private JComboBox<String> field2;
	private JComboBox<String> comboBox1;
	private JComboBox<String> clazz;
	
	private Commands.CustomCommand element = null;
	
	private Program.Field field = null;
	
	public ifElement() {
		super("Мастер по условиям");
		add(panel1);
		setBounds(0, 0, 400, 250);
		delay.addChangeListener(e -> {
			if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
		});
		
		field1.addActionListener(e -> {
			boolean b = !field1.getItemAt(field1.getSelectedIndex()).isEmpty();
			comboBox.setEnabled(b);
			field = null;
			if (b) {
				for (Program.Field f : Main.m.popup.program.fields) if (f.name.equals(field1.getItemAt(field1.getSelectedIndex()))) {
					field = f;
					break;
				}
				if (field == null) return;
				if (field.isNum) {
					comboBox.setEnabled(true);
					comboBox1.setEnabled(true);
					comboBox1.setSelectedIndex(0);
					save.setEnabled(true);
				}
				else {
					Vector<String> vector = new Vector<>();
					vector.add("true");
					vector.add("false");
					field2.setModel(new DefaultComboBoxModel<>(vector));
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
				if (field.isNum) {
					value.setVisible(!clazz.getItemAt(clazz.getSelectedIndex()).isEmpty());
					field2.setVisible(false);
				}
				else {
					Vector<String> vector = new Vector<>();
					vector.add("true");
					vector.add("false");
					field2.setModel(new DefaultComboBoxModel<>(vector));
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
		field2.addActionListener(e -> {
			save.setEnabled(!field2.getItemAt(field2.getSelectedIndex()).isEmpty());
		});
		
		save.addActionListener(e -> {
			if (element == null) {
				Commands.CustomCommand.Condition c = new Commands.CustomCommand.Condition(
						field1.getItemAt(field1.getSelectedIndex()),
						"",
						comboBox.getItemAt(comboBox.getSelectedIndex())
				);
				if (comboBox1.getSelectedIndex() == 0 && field.isNum) c.right = value.getValue().toString();
				else c.right = field2.getItemAt(field2.getSelectedIndex());
				Main.m.popup.function.commands.add(new Commands.CustomCommand(
						"if",
						Integer.parseInt(delay.getValue().toString()),
						Main.m.popup.function.commands.size(),
						c,
						clazz.getItemAt(clazz.getSelectedIndex())
				));
			}
			else {
				element.delay = Integer.parseInt(delay.getValue().toString());
				element.programName = clazz.getItemAt(clazz.getSelectedIndex());
				element.condition.left = field1.getItemAt(field1.getSelectedIndex());
				element.condition.middle = comboBox.getItemAt(comboBox.getSelectedIndex());
				if (comboBox1.getSelectedIndex() == 0 && field.isNum) element.condition.right = value.getValue().toString();
				else element.condition.right = field2.getItemAt(field2.getSelectedIndex());
			}
			Main.m.popup.updateList();
			super.setVisible(false);
		});
	}
	
	private void updateFieldList() {
		Vector<String> vector = new Vector<>();
		vector.add("");
		for (Program.Field f : Main.m.popup.program.fields) vector.add(f.name);
		field1.setModel(new DefaultComboBoxModel<>(vector));
		field1.setSelectedIndex(0);
	}
	
	private void updateFieldList2() {
		Vector<String> vector = new Vector<>();
		vector.add("");
		for (Program.Field f : Main.m.popup.program.fields) if (!f.name.equals(field1.getItemAt(field1.getSelectedIndex())) && f.isNum == field.isNum) vector.add(f.name);
		field2.setModel(new DefaultComboBoxModel<>(vector));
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
		
		Vector<String> vector = new Vector<>();
		for (Program.MyClass c : Main.m.popup.program.classes) if (!c.name.equals(Main.m.popup.function.name)) vector.add(c.name);
		clazz.setModel(new DefaultComboBoxModel<>(vector));
		clazz.setEnabled(true);
		
		super.setVisible(b);
	}
	
	
	public void setVisible(Commands.CustomCommand element) {
		this.element = element;
		
		updateFieldList();
		
		for (int i = 0; i < field1.getItemCount(); i++) if (field1.getItemAt(i).equals(element.condition.left)) {
			field1.setSelectedIndex(i);
			break;
		}
		
		for (Program.Field f : Main.m.popup.program.fields) if (f.name.equals(field1.getItemAt(field1.getSelectedIndex()))) {
			field = f;
			break;
		}
		
		Vector<String> vector = new Vector<>();
		vector.add(element.programName);
		clazz.setModel(new DefaultComboBoxModel<>(vector));
		clazz.setSelectedIndex(0);
		clazz.setEnabled(false);
		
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
			Vector<String> vector1 = new Vector<>();
			vector1.add("true");
			vector1.add("false");
			field2.setModel(new DefaultComboBoxModel<>(vector1));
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
			for (int i = 0; i < field2.getItemCount(); i++) if (field2.getItemAt(i).equals(element.condition.right)) {
				field2.setSelectedIndex(i);
				break;
			}
		}
		
		delay.setValue(element.delay);
		
		save.setEnabled(true);
		
		Vector<String> vector1 = new Vector<>();
		vector1.add(element.programName);
		clazz.setModel(new DefaultComboBoxModel<>(vector1));
		clazz.setEnabled(false);
		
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
