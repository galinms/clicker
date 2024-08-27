package pixel.pixels.data.program.field;

import pixel.pixels.data.program.Program;

public class BoolField extends Field {
	
	public boolean value;
	
	public BoolField(String name, boolean value) {
		super(name);
		this.value = value;
	}
	
	@Override
	public Boolean getValue() {
		return value;
	}
	
	@Override
	public String getNameAsString() {
		return "логическая";
	}
	
	@Override
	public void addToFieldList(Program program) {
		program.boolFields.add(this.clone());
	}
	
	@Override
	public void change(Object value, int mode) {
		if (value instanceof String v) value = Boolean.parseBoolean(v);
		if (value instanceof Boolean v) this.value = v;
	}
	
	@Override
	public boolean compare(Object value, String mode) {
		if (value instanceof String v) value = Boolean.parseBoolean(v);
		if (value instanceof Boolean v) return this.value == v;
		return false;
	}
	
	@Override
	public BoolField clone() {
		return new BoolField(name, value);
	}
	
}
