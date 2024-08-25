package pixel.pixels.data.commands.custom;

import pixel.pixels.Main;
import pixel.pixels.StartProgram;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

import static pixel.pixels.StartProgram.breakFor;

public class ForCommand extends Command {
	
	public Condition condition;
	public String programName;
	
	public ForCommand(Condition condition, String programName, int place, long delay) {
		super(place, delay);
		this.condition = condition;
		this.programName = programName;
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Цикл"));
		panel.add(new JLabel("Количество итераций: " + condition.left));
		panel.add(new JLabel("Функция: " + programName));
		panel.add(new JLabel("Задержка перед: " + delay));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.forCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.forElement.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
		try {
			doRun(program);
		} catch (AWTException e) {
			throw new RuntimeException(e);
		}
	}
	
	public void doRun(Program program) throws AWTException {
		MyClass cl = null;
		for (var cl1 : program.classes)
			if (programName.equals(cl1.name)) {
				cl = cl1;
				break;
			}
		if (cl == null) throw new IllegalArgumentException();
		for (int i = 0; i < Integer.parseInt(condition.left); i++) {
			if (breakFor) {
				breakFor = false;
				return;
			}
			new StartProgram(cl, program).start();
		}
	}
	
}
