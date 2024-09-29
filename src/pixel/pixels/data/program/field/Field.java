package pixel.pixels.data.program.field;

import com.fathzer.soft.javaluator.DoubleEvaluator;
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
	
	public void change(String condition, String value, Program program) {}
	
	public boolean compare(Object value, String mode) {
		return false;
	}
	
	public Field cloneField() {
		return new Field(name);
	}
	
	protected final Double replaceFields(String s, Program program) {
		for (var f : program.runFields) s = s.replaceAll("~~" + f.name + "~~", f.getValue().toString());
		return new DoubleEvaluator().evaluate(s);
	}
	
}
