package pixel.pixels.data.commands.custom;

import pixel.pixels.Main;
import pixel.pixels.StartProgram;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;
import pixel.pixels.data.program.field.Field;
import pixel.pixels.data.program.field.IntField;
import pixel.pixels.data.program.field.StringField;
import pixel.pixels.data.program.field.fileFields.TextFileField;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import static pixel.pixels.StartProgram.breakFor;
import static pixel.pixels.StartProgram.continueFor;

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
		} catch (AWTException|IOException e) {
			throw new RuntimeException(e);
		}
	}
	
	public void doRun(Program program) throws AWTException, IOException {
		MyClass cl = null;
		
		for (var cl1 : program.classes)
			if (programName.equals(cl1.name)) {
				cl = cl1;
				break;
			}
		if (cl == null) throw new IllegalArgumentException();
		
		Field field = program.getField(condition.left);
		if (field == null) throw new IllegalArgumentException();
		
		breakFor = false;
		
		if (field instanceof IntField f) {
			if (condition.right.equals("inf")) for (; ; ) {
				if (breakFor) {
					breakFor = false;
					return;
				}
				continueFor = false;
				if (!Main.m.popup.isStarted) return;
				new StartProgram(cl, program).start();
			}
			for (f.value = 0; f.value < Integer.parseInt(condition.right); f.value++) {
				if (breakFor) {
					breakFor = false;
					return;
				}
				continueFor = false;
				if (!Main.m.popup.isStarted) return;
				new StartProgram(cl, program).start();
			}
		}
		else if (field instanceof TextFileField f) {
			Field field1 = program.getField(condition.middle);
			if (field1 == null) throw new IllegalArgumentException();
			if (field1 instanceof StringField f1) {
				BufferedReader br = new BufferedReader(new FileReader(f.path));
				String s;
				while ((s = br.readLine()) != null) {
					if (breakFor) {
						breakFor = false;
						return;
					}
					continueFor = false;
					if (!Main.m.popup.isStarted) return;
					f1.value = s;
					new StartProgram(cl, program).start();
				}
				br.close();
			}
		}
	}
	
}
