package pixel.pixels.data.commands;

import com.fathzer.soft.javaluator.DoubleEvaluator;
import com.yellog.Robot;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;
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
	
	public long delay;
	public int place;
	
	public Command(int place, long delay) {
		
		this.place = place;
		this.delay = delay;
		
	}
	
	public void run(Program program) {}
	
	public void gui(JPanel panel) {}
	
	public void addToCommandList(MyClass myClass) {}
	
	public void changeElement() {}
	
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
		return "Command{name = '" + getClass().getSimpleName() + "', delay = '" + delay + "', place = '" + place + "'}";
	}
	
	protected final int replaceFields(String s, Program program) {
		for (var f : program.runFields) s = s.replaceAll("~~" + f.name + "~~", f.getValue().toString());
		return new DoubleEvaluator().evaluate(s).intValue();
	}
	
}
