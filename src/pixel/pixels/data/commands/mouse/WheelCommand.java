package pixel.pixels.data.commands.mouse;

import pixel.pixels.Main;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class WheelCommand extends Command {
	
	public String wheelCount;
	
	public WheelCommand(String wheelCount, int place, long delay) {
		super(place, delay);
		this.wheelCount = wheelCount;
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Кручение колёсика"));
		panel.add(new JLabel("Насколько повернуть: " + wheelCount));
		panel.add(new JLabel("Задержка: " + delay));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.mouseWheelCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.mouseWheel.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
		robot.mouseWheel(replaceFields(wheelCount, program).intValue());
	}
	
}
