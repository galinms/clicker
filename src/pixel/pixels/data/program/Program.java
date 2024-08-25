package pixel.pixels.data.program;

import com.google.gson.Gson;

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
