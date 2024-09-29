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
		program.boolFields.add(this.cloneField());
	}
	
	@Override
	public void change(String condition, String value, Program program) {
		this.value = switch (condition) {
			case "!=", "~=", "=!", "=~" -> !Boolean.parseBoolean(value);
			default -> Boolean.parseBoolean(value);
		};
	}
	
	@Override
	public boolean compare(Object value, String mode) {
		if (value instanceof String v) value = Boolean.parseBoolean(v);
		if (value instanceof Boolean v) return this.value == v;
		return false;
	}
	
	@Override
	public BoolField cloneField() {
		return new BoolField(name, value);
	}
	
}
