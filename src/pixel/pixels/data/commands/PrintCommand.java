package pixel.pixels.data.commands;

import pixel.pixels.Main;
import pixel.pixels.data.Program;

public class PrintCommand extends Command {
	
	public String field;
	
	public PrintCommand(String field, int place, long delay) {
		super(Commands.print, place, delay);
		this.field = field;
	}
	
	@Override
	public void run(Program.MyClass myClass, Program program) {
		for (var f : Main.m.popup.program.runFields) if (f.name.equals(field)) {
			System.out.println(f);
			break;
		}
	}
	
}
