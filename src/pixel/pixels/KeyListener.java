package pixel.pixels;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class KeyListener implements java.awt.event.KeyListener {
	
	private final List<Function<KeyEvent, Boolean>> keyTypedListeners = new ArrayList<>();
	private final List<Function<KeyEvent, Boolean>> keyPressedListeners = new ArrayList<>();
	private final List<Function<KeyEvent, Boolean>> keyReleasedListeners = new ArrayList<>();
	
	public KeyListener addKeyTypedListener(Function<KeyEvent, Boolean> listener) {
		if (listener == null) throw new NullPointerException();
		keyTypedListeners.add(listener);
		return this;
	}
	public KeyListener addKeyPressedListener(Function<KeyEvent, Boolean> listener) {
		if (listener == null) throw new NullPointerException();
		keyPressedListeners.add(listener);
		return this;
	}
	public KeyListener addKeyReleasedListener(Function<KeyEvent, Boolean> listener) {
		if (listener == null) throw new NullPointerException();
		keyReleasedListeners.add(listener);
		return this;
	}
	
	@Override
	public final void keyTyped(KeyEvent e) {
		for (var l : keyTypedListeners) if (l.apply(e).equals(false)) return;
	}
	
	@Override
	public final void keyPressed(KeyEvent e) {
		for (var l : keyPressedListeners) if (l.apply(e).equals(false)) return;
	}
	
	@Override
	public final void keyReleased(KeyEvent e) {
		for (var l : keyReleasedListeners) if (l.apply(e).equals(false)) return;
	}
	
}
