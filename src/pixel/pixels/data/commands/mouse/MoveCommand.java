package pixel.pixels.data.commands.mouse;

import pixel.pixels.data.Program;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;

import java.util.ArrayList;
import java.util.List;

public class MoveCommand extends Command {
	
	public MoveCommand(List<Point> cords, short speed, ClickCommand mouse, int place, long delay) {
		
		super(Commands.mouseMove, place, delay);
		this.cords = new ArrayList<>(cords);
		this.speed = speed;
		this.mouse = mouse;
		
	}
	
	public List<Point> cords;
	public short speed;
	public ClickCommand mouse;
	
	@Override
	public void run(Program.MyClass myClass, Program program) {
		for (Point p : cords) robot.mouseMove(p.x, p.y, mouse.mode != ClickCommand.Mode.click, mouse.button, speed, p.delay);
	}
	
}
