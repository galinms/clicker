package pixel.pixels.data;

import com.google.gson.Gson;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;
import pixel.pixels.data.commands.PrintCommand;
import pixel.pixels.data.commands.TextCommand;
import pixel.pixels.data.commands.custom.FieldCommand;
import pixel.pixels.data.commands.custom.ForCommand;
import pixel.pixels.data.commands.custom.IfCommand;
import pixel.pixels.data.commands.mouse.ClickCommand;
import pixel.pixels.data.commands.mouse.MoveCommand;
import pixel.pixels.data.commands.mouse.WheelCommand;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Program {
	
	public List<MyClass> classes;
	public String fileName;
	public String filePath;
	public List<Field> fields = new ArrayList<>();
	public List<Field> runFields = new ArrayList<>();
	
	private static final Logger logger = Logger.getLogger(Program.class.getName());
	
	public void setRunFields() {
		runFields = new ArrayList<>();
		fields.forEach(f -> runFields.add(new Field(f.name, f.intValue, f.boolValue, f.isNum)));
	}
	
	public Field getField(String name) {
		for (Field f : runFields) if (f.name.equals(name)) return f;
		return null;
	}
	
	public static class MyClass {
		
		public boolean thread;
		public String name;
		public List<Command> commands;
		public List<Command> other;
		public List<ClickCommand> mouseClickCommands;
		public List<TextCommand> textCommands;
		public List<MoveCommand> mouseMoveCommands;
		public List<WheelCommand> mouseWheelCommands;
		public List<IfCommand> ifCommands;
		public List<ForCommand> forCommands;
		public List<FieldCommand> fieldCommands;
		public List<PrintCommand> printCommands;
		
	}
	
	public static class Field {
		
		public Field(String name, int intValue, boolean boolValue, boolean isNum) {
			
			this.name = name;
			this.intValue = intValue;
			this.boolValue = boolValue;
			this.isNum = isNum;
			
		}
		
		public String name;
		public int intValue;
		public boolean boolValue;
		public boolean isNum;
		
		@Override
		public String toString() {
			return "Field{Name='" + name + "'; Value='" + (isNum ? intValue : boolValue) + "'}";
		}
		
	}
	
	public static Program read(String filePath, String fileName) throws FileNotFoundException {
		File file = new File(filePath + fileName);
		if (!file.exists()) {
			logger.log(Level.WARNING, "Не удалось найти файл");
			throw new IllegalArgumentException(filePath + fileName);
		}
		Program pr = new Gson().fromJson(new FileReader(file), Program.class);
		if (pr == null) {
			pr = new Program();
			pr.classes = new ArrayList<>();
			pr.fileName = fileName;
			pr.filePath = filePath;
			MyClass cl = new MyClass();
			cl.name = "main";
			cl.thread = true;
			cl.mouseClickCommands = new ArrayList<>();
			cl.mouseMoveCommands = new ArrayList<>();
			cl.mouseWheelCommands = new ArrayList<>();
			cl.textCommands = new ArrayList<>();
			cl.ifCommands = new ArrayList<>();
			cl.forCommands = new ArrayList<>();
			cl.fieldCommands = new ArrayList<>();
			cl.other = new ArrayList<>();
			cl.printCommands = new ArrayList<>();
			pr.classes.add(cl);
		}
		
		for (MyClass cl : pr.classes) {
			cl.commands = new ArrayList<>();
			int i = cl.mouseClickCommands.size() + cl.ifCommands.size() + cl.forCommands.size() + cl.textCommands.size() + cl.mouseWheelCommands.size() + cl.mouseMoveCommands.size() + cl.fieldCommands.size() + cl.other.size() + cl.printCommands.size();
			for (int ii = 0; ii < i; ii++) cl.commands.add(new Command(Commands.none, 5, i));
			for (MoveCommand cmd : cl.mouseMoveCommands) cl.commands.set(cmd.place, cmd);
			cl.mouseMoveCommands = null;
			for (WheelCommand cmd : cl.mouseWheelCommands) cl.commands.set(cmd.place, cmd);
			cl.mouseWheelCommands = null;
			for (ClickCommand cmd : cl.mouseClickCommands) cl.commands.set(cmd.place, cmd);
			cl.mouseClickCommands = null;
			for (TextCommand cmd : cl.textCommands) cl.commands.set(cmd.place, cmd);
			cl.textCommands = null;
			for (IfCommand cmd : cl.ifCommands) cl.commands.set(cmd.place, cmd);
			cl.ifCommands = null;
			for (ForCommand cmd : cl.forCommands) cl.commands.set(cmd.place, cmd);
			cl.forCommands = null;
			for (FieldCommand cmd : cl.fieldCommands) cl.commands.set(cmd.place, cmd);
			cl.fieldCommands = null;
			for (Command cmd : cl.other) cl.commands.set(cmd.place, cmd);
			cl.other = null;
			for (var cmd : cl.printCommands) cl.commands.set(cmd.place, cmd);
			cl.printCommands = null;
		}
		
		return pr;
	}
	
	public static void write(Program program) throws IOException {
		Program save = new Program();
		save.fileName = program.fileName;
		save.filePath = program.filePath;
		save.classes = new ArrayList<>();
		save.fields = program.fields;
		save.runFields = null;
		for (MyClass myClass : program.classes) {
			MyClass cl = new MyClass();
			cl.name = myClass.name;
			cl.thread = myClass.thread;
			cl.mouseMoveCommands = new ArrayList<>();
			cl.mouseWheelCommands = new ArrayList<>();
			cl.mouseClickCommands = new ArrayList<>();
			cl.textCommands = new ArrayList<>();
			cl.ifCommands = new ArrayList<>();
			cl.forCommands = new ArrayList<>();
			cl.fieldCommands = new ArrayList<>();
			cl.printCommands = new ArrayList<>();
			cl.other = new ArrayList<>();
			for (Command cmd : myClass.commands) {
				switch (cmd.commandName) {
					case mouseMove -> {
						cl.mouseMoveCommands.add((MoveCommand) cmd);
					}
					case mouseClick -> {
						cl.mouseClickCommands.add((ClickCommand) cmd);
					}
					case mouseWheel -> {
						cl.mouseWheelCommands.add((WheelCommand) cmd);
					}
					case keyBoard -> {
						cl.textCommands.add((TextCommand) cmd);
					}
					case field -> {
						cl.fieldCommands.add((FieldCommand) cmd);
					}
					case customIf -> {
						cl.ifCommands.add((IfCommand) cmd);
					}
					case customFor -> {
						cl.forCommands.add((ForCommand) cmd);
					}
					case breakFor -> {
						cl.other.add(cmd);
					}
					case none -> {
					}
					case print -> cl.printCommands.add((PrintCommand) cmd);
				}
			}
			save.classes.add(cl);
		}
		File file = new File(program.filePath + program.fileName);
		if (!file.exists() && !file.createNewFile()) {
			logger.log(Level.WARNING, "Не удалось создать файл");
			throw new IOException();
		}
		FileWriter fw = new FileWriter(file);
		fw.append(new Gson().toJson(save));
		fw.close();
	}
	
}
