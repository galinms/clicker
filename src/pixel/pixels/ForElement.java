package pixel.pixels;

import pixel.pixels.data.Program;
import pixel.pixels.data.commands.custom.Condition;
import pixel.pixels.data.commands.custom.ForCommand;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class ForElement extends JFrame {
	
	private JPanel panel1;
	private JComboBox<String> clazz;
	private JSpinner value;
	private JSpinner delay;
	private JButton save;
	
	private ForCommand element = null;
	
	public ForElement() {
		super("Мастер по циклам");
		setBounds(0, 0, 300, 200);
		add(panel1);
		
		((SpinnerNumberModel) value.getModel()).setMinimum(0);
		((SpinnerNumberModel) delay.getModel()).setMinimum(0);
		clazz.addActionListener(e -> save.setEnabled(!clazz.getItemAt(clazz.getSelectedIndex()).isEmpty()));
		save.addActionListener(e -> {
			if (element == null) {
				Main.m.popup.function.commands.add(new ForCommand(new Condition(String.valueOf(value.getValue()), "", ""), clazz.getItemAt(clazz.getSelectedIndex()), Main.m.popup.function.commands.size(), (int) delay.getValue()));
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
		List<String> list = new ArrayList<>();
		list.add("");
		for (Program.MyClass c : Main.m.popup.program.classes)
			if (!c.name.equals(Main.m.popup.function.name)) list.add(c.name);
		clazz.setModel(new DefaultComboBoxModel<>(list.toArray(new String[]{})));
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
	
	public void setVisible(ForCommand element) {
		this.element = element;
		
		clazz.setModel(new DefaultComboBoxModel<>(new String[]{element.programName}));
		clazz.setSelectedIndex(0);
		clazz.setEnabled(false);
		
		value.setValue(Integer.parseInt(element.condition.left));
		delay.setValue(element.delay);
		
		save.setEnabled(true);
		super.setVisible(true);
	}
	
}
