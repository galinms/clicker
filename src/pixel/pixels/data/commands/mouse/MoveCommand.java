package pixel.pixels.data.commands.mouse;

import pixel.pixels.Main;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MoveCommand extends Command {
	
	public MoveCommand(List<Point> cords, short speed, ClickCommand mouse, int place, long delay) {
		
		super(place, delay);
		this.cords = new ArrayList<>(cords);
		this.speed = speed;
		this.mouse = mouse;
		
	}
	
	public List<Point> cords;
	public short speed;
	public ClickCommand mouse;
	
	@Override
	public void gui(JPanel panel) {
		panel.setLayout(new GridLayout(2, 2));
		panel.add(new JLabel("Движение мышью"));
		panel.add(new JLabel("Скорость движения: " + speed));
		panel.add(new JLabel("Задержка: " + delay));
		if (mouse.mode == ClickCommand.Mode.click) panel.add(new JLabel("Мышь: без зажатия"));
		else if (mouse.button == 0) panel.add(new JLabel("Мышь: Лкм"));
		else panel.add(new JLabel("Мышь: " + (mouse.button == 1 ? "Скм" : "Пкм")));
	}
	
	@Override
	public void addToCommandList(MyClass myClass) {
		myClass.mouseMoveCommands.add(this);
	}
	
	@Override
	public void changeElement() {
		Main.m.popup.mouseMove.setVisible(this);
	}
	
	@Override
	public void run(Program program) {
		for (Point p : cords)
			robot.mouseMove(replaceFields(p.cords.getX(), program).intValue(), replaceFields(p.cords.getY(), program).intValue(), mouse.mode != ClickCommand.Mode.click, mouse.button, speed, p.delay);
	}
	
}
