package pixel.pixels.data.program.field;

import pixel.pixels.data.program.Program;

public class IntField extends Field {
	
	public int value;
	
	public IntField(String name, int value) {
		super(name);
		this.value = value;
	}
	
	@Override
	public Integer getValue() {
		return value;
	}
	
	@Override
	public String getNameAsString() {
		return "числовая";
	}
	
	@Override
	public void addToFieldList(Program program) {
		program.intFields.add(this.cloneField());
	}
	
	@Override
	public void change(String condition, String value, Program program) {
		switch (condition) {
			case "+=" -> this.value += replaceFields(value, program).intValue();
			case "-=" -> this.value -= replaceFields(value, program).intValue();
			case "*=" -> this.value *= replaceFields(value, program).intValue();
			case "/=" -> this.value /= replaceFields(value, program).intValue();
			default -> this.value = replaceFields(value, program).intValue();
		}
	}
	
	@Override
	public boolean compare(Object value, String mode) {
		if (value instanceof String v) {
			try {
				value = Integer.parseInt(v);
			} catch (NumberFormatException ignored) {
				return false;
			}
		}
		if (value instanceof Integer v) {
			return switch (mode) {
				case "<" -> this.value < v;
				case ">" -> this.value > v;
				case "<=" -> this.value <= v;
				case ">=" -> this.value >= v;
				default -> this.value == v;
			};
		}
		return false;
	}
	
	@Override
	public IntField cloneField() {
		return new IntField(name, value);
	}
	
}
