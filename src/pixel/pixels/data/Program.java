package pixel.pixels.data;

import com.google.gson.Gson;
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

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Program {
	
	public List<MyClass> classes = new ArrayList<>();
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
		
		private MyClass toSave() {
			MyClass myClass = new MyClass(name, thread);
			for (var cmd : commands) cmd.addToCommandList(myClass);
			return myClass;
		}
		private MyClass afterLoad() {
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
			return "Field{Name = '" + name + "'; Value = '" + (isNum ? intValue : boolValue) + "'}";
		}
		
	}
	
	public static Program read(String filePath, String fileName) throws FileNotFoundException {
		File file = new File(filePath + fileName);
		if (!file.exists()) {
			logger.log(Level.WARNING, "Не удалось найти файл");
			throw new IllegalArgumentException(filePath + fileName);
		}
		Program program = new Gson().fromJson(new FileReader(file), Program.class);
		if (program == null) {
			program = new Program();
			program.classes = new ArrayList<>();
			program.fileName = fileName;
			program.filePath = filePath;
			program.classes.add(new MyClass("main", true));
		}
		
		Program pr = new Program();
		pr.classes = new ArrayList<>();
		pr.fileName = program.fileName;
		pr.filePath = program.filePath;
		pr.fields = program.fields;
		
		for (MyClass cl : program.classes) pr.classes.add(cl.afterLoad());
		
		return pr;
	}
	
	public static void write(Program program) throws IOException {
		Program save = new Program();
		save.fileName = program.fileName;
		save.filePath = program.filePath;
		save.fields = program.fields;
		save.runFields = null;
		for (MyClass myClass : program.classes) save.classes.add(myClass.toSave());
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
