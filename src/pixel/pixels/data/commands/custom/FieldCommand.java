package pixel.pixels.data.commands.custom;

import pixel.pixels.Main;
import pixel.pixels.data.Program;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.commands.Commands;

public class FieldCommand extends Command {
	
	public String fieldName;
	public String field = "";
	
	public int intValue;
	public int mode;
	public boolean boolValue;
	public boolean isNum;
	
	
	public FieldCommand(String fieldName, int value, int mode, String field, int place, long delay) {
		
		super(Commands.field, place, delay);
		this.fieldName = fieldName;
		this.intValue = value;
		isNum = true;
		this.mode = mode;
		this.field = field;
		
	}
	public FieldCommand(String fieldName, boolean value, String field, int place, long delay) {
		
		super(Commands.field, place, delay);
		this.fieldName = fieldName;
		this.boolValue = value;
		isNum = false;
		mode = 0;
		this.field = field;
		
	}
	
	@Override
	public void run(Program.MyClass myClass, Program program) {
		Program.Field f = null, f1 = null;
		for (Program.Field f2 : Main.m.popup.program.runFields) {
			if (f == null && f2.name.equals(fieldName)) {
				f = f2;
			}
			if (f1 == null && f2.name.equals(field)) {
				f1 = f2;
			}
		}
		if (f == null) return;
		if (isNum) {
			if (field.isEmpty()) {
				switch (mode) {
					case 0 -> f.intValue = intValue;
					case 1 -> f.intValue += intValue;
					case 2 -> f.intValue -= intValue;
					case 3 -> f.intValue *= intValue;
					case 4 -> f.intValue /= intValue;
				}
			}
			else {
				if (f1 == null) return;
				switch (mode) {
					case 0 -> f.intValue = f1.intValue;
					case 1 -> f.intValue += f1.intValue;
					case 2 -> f.intValue -= f1.intValue;
					case 3 -> f.intValue *= f1.intValue;
					case 4 -> f.intValue /= f1.intValue;
				}
			}
		}
		else {
			if (field.isEmpty()) {
				f.boolValue = boolValue;
			}
			else {
				if (f1 == null) return;
				f.boolValue = f1.boolValue;
			}
		}
	}
	
}
