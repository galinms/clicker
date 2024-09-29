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
		program.stringFieldList.add(this.cloneField());
	}
	
	@Override
	public String getNameAsString() {
		return "строковая";
	}
	
	@Override
	public boolean compare(Object value, String mode) {
		if (value instanceof String s) {
			return switch (mode) {
				case "<" -> s.length() < this.value.length();
				case ">" -> s.length() > this.value.length();
				case "<=" -> s.length() <= this.value.length();
				case ">=" -> s.length() >= this.value.length();
				default -> s.equals(this.value);
			};
		}
		return false;
	}
	
	@Override
	public void change(String condition, String value, Program program) {
		switch (condition) {
			case "+=" -> this.value += value;
			case "-=" -> this.value = this.value.replaceFirst(value, "");
			default -> {
				for (var f : program.runFields) value = value.replaceAll("~~" + f.name + "~~", f.getValue().toString());
				this.value = value;
			}
		}
	}
	
	@Override
	public StringField cloneField() {
		return new StringField(name, value);
	}
	
}
