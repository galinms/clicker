package pixel.pixels.data.commands;

import com.myCompany.name.Robot;
import pixel.pixels.data.Program;

import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Command {
	
	protected static final Logger logger = Logger.getLogger(Command.class.getName());
	protected static final Robot robot;
	
	static {
		try {
			robot = new Robot();
		} catch (AWTException e) {
			throw new RuntimeException(e);
		}
	}
	
	public Commands commandName;
	public long delay;
	public int place;
	
	public Command(Commands commandName, int place, long delay) {
		
		this.commandName = commandName;
		this.place = place;
		this.delay = delay;
		
	}
	
	public void run(Program.MyClass myClass, Program program) {
		logger.log(Level.WARNING, "{0} - неизвестная комманда", commandName);
	}
	
	protected boolean isInt(String s) {
		try {
			Integer.parseInt(s);
			return true;
		} catch (NumberFormatException ex) {
			return false;
		}
	}
	
	@Override
	public String toString() {
		return "Command{" + "commandName=" + commandName + ", delay=" + delay + ", place=" + place + '}';
	}
	
}
