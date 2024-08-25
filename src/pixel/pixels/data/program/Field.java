package pixel.pixels.data.program;

public class Field {
	
	public Field(String name, int intValue, boolean boolValue, boolean isNum) {
		
		this.name = name;
		this.intValue = intValue;
		this.boolValue = boolValue;
		this.isNum = isNum;
		
	}
	
	public String name;
	public int intValue;
	public boolean boolValue;
	public boolean isNum;
	
	@Override
	public String toString() {
		return "Field{Name = '" + name + "'; Value = '" + (isNum ? intValue : boolValue) + "'}";
	}
	
}
