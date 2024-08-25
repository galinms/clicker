package pixel.pixels.data.commands.custom;

import pixel.pixels.Main;
import pixel.pixels.StartProgram;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class IfCommand extends Command {
	
	public Condition condition;
	public String programName;
	
	public IfCommand(Condition condition, String programName, int place, long delay) {
		super(place, delay);
		this.condition = condition;
		this.programName = programName;
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Проверка"));
		panel.add(new JLabel(condition.left + condition.middle + condition.right));
		panel.add(new JLabel("Функция: " + programName));
		panel.add(new JLabel("Задержка перед: " + delay));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.ifCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.ifElement.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
		try {
			doRun(program);
		} catch (AWTException e) {
			throw new RuntimeException(e);
		}
	}
	
	private void doRun(Program program) throws AWTException {
		MyClass cl = null;
		for (var cl1 : program.classes)
			if (programName.equals(cl1.name)) {
				cl = cl1;
				break;
			}
		if (cl == null) throw new IllegalArgumentException();
		if (condition.right.isEmpty() && condition.middle.isEmpty()) {
			if (condition.left.equals("true") || condition.left.equals("1")) new StartProgram(cl, program).start();
			var f = program.getField(condition.left);
			if (!f.isNum && f.boolValue) new StartProgram(cl, program).start();
		}
		else {
			var f = program.getField(condition.left);
			var f1 = program.getField(condition.right);
			if (f == null) return;
			if (!isInt(condition.right) && f1 == null) return;
			if (switch (condition.middle) {
				case "==" -> {
					if (isInt(condition.right)) yield Integer.parseInt(condition.right) == f.intValue;
					else yield f.intValue == f1.intValue;
				}
				case "<=" -> {
					if (isInt(condition.right)) yield f.intValue <= Integer.parseInt(condition.right);
					else yield f.intValue <= f1.intValue;
				}
				case ">=" -> {
					if (isInt(condition.right)) yield f.intValue >= Integer.parseInt(condition.right);
					else yield f.intValue >= f1.intValue;
				}
				case "<" -> {
					if (isInt(condition.right)) yield f.intValue < Integer.parseInt(condition.right);
					else yield f.intValue < f1.intValue;
				}
				case ">" -> {
					if (isInt(condition.right)) yield f.intValue > Integer.parseInt(condition.right);
					else yield f.intValue > f1.intValue;
				}
				default -> false;
			}) {
				new StartProgram(cl, program).start();
			}
		}
	}
	
	
}
