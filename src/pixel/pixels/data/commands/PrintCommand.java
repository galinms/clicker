package pixel.pixels.data.commands;

import pixel.pixels.Main;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Level;

public class PrintCommand extends Command {
	
	public String field;
	
	public PrintCommand(String field, int place, long delay) {
		super(place, delay);
		this.field = field;
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 1));
		panel.add(new JLabel("print"));
		panel.add(new JLabel(field));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.printCommands.add(this);
	}
	
	@Override
	public void run(Program program) {
		for (var f : Main.m.popup.program.runFields) if (f.name.equals(field)) {
			logger.log(Level.INFO, "{0}", f);
			break;
		}
	}
	
}
