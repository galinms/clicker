package pixel.pixels;

import com.myCompany.name.Robot;
import pixel.pixels.datas.Commands.*;
import pixel.pixels.datas.Program;
import pixel.pixels.datas.Program.MyClass;

import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import static pixel.pixels.Popup.commands;

public class StartProgram extends Robot {
	
	private final MyClass myClass;
	private final Program program;
	
	
	private final Logger logger = Logger.getLogger(getClass().getName());
	
	private static boolean breakFor = false;
	private boolean breakForL = false;
	
	public StartProgram(MyClass cl, Program program) throws AWTException {
		myClass = cl;
		this.program = program;
	}
	
	public void start() {
		if (myClass.commands.isEmpty()) return;
		Thread th = new Thread(() -> {
			long start = System.currentTimeMillis();
			for (Command c : myClass.commands) {
				if (!Main.m.popup.isStarted) return;
				if (breakForL) return;
				try {
					divideInProgram(c);
				} catch (AWTException e) {
					throw new RuntimeException(e);
				}
			}
			if (myClass.name.equals("main")) {
				Main.m.popup.isStarted = false;
				logger.log(Level.INFO, "{0}", System.currentTimeMillis() - start);
			}
		});
		
		if (myClass.thread) {
			th.setDaemon(true);
			th.start();
		}
		else th.run();
	}
	
	private void divideInProgram(Command command) throws AWTException {
		sleep(command.delay);
		if (command.name.equals(commands[0])) {
			MouseMoveCommand cmd = (MouseMoveCommand) command;
			for (MouseMoveCommand.Point p : cmd.cords) {
				mouseMove(p.x, p.y, cmd.mouse.mode > 0, cmd.mouse.button, cmd.speed, p.delay);
			}
		}
		else if (command.name.equals(commands[1])) {
			MouseClickCommand cmd = (MouseClickCommand) command;
			switch (cmd.mode) {
				case 0: {
					mouseClick(cmd.button, cmd.clickDelay);
					break;
				}
				case 1: {
					mousePress(cmd.button);
					break;
				}
				case 2: {
					mouseRelease(cmd.button);
					break;
				}
			}
		}
		else if (command.name.equals(commands[2])) {
			TextCommand cmd = (TextCommand) command;
			text(cmd.text);
		}
		else if (command.name.equals(commands[3])) {
			MouseWheelCommand cmd = (MouseWheelCommand) command;
			mouseWheel(cmd.count);
		}
		else if (command.name.equals(commands[4])) {
			FieldCommand cmd = (FieldCommand) command;
			Program.Field f = null, f1 = null;
			for (Program.Field f2 : Main.m.popup.program.runFields) {
				if (f == null && f2.name.equals(cmd.fieldName)) {
					f = f2;
				}
				if (f1 == null && f2.name.equals(cmd.field)) {
					f1 = f2;
				}
			}
			if (f == null) return;
			if (cmd.isNum) {
				if (cmd.field.isEmpty()) {
					switch (cmd.mode) {
						case 0 -> f.intValue = cmd.intValue;
						case 1 -> f.intValue += cmd.intValue;
						case 2 -> f.intValue -= cmd.intValue;
						case 3 -> f.intValue *= cmd.intValue;
						case 4 -> f.intValue /= cmd.intValue;
					}
				}
				else {
					if (f1 == null) return;
					switch (cmd.mode) {
						case 0 -> f.intValue = f1.intValue;
						case 1 -> f.intValue += f1.intValue;
						case 2 -> f.intValue -= f1.intValue;
						case 3 -> f.intValue *= f1.intValue;
						case 4 -> f.intValue /= f1.intValue;
					}
				}
			}
			else {
				if (cmd.field.isEmpty()) {
					f.boolValue = cmd.boolValue;
				}
				else {
					if (f1 == null) return;
					f.boolValue = f1.boolValue;
				}
			}
		}
		else if (command.name.equals(commands[6])) {
			CustomCommand cmd = (CustomCommand) command;
			customIf(cmd.condition, cmd.programName);
		}
		else if (command.name.equals(commands[7])) {
			CustomCommand cmd = (CustomCommand) command;
			customFor(cmd.condition, cmd.programName);
		}
		else if (command.name.equals(commands[8])) {
			breakFor = true;
			breakForL = true;
		}
		else if (command.name.equals("print")) {
			TextCommand cmd = (TextCommand) command;
			for (Program.Field f : program.runFields) if (f.name.equals(cmd.text)) {
				System.out.println(f.name + ": " + (f.isNum ? f.intValue : f.boolValue));
				break;
			}
		}
	}
	
	private void text(String text) {
		for (String s : text.split("~~~")) {
			if (s.contains("~~")) {
				String[] s2 = s.split("~~");
				int i = Integer.parseInt(s2[1]);
				if (i == 0) enterCommand(s2[0], 0);
				else if (i == 1) commandPress(s2[0]);
				else if (i == 2) commandRelease(s2[0]);
			}
			else {
				enterText(s, 5);
			}
		}
	}
	
	private void customIf(CustomCommand.Condition condition, String className) throws AWTException {
		MyClass cl = null;
		for (MyClass cl1 : program.classes)
			if (className.equals(cl1.name)) {
				cl = cl1;
				break;
			}
		if (cl == null) throw new IllegalArgumentException();
		if (condition.right.isEmpty() && condition.middle.isEmpty()) {
			if (condition.left.equals("true") || condition.left.equals("1")) new StartProgram(cl, program).start();
			Program.Field f = program.getField(condition.left);
			if (!f.isNum && f.boolValue) new StartProgram(cl, program).start();
		}
		else {
			Program.Field f = program.getField(condition.left), f1 = program.getField(condition.right);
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
	
	private void customFor(CustomCommand.Condition condition, String className) throws AWTException {
		MyClass cl = null;
		for (MyClass cl1 : program.classes)
			if (className.equals(cl1.name)) {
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
	
	private boolean isInt(String s) {
		try {
			Integer.parseInt(s);
			return true;
		} catch (NumberFormatException ex) {
			return false;
		}
	}
	
}