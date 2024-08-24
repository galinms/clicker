package pixel.pixels.data.commands.mouse;

import pixel.pixels.data.Program;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;

public class WheelCommand extends Command {
	
	public int wheelCount;
	
	public WheelCommand(int wheelCount, int place, long delay) {
		super(Commands.mouseWheel, place, delay);
		this.wheelCount = wheelCount;
	}
	
	@Override
	public void run(Program.MyClass myClass, Program program) {
		robot.mouseWheel(wheelCount);
	}
	
}
