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
	public String condition = "";
	public String value;
	
	public FieldCommand(String fieldName, String condition, String value, int place, long delay) {
		
		super(place, delay);
		this.fieldName = fieldName;
		this.condition = condition;
		this.value = value;
		
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Изменение переменной"));
		panel.add(new JLabel("Имя переменной: " + fieldName));
		panel.add(new JLabel("Действие: " + switch (condition) {
			case "+=" -> "Добавить";
			case "-=" -> "Вычесть";
			case "*=" -> "Умножить";
			case "/=" -> "Разделить";
			default -> "Установить";
		}));
		panel.add(new JLabel("Значение: " + (condition.isEmpty() ? value : "переменная \"" + condition + '"')));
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
		for (var f2 : Main.m.popup.program.runFields)
			if (f2.name.equals(fieldName)) {
				field = f2;
				break;
			}
		if (field == null) return;
		
		field.change(condition, value, program);
	}
	
}
