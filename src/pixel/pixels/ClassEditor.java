package pixel.pixels;

import pixel.pixels.data.Program;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;

public class ClassEditor extends JFrame implements KeyListener {
	
	private JPanel panel1;
	private JPanel pane;
	private JButton create;
	private JButton change;
	private JButton delete;
	
	
	private int selected = -1;
	private int pressed = -1;
	
	public ClassEditor() {
		super("Мастер по классам");
		setBounds(0, 0, 800, 600);
		setFocusable(true);
		addKeyListener(this);
		add(panel1);
		create.addActionListener(e -> Main.m.popup.addClass.setVisible(true));
		change.addActionListener(e -> Main.m.popup.addClass.setVisible(Main.m.popup.program.classes.get(pressed)));
		delete.addActionListener(e -> {
			Main.m.popup.program.classes.remove(pressed);
			Main.m.popup.updateList2();
			updateList();
		});
	}
	
	public void updateList() {
		selected = -1;
		pressed = -1;
		change.setEnabled(false);
		delete.setEnabled(false);
		pane.removeAll();
		pane.updateUI();
		pane.setLayout(new GridLayout(Main.m.popup.program.classes.isEmpty() ? 1 : Main.m.popup.program.classes.size(), 1));
		int count = 0;
		for (Program.MyClass clazz : Main.m.popup.program.classes) {
			JPanel p = new JPanel();
			p.add(new JLabel(clazz.name));
			int i = count;
			p.addMouseListener(new MouseListener() {
				@Override
				public void mouseClicked(MouseEvent e) {
				
				}
				
				@Override
				public void mousePressed(MouseEvent e) {
					if (pressed != -1) pane.getComponent(pressed).setBackground(new Color(255, 255, 255));
					pressed = pressed == i ? -1 : i;
					p.setBackground(pressed == i ? new Color(91, 165, 190) : new Color(136, 208, 229));
					
					if (Main.m.popup.program.classes.get(pressed).name.equals("main") || pressed == -1) {
						change.setEnabled(false);
						delete.setEnabled(false);
					}
					else {
						change.setEnabled(true);
						delete.setEnabled(true);
					}
				}
				
				@Override
				public void mouseReleased(MouseEvent e) {
				
				}
				
				@Override
				public void mouseEntered(MouseEvent e) {
					if (i != pressed) p.setBackground(new Color(136, 208, 229));
					selected = i;
				}
				
				@Override
				public void mouseExited(MouseEvent e) {
					if (i != pressed) p.setBackground(new Color(255, 255, 255));
					selected = -1;
				}
			});
			pane.add(p);
			count++;
		}
	}
	
	public void setVisible(boolean b) {
		updateList();
		super.setVisible(b);
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
	
	}
	
	private boolean ctrl = false;
	
	@Override
	public void keyPressed(KeyEvent e) {
		if (pane.getComponentCount() == 0) return;
		if (e.getKeyCode() == 38) { // up
			pane.getComponent(pressed).setBackground(pressed == selected ? new Color(136, 208, 229) : new Color(255, 255, 255));
			if (pressed >= 0) pressed--;
			if (pressed != -1) pane.getComponent(pressed).setBackground(new Color(91, 165, 190));
		}
		else if (e.getKeyCode() == 40) { // down
			if (pressed > -1) pane.getComponent(pressed).setBackground(pressed == selected ? new Color(136, 208, 229) : new Color(255, 255, 255));
			if (pressed < pane.getComponentCount()-1) pressed++;
			if (pressed != -1) pane.getComponent(pressed).setBackground(new Color(91, 165, 190));
		}
		else if (e.getKeyCode() == 116) { // F5
			try {
				Main.m.popup.className = Main.m.popup.function.name;
				Main.m.popup.load(Main.m.popup.program.filePath, Main.m.popup.program.fileName);
				Main.m.popup.className = "main";
				Main.m.popup.updateList2();
				Main.m.popup.updateList();
				updateList();
			} catch (IOException exception) {
				throw new RuntimeException(exception);
			}
		}
		else if (e.getKeyCode() == 17) ctrl = true;
		else if (e.getKeyCode() == 83 && ctrl) { // s
			try {
				if (Main.m.popup.temp) Main.m.popup.saveAs();
				else Main.m.popup.save();
			} catch (IOException ex) {
				throw new RuntimeException(ex);
			}
		}
		else if (e.getKeyCode() == 10) { // enter
			if (pressed != -1 && !Main.m.popup.program.classes.get(pressed).name.equals("main")) Main.m.popup.addClass.setVisible(Main.m.popup.program.classes.get(pressed));
		}
		else if (e.getKeyCode() == 127) { // del
			if (pressed != -1 && !Main.m.popup.program.classes.get(pressed).name.equals("main")) {
				Main.m.popup.program.classes.remove(pressed);
				updateList();
			}
		}
		if (pressed == -1 || Main.m.popup.program.classes.get(pressed).name.equals("main")) {
			change.setEnabled(false);
			delete.setEnabled(false);
		}
		else {
			change.setEnabled(true);
			delete.setEnabled(true);
		}
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == 17) ctrl = false;
	}
	
}
