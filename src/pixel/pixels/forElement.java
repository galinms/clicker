package pixel.pixels;

import pixel.pixels.datas.Commands;
import pixel.pixels.datas.Program;

import javax.swing.*;
import java.util.Vector;

public class forElement extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> clazz;
	private JSpinner value;
	private JSpinner delay;
	private JButton save;
	
	private Commands.CustomCommand element = null;
	
	public forElement() {
		super("Мастер по циклам");
		setBounds(0, 0, 300, 200);
		add(panel1);
		
		value.addChangeListener(e -> {
			if (Integer.parseInt(value.getValue().toString()) < 1) value.setValue(1);
		});
		delay.addChangeListener(e -> {
			if (Integer.parseInt(delay.getValue().toString()) < 0) delay.setValue(0);
		});
		clazz.addActionListener(e -> save.setEnabled(!clazz.getItemAt(clazz.getSelectedIndex()).isEmpty()));
		save.addActionListener(e -> {
			if (element == null) {
				Main.m.popup.function.commands.add(new Commands.CustomCommand(
						"for",
						(int) delay.getValue(),
						Main.m.popup.function.commands.size(),
						new Commands.CustomCommand.Condition(String.valueOf(value.getValue()), "", ""),
						clazz.getItemAt(clazz.getSelectedIndex())
				));
			}
			else {
				element.delay = Integer.parseInt(delay.getValue().toString());
				element.condition.left = String.valueOf(value.getValue());
				element.programName = clazz.getItemAt(clazz.getSelectedIndex());
			}
			Main.m.popup.updateList();
			super.setVisible(false);
		});
	}
	
	private void updateClassBox() {
		Vector<String> vector = new Vector<>();
		vector.add("");
		for (Program.MyClass c : Main.m.popup.program.classes) if (!c.name.equals(Main.m.popup.function.name)) vector.add(c.name);
		clazz.setModel(new DefaultComboBoxModel<>(vector));
		clazz.setSelectedIndex(0);
	}
	
	@Override
	public void setVisible(boolean b) {
		element = null;
		updateClassBox();
		clazz.setEnabled(true);
		
		delay.setValue(5);
		value.setValue(1);
		
		save.setEnabled(false);
		super.setVisible(b);
	}
	
	public void setVisible(Commands.CustomCommand element) {
		this.element = element;
		Vector<String> vector = new Vector<>();
		vector.add(element.programName);
		clazz.setModel(new DefaultComboBoxModel<>(vector));
		clazz.setSelectedIndex(0);
		clazz.setEnabled(false);
		
		value.setValue(Integer.parseInt(element.condition.left));
		delay.setValue(element.delay);
		
		save.setEnabled(true);
		super.setVisible(true);
	}
	
}
