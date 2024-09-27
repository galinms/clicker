package pixel.pixels.data.commands.mouse;

import com.yellog.vector.vector2.Vector2S;

public class Point {
	
	public Point(Vector2S cords, long delay) {
		
		this.cords = cords;
		this.delay = delay;
		
	}
	
	public Vector2S cords;
	public long delay;
	
}
