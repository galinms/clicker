package pixel.pixels.data.commands.custom;

import pixel.pixels.Main;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.Field;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class FieldCommand extends Command {
	
	public String fieldName;
	public String field = "";
	
	public int intValue;
	public int mode;
	public boolean boolValue;
	public boolean isNum;
	
	
	public FieldCommand(String fieldName, int value, int mode, String field, int place, long delay) {
		
		super(place, delay);
		this.fieldName = fieldName;
		this.intValue = value;
		isNum = true;
		this.mode = mode;
		this.field = field;
		
	}
	public FieldCommand(String fieldName, boolean value, String field, int place, long delay) {
		
		super(place, delay);
		this.fieldName = fieldName;
		this.boolValue = value;
		isNum = false;
		mode = 0;
		this.field = field;
		
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Изменение переменной"));
		panel.add(new JLabel("Имя переменной: " + fieldName));
		panel.add(new JLabel("Действие: " + switch (mode) {
			case 0 -> "Установить";
			case 1 -> "Добавить";
			case 2 -> "Вычесть";
			case 3 -> "Умножить";
			case 4 -> "Разделить";
			default -> "";
		}));
		String value = isNum ? String.valueOf(intValue) : String.valueOf(boolValue);
		panel.add(new JLabel("Значение: " + (field.isEmpty() ? value : "переменная \"" + field + '"')));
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
		Field f = null, f1 = null;
		for (var f2 : Main.m.popup.program.runFields) {
			if (f == null && f2.name.equals(fieldName)) {
				f = f2;
			}
			if (f1 == null && f2.name.equals(field)) {
				f1 = f2;
			}
		}
		if (f == null) return;
		if (isNum) {
			if (field.isEmpty()) {
				switch (mode) {
					case 0 -> f.intValue = intValue;
					case 1 -> f.intValue += intValue;
					case 2 -> f.intValue -= intValue;
					case 3 -> f.intValue *= intValue;
					case 4 -> f.intValue /= intValue;
				}
			}
			else {
				if (f1 == null) return;
				switch (mode) {
					case 0 -> f.intValue = f1.intValue;
					case 1 -> f.intValue += f1.intValue;
					case 2 -> f.intValue -= f1.intValue;
					case 3 -> f.intValue *= f1.intValue;
					case 4 -> f.intValue /= f1.intValue;
				}
			}
		}
		else {
			if (field.isEmpty()) {
				f.boolValue = boolValue;
			}
			else {
				if (f1 == null) return;
				f.boolValue = f1.boolValue;
			}
		}
	}
	
}
