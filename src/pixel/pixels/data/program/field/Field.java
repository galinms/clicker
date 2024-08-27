package pixel.pixels.data.program.field;

import pixel.pixels.data.program.Program;

public class Field {
	
	public Field(String name) {
		this.name = name;
	}
	
	public String name;
	
	@Override
	public String toString() {
		return "Field{Name = '" + name + "'; Value = '" + getValue() + "'}";
	}
	
	public Object getValue() {
		return null;
	}
	
	public String getNameAsString() {
		return "";
	}
	
	public void addToFieldList(Program program) {}
	
	public void change(Object value, int mode) {}
	
	public boolean compare(Object value, String mode) {
		return false;
	}
	
	public Field clone() {
		return new Field(name);
	}
	
}
