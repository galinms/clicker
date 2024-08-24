package pixel.pixels;

import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MouseListener implements java.awt.event.MouseListener {
	
	private final List<Function<MouseEvent, Boolean>> mouseClickedListeners = new ArrayList<>();
	private final List<Function<MouseEvent, Boolean>> mousePressedListeners = new ArrayList<>();
	private final List<Function<MouseEvent, Boolean>> mouseReleasedListeners = new ArrayList<>();
	private final List<Function<MouseEvent, Boolean>> mouseEnteredListeners = new ArrayList<>();
	private final List<Function<MouseEvent, Boolean>> mouseExitedListeners = new ArrayList<>();
	
	public MouseListener addMouseClickedListeners(Function<MouseEvent, Boolean> func) {
		mouseClickedListeners.add(func);
		return this;
	}
	public MouseListener addMousePressedListeners(Function<MouseEvent, Boolean> func) {
		mousePressedListeners.add(func);
		return this;
	}
	public MouseListener addMouseReleasedListeners(Function<MouseEvent, Boolean> func) {
		mouseReleasedListeners.add(func);
		return this;
	}
	public MouseListener addMouseEnteredListeners(Function<MouseEvent, Boolean> func) {
		mouseEnteredListeners.add(func);
		return this;
	}
	public MouseListener addMouseExitedListeners(Function<MouseEvent, Boolean> func) {
		mouseExitedListeners.add(func);
		return this;
	}
	
	@Override
	public final void mouseClicked(MouseEvent e) {
		for (var listener : mouseClickedListeners) if (listener.apply(e).equals(false)) return;
	}
	
	@Override
	public final void mousePressed(MouseEvent e) {
		for (var listener : mousePressedListeners) if (listener.apply(e).equals(false)) return;
	}
	
	@Override
	public final void mouseReleased(MouseEvent e) {
		for (var listener : mouseReleasedListeners) if (listener.apply(e).equals(false)) return;
	}
	
	@Override
	public final void mouseEntered(MouseEvent e) {
		for (var listener : mouseEnteredListeners) if (listener.apply(e).equals(false)) return;
	}
	
	@Override
	public final void mouseExited(MouseEvent e) {
		for (var listener : mouseExitedListeners) if (listener.apply(e).equals(false)) return;
	}
	
}
