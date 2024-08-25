package pixel.pixels;


import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;
import pixel.pixels.data.Recent;
import pixel.pixels.data.commands.Command;
import pixel.pixels.data.program.MyClass;
import pixel.pixels.data.program.Program;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;


public class Popup extends JFrame implements NativeKeyListener, KeyListener {
	
	private JPanel panel;
	public final CreateNewElement createNewElement = new CreateNewElement();
	public final MouseElement mouseElement = new MouseElement();
	public final MouseClick mouseClick = new MouseClick();
	public final MouseMove mouseMove = new MouseMove();
	public final MouseWheel mouseWheel = new MouseWheel();
	public final CommandElement commandElement = new CommandElement();
	public final OpenRecent openRecent = new OpenRecent();
	public final FieldEditor fieldEditor = new FieldEditor();
	public final AddField addField = new AddField();
	public final ChangeField changeField = new ChangeField();
	public final ClassEditor classEditor = new ClassEditor();
	public final AddClass addClass = new AddClass();
	public final ForElement forElement = new ForElement();
	public final IfElement ifElement = new IfElement();
	public KeyBoard keyBoard;
	
	public Program program;
	public static final String[] serviceCommands = {"enter", "ctrl", "shift", "alt", "tab", "caps", "backspace", "esc", "f1", "f2", "f3", "f4", "f5", "f6", "f7", "f8", "f9", "f10", "f11", "f12", "insert", "print screen", "home", "scroll lock", "page up", "pause", "delete", "end", "page down", "left", "down", "right", "up"};
	private JPanel mainPanel;
	private JPanel secondPanel;
	
	int selected = -1;
	int pressed = -1;
	boolean temp = true;
	
	MyClass function;
	boolean off = false;
	
	boolean ctrl = false;
	
	public String className = "main";
	
