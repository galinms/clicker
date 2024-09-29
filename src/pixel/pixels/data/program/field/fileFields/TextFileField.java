package pixel.pixels.data.program.field.fileFields;

import pixel.pixels.data.program.Program;
import pixel.pixels.data.program.field.Field;

public class TextFileField extends Field {
	
	public String path;
	
	public TextFileField(String name, String path) {
		super(name);
		this.path = path;
	}
	
	@Override
	public String getValue() {
		return path;
	}
	
	@Override
	public String getNameAsString() {
		return "Текстовый файл";
	}
	
	@Override
	public void addToFieldList(Program program) {
		program.textFileFields.add(this.cloneField());
	}
	
	@Override
	public TextFileField cloneField() {
		return new TextFileField(name, path);
	}
	
}
