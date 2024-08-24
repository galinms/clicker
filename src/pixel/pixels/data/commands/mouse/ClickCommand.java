package pixel.pixels.data.commands.mouse;

import pixel.pixels.data.Program;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;

public class ClickCommand extends Command {
	
	public int button;
	public Mode mode;
	public long clickDelay;
	
	public ClickCommand(int button, Mode mode, long clickDelay, int place, long delay) {
		
		super(Commands.mouseClick, place, delay);
		this.clickDelay = clickDelay;
		this.button = button;
		this.mode = mode;
		
	}
	
	@Override
	public void run(Program.MyClass myClass, Program program) {
		switch (mode) {
			case click -> robot.mouseClick(button, clickDelay);
			case down -> robot.mousePress(button);
			case up -> robot.mouseRelease(button);
		}
	}
	
	public enum Mode {
		
		click,
		down,
		up
		
	}
	
}
