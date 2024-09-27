package pixel.pixels.data.program.field;

import pixel.pixels.data.program.Program;

public class StringField extends Field {
	
	public String value;
	
	public StringField(String name, String value) {
		super(name);
		this.value = value;
	}
	
	@Override
	public String getValue() {
		return value;
	}
	
	@Override
	public void addToFieldList(Program program) {
		program.stringFieldList.add(this.clone());
	}
	
	@Override
	public String getNameAsString() {
		return "строковая";
	}
	
	@Override
	public StringField clone() {
		return new StringField(name, value);
	}
	
}
