package pixel.pixels.data.commands.custom;

import pixel.pixels.StartProgram;
import pixel.pixels.data.Program;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;

import java.awt.*;

import static pixel.pixels.StartProgram.breakFor;

public class ForCommand extends Command {
	
	public Condition condition;
	public String programName;
	
	public ForCommand(Condition condition, String programName, int place, long delay) {
		super(Commands.customFor, place, delay);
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
	
	public void doRun(Program program) throws AWTException {
		Program.MyClass cl = null;
		for (Program.MyClass cl1 : program.classes)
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
