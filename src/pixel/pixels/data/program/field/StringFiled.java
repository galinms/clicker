package pixel.pixels.data.program.field;

import pixel.pixels.data.program.Program;

public class StringFiled extends Field {
	
	public String value;
	
	public StringFiled(String name, String value) {
		super(name);
		this.value = value;
	}
	
	@Override
	public String getValue() {
		return value;
	}
	
	@Override
	public void addToFieldList(Program program) {
		program.stringFiledList.add(this.clone());
	}
	
	@Override
	public String getNameAsString() {
		return "строковая";
	}
	
	@Override
	public StringFiled clone() {
		return new StringFiled(name, value);
	}
	
}
