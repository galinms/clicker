package pixel.pixels.data.commands.custom;

import pixel.pixels.StartProgram;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class BreakForCommand extends Command {
	
	boolean isContinue = false;
	
	public BreakForCommand(boolean isContinue, int place, long delay) {
		super(place, delay);
		this.isContinue = isContinue;
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(1, 1));
		if (isContinue) panel.add(new JLabel("Прервать выполнение итерации"));
		else panel.add(new JLabel("Прервать выполнение цикла"));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.breakForCommands.add(this);
	}
	
	@Override
	public void run(Program program) {
		if (isContinue) StartProgram.continueFor = true;
		else StartProgram.breakFor = true;
	}
	
}