	public Popup() throws IOException, NativeHookException {
		super("test");
		addKeyListener(this);
		setFocusable(true);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				off = true;
				save();
				System.exit(0);
			}
		});
		File tempFile = java.io.File.createTempFile("Безымянный", ".set");
		load(tempFile.getParent() + "\\", tempFile.getName());
		temp = true;
		keyBoard = new KeyBoard();
		setBounds(0, 0, 800, 600);
		add(panel);
		JMenuBar menu = new JMenuBar();
		JMenu menu1 = new JMenu("Файл");
		JMenuItem newFile = new JMenuItem("Новый файл");
		newFile.addActionListener(e -> {
			try {
				save();
				temp = true;
				File tempFile1 = java.io.File.createTempFile("Безымянный", ".set");
				load(tempFile1.getParent() + "\\", tempFile1.getName());
				updateList2();
				updateList();
			} catch (IOException ignored) {
			}
		});
		menu1.add(newFile);
		JMenuItem update = new JMenuItem("Обновить");
		update.addActionListener(e -> {
			try {
				className = function.name;
				load(program.filePath, program.fileName);
				className = "main";
				updateList2();
				updateList();
			} catch (IOException ex) {
				throw new RuntimeException(ex);
			}
		});
		menu1.add(update);
		JMenuItem open = new JMenuItem("Открыть");
		open.addActionListener(e -> {
			String path = "C:\\";
			for (; ; ) {
				JFileChooser c = new JFileChooser(path);
				c.setFileFilter(new FileNameExtensionFilter("set", "set"));
				if (c.showDialog(null, "Открыть") == JFileChooser.APPROVE_OPTION) {
					try {
						String[] names = c.getSelectedFile().getName().split("\\.");
						if (!names[names.length - 1].equals("set")) {
							path = c.getSelectedFile().getParent();
							JOptionPane.showMessageDialog(c, "Выберите файл с расширением .set");
							continue;
						}
						save();
						load(c.getSelectedFile().getParent() + "\\", c.getSelectedFile().getName());
						updateList2();
						updateList();
						temp = false;
					} catch (IOException ex) {
						throw new RuntimeException(ex);
					}
				}
				break;
			}
		});
		menu1.add(open);
		JMenuItem openLatest = new JMenuItem("Открыть последние");
		openLatest.addActionListener(e -> openRecent.setVisible());
		menu1.add(openLatest);
		JMenuItem save = new JMenuItem("Сохранить");
		save.addActionListener(e -> {
			try {
				if (temp) saveAs();
				else save();
			} catch (IOException ignored) {
			}
		});
		menu1.add(save);
		JMenu menu2 = new JMenu("Программа");
		JMenuItem start = new JMenuItem("Старт/стоп");
		start.addActionListener(e -> start());
		menu2.add(start);
		JMenu menu3 = new JMenu("Элемент");
		JMenuItem addEl = new JMenuItem("Добавить");
		addEl.addActionListener(e -> createNewElement.setVisible(true));
		menu3.add(addEl);
		JMenuItem changeEl = new JMenuItem("Изменить");
		changeEl.addActionListener(e -> {
			if (pressed != -1) function.commands.get(pressed).changeElement();
		});
		menu3.add(changeEl);
		JMenuItem deleteEl = new JMenuItem("Удалить");
		deleteEl.addActionListener(e -> {
			if (pressed != -1) deleteElement(function.commands.get(pressed));
		});
		menu3.add(deleteEl);
		JMenu menu4 = new JMenu("Переменные");
		JMenuItem fieldEditor = new JMenuItem("Редактор");
		fieldEditor.addActionListener(e -> this.fieldEditor.setVisible(true));
		menu4.add(fieldEditor);
		JMenu menu5 = new JMenu("Классы");
		JMenuItem classEditor = new JMenuItem("Редактор");
		classEditor.addActionListener(e -> this.classEditor.setVisible(true));
		menu5.add(classEditor);
		menu.add(menu1);
		menu.add(menu2);
		menu.add(menu3);
		menu.add(menu4);
		menu.add(menu5);
		setJMenuBar(menu);
		updateList2();
		updateList();
		GlobalScreen.registerNativeHook();
		GlobalScreen.addNativeKeyListener(this);
	}
	
	@Override
	public void keyTyped(KeyEvent e) {}
	
	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == 17) ctrl = true;
		else if (e.getKeyCode() == 83 && ctrl) {
			try {
				if (temp) saveAs();
				else save();
			} catch (IOException ex) {
				throw new RuntimeException(ex);
			}
		}
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == 17) ctrl = false;
		String str = e.paramString().split(",")[2].split("=")[1];
		if (str.equals("F5")) {
			try {
				className = function.name;
				load(program.filePath, program.fileName);
				className = "main";
				updateList2();
				updateList();
			} catch (IOException ex) {
				throw new RuntimeException(ex);
			}
		}
		else if (str.equals("Delete") && pressed != -1) deleteElement(function.commands.get(pressed));
		else if (str.equals("Up")) {
			if (function.commands.isEmpty()) return;
			if (ctrl) {
				if (pressed > 0) {
					Command c1 = function.commands.get(pressed);
					Command c2 = function.commands.get(pressed - 1);
					if (c1 != null && c2 != null) {
						c1.place--;
						c2.place++;
						function.commands.set(pressed, c2);
						function.commands.set(pressed - 1, c1);
						int p = pressed - 1;
						updateList();
						pressed = p;
						mainPanel.getComponent(pressed).setBackground(new Color(91, 165, 190));
					}
				}
			}
			else {
				if (pressed > -1) pressed--;
				mainPanel.getComponent(pressed + 1).setBackground(new Color(255, 255, 255));
				if (pressed != -1) mainPanel.getComponent(pressed).setBackground(new Color(91, 165, 190));
			}
		}
		else if (str.equals("Down")) {
			if (function.commands.isEmpty()) return;
			if (ctrl) {
				if (pressed < function.commands.size()) {
					Command c1 = function.commands.get(pressed);
					Command c2 = function.commands.get(pressed + 1);
					
					if (c1 != null && c2 != null) {
						c1.place++;
						c2.place--;
						function.commands.set(pressed, c2);
						function.commands.set(pressed + 1, c1);
						int p = pressed + 1;
						updateList();
						pressed = p;
						mainPanel.getComponent(pressed).setBackground(new Color(91, 165, 190));
					}
				}
			}
			else {
				if (pressed < function.commands.size() - 1) pressed++;
				if (pressed > 0) mainPanel.getComponent(pressed - 1).setBackground(new Color(255, 255, 255));
				mainPanel.getComponent(pressed).setBackground(new Color(91, 165, 190));
			}
		}
		else if (str.equals("Enter") && pressed != -1) function.commands.get(pressed).changeElement();
	}
	
	public void nativeKeyReleased(NativeKeyEvent e) {
		String str = e.paramString().split(",")[2].split("=")[1];
		if (str.equals("F6")) start();
	}
	
	public boolean isStarted = false;
	
	public void start() {
		if (isStarted) {
			isStarted = false;
			return;
		}
		isStarted = true;
		program.setRunFields();
		for (MyClass cl : program.classes) {
			if (cl.name.equals("main")) {
				try {
					new StartProgram(cl, this.program).start();
				} catch (AWTException ex) {
					throw new RuntimeException(ex);
				}
				break;
			}
		}
	}
	
	public void save() {
		try {
			Program.write(program);
			temp = false;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
	
	public void saveAs() throws IOException {
		String path = "C:\\";
		File file = null;
		
		if (!temp) {
			path = program.filePath;
		}
		
		for (; ; ) {
			JFileChooser fileChooser = new JFileChooser(path);
			fileChooser.setSelectedFile(file);
			if (fileChooser.showDialog(null, "Сохранить") == JFileChooser.APPROVE_OPTION) {
				file = fileChooser.getSelectedFile();
				String[] names = file.getName().split("\\.");
				if (!names[names.length - 1].equals("set")) {
					path = file.getParent();
					JOptionPane.showMessageDialog(fileChooser, "Выберите файл с расширением .set");
					continue;
				}
				if (!file.exists()) file.createNewFile();
				program.filePath = fileChooser.getSelectedFile().getParent() + "\\";
				program.fileName = fileChooser.getSelectedFile().getName();
				save();
			}
			break;
		}
	}
	
	public void load(String filePath, String fileName) throws IOException {
		this.program = Program.read(filePath, fileName);
		if (temp) new File(filePath + fileName).delete();
		for (MyClass cl : program.classes) {
			if (cl.name.equals(className)) {
				function = cl;
				if (!temp) {
					Recent rc = Recent.read();
					Recent.File file = new Recent.File(filePath, fileName);
					for (Recent.File file1 : rc.files) if (file.equals(file1)) return;
					rc.files.add(file);
					Recent.write(rc);
				}
				return;
			}
		}
		function = new MyClass("main", true);
	}
	
	public void updateList() {
		selected = -1;
		pressed = -1;
		mainPanel.removeAll();
		mainPanel.updateUI();
		mainPanel.setLayout(new GridLayout(function.commands.size(), 1));
		int i = 0;
		for (Command command : function.commands) {
			JPanel p = new JPanel();
			command.gui(p);
			int finalI = i;
			p.addMouseListener(new MouseListener().addMousePressedListeners(e -> {
				if (pressed != -1) mainPanel.getComponent(pressed).setBackground(new Color(255, 255, 255));
				if (pressed != finalI) {
					p.setBackground(new Color(91, 165, 190));
					pressed = finalI;
				}
				else {
					p.setBackground(new Color(136, 208, 229));
					pressed = -1;
				}
				return true;
			}).addMouseEnteredListeners(e -> {
				selected = finalI;
				if (pressed != finalI) p.setBackground(new Color(136, 208, 229));
				return true;
			}).addMouseExitedListeners(e -> {
				if (finalI != pressed) p.setBackground(new Color(255, 255, 255));
				return true;
			}));
			p.setBackground(new Color(255, 255, 255));
			mainPanel.add(p);
			i++;
		}
	}
	
	public void updateList2() {
		secondPanel.removeAll();
		secondPanel.updateUI();
		secondPanel.setLayout(new GridLayout(1, program.classes.size()));
		for (MyClass cl : program.classes) {
			JPanel p = new JPanel();
			JLabel but = new JLabel(cl.name);
			p.addMouseListener(new MouseListener().addMouseClickedListeners(e -> {
				function = cl;
				updateList();
				return true;
			}).addMouseEnteredListeners(e -> {
				p.setBackground(new Color(136, 208, 229));
				return true;
			}).addMouseExitedListeners(e -> {
				p.setBackground(new Color(255, 255, 255));
				return true;
			}));
			p.add(but);
			secondPanel.add(p);
		}
	}
	
	public void deleteElement(Command element) {
		function.commands.remove(element);
		updateList();
	}
	
}