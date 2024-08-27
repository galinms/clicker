package pixel.pixels.data.commands.custom;

import pixel.pixels.Main;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;
import pixel.pixels.data.program.field.Field;

import javax.swing.*;
import java.awt.*;

public class FieldCommand extends Command {
	
	public String fieldName;
	public String fieldName2 = "";
	
	public Object value;
	public int mode;
	
	public FieldCommand(String fieldName, String fieldName2, Object value, int mode, int place, long delay) {
		
		super(place, delay);
		this.fieldName = fieldName;
		this.fieldName2 = fieldName2;
		if (fieldName2.isEmpty()) this.value = value;
		this.mode = mode;
		
	}
	
	@Override
	public void gui(JPanel panel) {
		
		if (value instanceof Double v) value = v.intValue();
		
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Изменение переменной"));
		panel.add(new JLabel("Имя переменной: " + fieldName));
		panel.add(new JLabel("Действие: " + switch (mode) {
			case 1 -> "Добавить";
			case 2 -> "Вычесть";
			case 3 -> "Умножить";
			case 4 -> "Разделить";
			default -> "Установить";
		}));
		panel.add(new JLabel("Значение: " + (fieldName2.isEmpty() ? value : "переменная \"" + fieldName2 + '"')));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.fieldCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.changeField.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
		Field field = null;
		Field field1 = null;
		for (var f2 : Main.m.popup.program.runFields) {
			if (field == null && f2.name.equals(fieldName)) {
				field = f2;
			}
			if (field1 == null && f2.name.equals(fieldName2)) {
				field1 = f2;
			}
		}
		
		if (field == null) return;
		
		if (value instanceof Double v) value = v.intValue();
		
		if (field1 == null) field.change(value, mode);
		else field.change(field1.getValue(), mode);
	}
	
}
