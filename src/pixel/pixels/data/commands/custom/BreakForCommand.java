package pixel.pixels.data.commands.custom;

import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class BreakForCommand extends Command {
	
	public BreakForCommand(int place, long delay) {
		super(place, delay);
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(1, 1));
		panel.add(new JLabel("Прервать выполнение цикла"));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.breakForCommands.add(this);
	}
	
	@Override
	public void run(Program program) {
	
	}
	
}
