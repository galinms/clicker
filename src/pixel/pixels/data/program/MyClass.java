package pixel.pixels.data.program;

import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.PrintCommand;
import pixel.pixels.data.commands.TextCommand;
import pixel.pixels.data.commands.custom.BreakForCommand;
import pixel.pixels.data.commands.custom.FieldCommand;
import pixel.pixels.data.commands.custom.ForCommand;
import pixel.pixels.data.commands.custom.IfCommand;
import pixel.pixels.data.commands.mouse.ClickCommand;
import pixel.pixels.data.commands.mouse.MoveCommand;
import pixel.pixels.data.commands.mouse.WheelCommand;

import java.util.ArrayList;
import java.util.List;

public class MyClass {
	
	public String name;
	public boolean thread;
	public List<Command> commands;
	public List<MoveCommand> mouseMoveCommands = new ArrayList<>();
	public List<ClickCommand> mouseClickCommands = new ArrayList<>();
	public List<WheelCommand> mouseWheelCommands = new ArrayList<>();
	public List<TextCommand> textCommands = new ArrayList<>();
	public List<IfCommand> ifCommands = new ArrayList<>();
	public List<ForCommand> forCommands = new ArrayList<>();
	public List<BreakForCommand> breakForCommands = new ArrayList<>();
	public List<FieldCommand> fieldCommands = new ArrayList<>();
	public List<PrintCommand> printCommands = new ArrayList<>();
	
	public MyClass(String name, boolean thread) {
		this.name = name;
		this.thread = thread;
	}
	
	MyClass toSave() {
		MyClass myClass = new MyClass(name, thread);
		for (var cmd : commands) cmd.addToCommandList(myClass);
		return myClass;
	}
	MyClass afterLoad() {
		MyClass myClass = new MyClass(name, thread);
		myClass.commands = new ArrayList<>();
		int count = mouseMoveCommands.size() +
				mouseClickCommands.size() +
				mouseWheelCommands.size() +
				textCommands.size() +
				ifCommands .size() +
				forCommands.size() +
				breakForCommands.size() +
				fieldCommands.size() +
				printCommands.size();
		for (var i = 0; i < count; i++) myClass.commands.add(new Command(0, 0));
		for (var cmd : mouseMoveCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : mouseClickCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : mouseWheelCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : textCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : ifCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : forCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : breakForCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : fieldCommands) myClass.commands.set(cmd.place, cmd);
		for (var cmd : printCommands) myClass.commands.set(cmd.place, cmd);
		return myClass;
	}
	
	@Override
	public String toString() {
		return "MyClass{" + "name='" + name + '\'' + ", thread=" + thread + '}';
	}
	
}
