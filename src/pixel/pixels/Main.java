package pixel.pixels;

import com.github.kwhat.jnativehook.NativeHookException;

import javax.swing.*;
import java.io.IOException;

public class Main extends JFrame {
	
	public static final Main m = new Main();
	
	public Popup popup;
	
	public static void main(String[] args) throws IOException, NativeHookException {
		m.popup = new Popup();
		m.popup.setVisible(true);
	}
	
}