package pixel.pixels.data.program;

import com.google.gson.Gson;
import pixel.pixels.data.program.field.BoolField;
import pixel.pixels.data.program.field.Field;
import pixel.pixels.data.program.field.IntField;
import pixel.pixels.data.program.field.StringField;
import pixel.pixels.data.program.field.fileFields.ImageFileField;
import pixel.pixels.data.program.field.fileFields.TextFileField;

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
	
	public List<IntField> intFields = new ArrayList<>();
	public List<BoolField> boolFields = new ArrayList<>();
	public List<StringField> stringFieldList = new ArrayList<>();
	public List<TextFileField> textFileFields = new ArrayList<>();
	public List<ImageFileField> imageFileFields = new ArrayList<>();
	
	@Override
	public String toString() {
		return "Program{" + "fileName='" + fileName + '\'' + ", filePath='" + filePath + '\'' + '}';
	}
	
	private static final Logger logger = Logger.getLogger(Program.class.getName());
	
	public void setRunFields() {
		runFields = new ArrayList<>();
		fields.forEach(f -> runFields.add(f.cloneField()));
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
		
		pr.fields.addAll(program.intFields);
		pr.fields.addAll(program.boolFields);
		pr.fields.addAll(program.stringFieldList);
		pr.fields.addAll(program.textFileFields);
		pr.fields.addAll(program.imageFileFields);
		
		for (MyClass cl : program.classes) pr.classes.add(cl.afterLoad());
		
		return pr;
	}
	
	public static void write(Program program) throws IOException {
		Program save = new Program();
		save.fileName = program.fileName;
		save.filePath = program.filePath;
		save.fields = null;
		save.runFields = null;
		for (MyClass myClass : program.classes) save.classes.add(myClass.toSave());
		for (Field f : program.fields) f.addToFieldList(save);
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
