package pixel.pixels;

import pixel.pixels.datas.Program;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;

public class fieldEditor extends JFrame implements KeyListener {
	
	private JPanel panel1;
	private JButton add;
	private JButton change;
	private JButton delete;
	private JPanel pane;
	
	private int selected = -1, pressed = -1;
	
	public fieldEditor() {
		super("Мастер по переменным");
		setBounds(0, 0, 800, 600);
		setFocusable(true);
		addKeyListener(this);
		add(panel1);
		add.addActionListener(e -> Main.m.popup.addField.setVisible(true));
		change.addActionListener(e -> Main.m.popup.addField.setVisible(Main.m.popup.program.fields.get(pressed)));
		delete.addActionListener(e -> {
			Main.m.popup.program.fields.remove(pressed);
			updateList();
		});
	}
	
	public void updateList() {
		pane.removeAll();
		pane.updateUI();
		pane.setLayout(new GridLayout(Main.m.popup.program.fields.isEmpty() ? 1 : Main.m.popup.program.fields.size(), 0));
		selected = pressed = -1;
		change.setEnabled(false);
		delete.setEnabled(false);
		int i = 0;
		for (Program.Field field : Main.m.popup.program.fields) {
			JPanel p = new JPanel();
			p.add(new JLabel("Имя: " + field.name));
			p.add(new JLabel("Тип: " + (field.isNum ? "числовая" : "логическая")));
			p.add(new JLabel("Значение: " + (field.isNum ? field.intValue : field.boolValue)));
			int finalI = i;
			p.addMouseListener(new MouseListener() {
				@Override
				public void mouseClicked(MouseEvent e) {
				
				}
				
				@Override
				public void mousePressed(MouseEvent e) {
					if (pressed != -1) pane.getComponent(pressed).setBackground(new Color(255, 255, 255));
					if (pressed != finalI) {
						p.setBackground(new Color(91, 165, 190));
						pressed = finalI;
						change.setEnabled(true);
						delete.setEnabled(true);
					} else {
						p.setBackground(new Color(136, 208, 229));
						pressed = -1;
						change.setEnabled(false);
						delete.setEnabled(false);
					}
				}
				
				@Override
				public void mouseReleased(MouseEvent e) {
				
				}
				
				@Override
				public void mouseEntered(MouseEvent e) {
					selected = finalI;
					if (selected != pressed) p.setBackground(new Color(136, 208, 229));
				}
				
				@Override
				public void mouseExited(MouseEvent e) {
					selected = -1;
					if (finalI != pressed) p.setBackground(new Color(255, 255,255));
				}
			});
			pane.add(p);
			i++;
		}
	}
	
	@Override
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
		System.out.println(e.getKeyCode());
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
			if (pressed != -1) Main.m.popup.addField.setVisible(Main.m.popup.program.fields.get(pressed));
		}
		else if (e.getKeyCode() == 127) { // del
			if (pressed != -1) {
				Main.m.popup.program.fields.remove(pressed);
				updateList();
			}
		}
		change.setEnabled(pressed != -1);
		delete.setEnabled(pressed != -1);
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == 17) ctrl = false;
	}
	
}
