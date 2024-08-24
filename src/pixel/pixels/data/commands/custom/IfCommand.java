package pixel.pixels.data.commands.custom;

import pixel.pixels.StartProgram;
import pixel.pixels.data.Program;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;

import java.awt.*;

public class IfCommand extends Command {
	
	public Condition condition;
	public String programName;
	
	public IfCommand(Condition condition, String programName, int place, long delay) {
		super(Commands.customIf, place, delay);
		this.condition = condition;
		this.programName = programName;
	}
	
	@Override
	public void run(Program.MyClass myClass, Program program) {
		try {
			doRun(program);
		} catch (AWTException e) {
			throw new RuntimeException(e);
		}
	}
	
	private void doRun(Program program) throws AWTException {
		Program.MyClass cl = null;
		for (Program.MyClass cl1 : program.classes)
			if (programName.equals(cl1.name)) {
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
