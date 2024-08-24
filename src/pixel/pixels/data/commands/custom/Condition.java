package pixel.pixels.data.commands.custom;

public class Condition {
	
	public String left;
	public String middle;
	public String right;
	
	public Condition(String left, String middle, String right) {
		
		this.left = left;
		this.middle = middle;
		this.right = right;
		
	}
	
	@Override
	public String toString() {
		return "Condition{" + "left='" + left + '\'' + ", middle='" + middle + '\'' + ", right='" + right + '\'' + '}';
	}
	
}
