package pixel.pixels.datas;

import com.google.gson.Gson;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static pixel.pixels.Popup.commands;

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
		public List<Commands.Command> commands;
		public List<Commands.Command> other;
		public List<Commands.MouseClickCommand> mouseClickCommands;
		public List<Commands.TextCommand> textCommands;
		public List<Commands.MouseMoveCommand> mouseMoveCommands;
		public List<Commands.MouseWheelCommand> mouseWheelCommands;
		public List<Commands.CustomCommand> ifCommands;
		public List<Commands.CustomCommand> forCommands;
		public List<Commands.FieldCommand> fieldCommands;
		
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
			pr.classes.add(cl);
		}
		
		for (MyClass cl : pr.classes) {
			cl.commands = new ArrayList<>();
			int i = cl.mouseClickCommands.size() + cl.ifCommands.size() + cl.forCommands.size() + cl.textCommands.size() + cl.mouseWheelCommands.size() + cl.mouseMoveCommands.size() + cl.fieldCommands.size() + cl.other.size();
			for (int ii = 0; ii < i; ii++) cl.commands.add(new Commands.Command("", 5, i));
			for (Commands.MouseMoveCommand cmd : cl.mouseMoveCommands) cl.commands.set(cmd.place, cmd);
			cl.mouseMoveCommands = null;
			for (Commands.MouseWheelCommand cmd : cl.mouseWheelCommands) cl.commands.set(cmd.place, cmd);
			cl.mouseWheelCommands = null;
			for (Commands.MouseClickCommand cmd : cl.mouseClickCommands) cl.commands.set(cmd.place, cmd);
			cl.mouseClickCommands = null;
			for (Commands.TextCommand cmd : cl.textCommands) cl.commands.set(cmd.place, cmd);
			cl.textCommands = null;
			for (Commands.CustomCommand cmd : cl.ifCommands) cl.commands.set(cmd.place, cmd);
			cl.ifCommands = null;
			for (Commands.CustomCommand cmd : cl.forCommands) cl.commands.set(cmd.place, cmd);
			cl.forCommands = null;
			for (Commands.FieldCommand cmd : cl.fieldCommands) cl.commands.set(cmd.place, cmd);
			cl.fieldCommands = null;
			for (Commands.Command cmd : cl.other) cl.commands.set(cmd.place, cmd);
			cl.other = null;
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
			cl.other = new ArrayList<>();
			for (Commands.Command cmd : myClass.commands) {
				if (cmd.name.equals(commands[0])) cl.mouseMoveCommands.add((Commands.MouseMoveCommand) cmd);
				else if (cmd.name.equals(commands[1])) cl.mouseClickCommands.add((Commands.MouseClickCommand) cmd);
				else if (cmd.name.equals(commands[2])) cl.textCommands.add((Commands.TextCommand) cmd);
				else if (cmd.name.equals(commands[3])) cl.mouseWheelCommands.add((Commands.MouseWheelCommand) cmd);
				else if (cmd.name.equals(commands[4])) cl.fieldCommands.add((Commands.FieldCommand) cmd);
				else if (cmd.name.equals("print")) cl.textCommands.add((Commands.TextCommand) cmd);
				else if (cmd.name.equals(commands[6])) cl.ifCommands.add((Commands.CustomCommand) cmd);
				else if (cmd.name.equals(commands[7])) cl.forCommands.add((Commands.CustomCommand) cmd);
				else if (cmd.name.equals(commands[8])) cl.other.add(cmd);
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
