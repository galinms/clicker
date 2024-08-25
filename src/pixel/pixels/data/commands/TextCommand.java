package pixel.pixels.data.commands;

import pixel.pixels.Main;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class TextCommand extends Command {
	
	public String text;
	
	public TextCommand(String text, int place, long delay) {
		super(place, delay);
		this.text = text;
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Написать текст"));
		panel.add(new JLabel("Текст: \"" + text + "\""));
		panel.add(new JLabel("Задержка: " + delay));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.textCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.keyBoard.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
		for (String s : text.split("~~~")) {
			if (s.contains("~~")) {
				String[] s2 = s.split("~~");
				int i = Integer.parseInt(s2[1]);
				if (i == 0) robot.enterCommand(s2[0], 0);
				else if (i == 1) robot.commandPress(s2[0]);
				else if (i == 2) robot.commandRelease(s2[0]);
			}
			else {
				robot.enterText(s, 5);
			}
		}
	}
	
}
