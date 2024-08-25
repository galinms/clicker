package pixel.pixels.data.commands.mouse;

import pixel.pixels.Main;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;

public class ClickCommand extends Command {
	
	public int button;
	public Mode mode;
	public long clickDelay;
	
	public ClickCommand(int button, Mode mode, long clickDelay, int place, long delay) {
		
		super(place, delay);
		this.clickDelay = clickDelay;
		this.button = button;
		this.mode = mode;
		
	}
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		String g = "Пкм";
		if (button == 0) g = "Лкм";
		else if (button == 1) g = "Скм";
		panel.add(new JLabel("Клик мышью"));
		panel.add(new JLabel("Клавиша: " + g));
		panel.add(new JLabel("Задержка: " + delay));
		panel.add(new JLabel("Время нажатия: " + clickDelay));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.mouseClickCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.mouseClick.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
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
