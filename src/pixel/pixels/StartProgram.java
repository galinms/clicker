package pixel.pixels;

import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import static com.yellog.Robot.sleep;

public class StartProgram {
	
	private final MyClass myClass;
	private final Program program;
	
	private final Logger logger = Logger.getLogger(getClass().getName());
	
	public static boolean breakFor = false;
	public static boolean continueFor = false;
	
	public StartProgram(MyClass cl, Program program) throws AWTException {
		myClass = cl;
		this.program = program;
	}
	
	public void start() {
		if (myClass.commands.isEmpty()) return;
		var th = new Thread(() -> {
			var start = System.currentTimeMillis();
			for (Command c : myClass.commands) {
				if (!Main.m.popup.isStarted) return;
				if (breakFor || continueFor) return;
				sleep(c.delay);
				c.run(program);
			}
			if (myClass.name.equals("main")) {
				Main.m.popup.isStarted = false;
				logger.log(Level.INFO, "{0}", System.currentTimeMillis() - start);
			}
		});
		
		if (myClass.thread) {
			th.setDaemon(true);
			th.start();
		}
		else th.run();
	}
	
}