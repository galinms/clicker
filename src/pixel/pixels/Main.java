package pixel.pixels;

import com.github.kwhat.jnativehook.NativeHookException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.Scanner;

public class Main extends JFrame {
    static File FILE = null;
    final JPopupMenu pm = new JPopupMenu("Message");

    public static final Main m = new Main();

    final File[] roots = File.listRoots();
    static int i = 0;
    static File dir;
    static File copyFile;
    private JPanel panel;
    private JPanel mainPanel;
    private JButton b5;
    private JTextField l;
    private static final int mode = 2;

    public Popup popup;

    public Main() {
        super("Проводник");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(0, 0, 800, 600);
        add(panel);
        b5.addActionListener(e -> {
            if (dir != null)
                dir = dir.getParentFile();
            updateDir();
        });
        l.addActionListener(e -> {
            if (Objects.equals(l.getText(), "Этот компьютер")) dir = null;
            else dir = new File(l.getText());
            updateDir();
        });

        JMenuItem m1 = new JMenuItem("Обновить");
        JMenuItem m2 = new JMenuItem("Создать Папку");
        JMenuItem m3 = new JMenuItem("Создать Файл");
        JMenuItem m4 = new JMenuItem("Вставить");

        m1.addActionListener(e -> updateDir());
        m2.addActionListener(e -> createDic());
        m3.addActionListener(e -> createFile());
        m4.addActionListener(e -> paste());
        mainPanel.addMouseListener(new MouseListener() {
            public void mousePressed(MouseEvent me) { }
            public void mouseReleased(MouseEvent me) { }
            public void mouseEntered(MouseEvent me) { }
            public void mouseExited(MouseEvent me) { }
            public void mouseClicked(MouseEvent me) {
                if(me.getButton() == MouseEvent.BUTTON3) {
                    for (Component c : pm.getComponents()) pm.remove(c);
                    pm.add(m1);
                    pm.add(m2);
                    pm.add(m3);
                    pm.add(m4);
                    m4.setEnabled(copyFile != null);
                    pm.show(mainPanel, me.getX(), me.getY());
                }
            }
        });
        updateDir();
    }

    public void updateDir() {
        mainPanel.updateUI();
        for (Component c : mainPanel.getComponents()) mainPanel.remove(c);
        if (dir != null)
            try {
                if (Objects.requireNonNull(dir.listFiles()).length > 21)
                    mainPanel.setLayout(new GridLayout(Objects.requireNonNull(dir.listFiles()).length+1, 3));
                else mainPanel.setLayout(new GridLayout(21, 1));
                for (File file : Objects.requireNonNull(dir.listFiles())) {
                    JButton b = new JButton(file.getName());
                    b.addMouseListener(new MouseListener() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            if (file.isDirectory()) {
                                if (i == 0) {
                                    i = 1;
                                    Main.FILE = file;
                                } else if (i == 1 && Main.FILE == file) {
                                    dir = new File(file.getAbsolutePath());
                                    Main.FILE = null;
                                    updateDir();
                                    i = 0;
                                } else {
                                    i = 1;
                                    Main.FILE = file;
                                }
                            } else {
                                if (i == 0) {
                                    i = 1;
                                    Main.FILE = file;
                                } else if (i == 1 && Main.FILE == file) {
                                    Desktop d = null;
                                    if (Desktop.isDesktopSupported()) d = Desktop.getDesktop();
                                    try {
                                        assert d != null;
                                        d.open(file);
                                    } catch (IOException ignored) {
                                    }
                                    Main.FILE = null;
                                    i = 0;
                                } else {
                                    i = 1;
                                    Main.FILE = file;
                                }
                            }
                            if (e.getButton() == MouseEvent.BUTTON3){
                                i = 0;
                                JMenuItem m1 = new JMenuItem("Открыть");
                                m1.addActionListener(e1 -> {
                                    Desktop d = null;
                                    if (Desktop.isDesktopSupported()) d = Desktop.getDesktop();
                                    try {
                                        assert d != null;
                                        d.open(Main.FILE);
                                    } catch (IOException ignored) {
                                    }
                                });
                                JMenuItem m2 = new JMenuItem("Изменить");
                                m2.addActionListener(e1 -> {
                                    Desktop d = null;
                                    if (Desktop.isDesktopSupported()) d = Desktop.getDesktop();
                                    try {
                                        assert d != null;
                                        d.edit(Main.FILE);
                                    } catch (IOException ignored) {
                                    }
                                });
                                m2.setEnabled(!file.isDirectory());
                                JMenuItem m3 = new JMenuItem("Копировать");
                                m3.addActionListener(e1 -> copy());
                                JMenuItem m4 = new JMenuItem("Переименовать");
                                m4.addActionListener(e1 -> rename());
                                JMenuItem m5 = new JMenuItem("Удалить");
                                m5.addActionListener(e1 -> delete());
                                for (Component c : pm.getComponents()) pm.remove(c);
                                pm.add(m1);
                                pm.add(m2);
                                pm.add(m3);
                                pm.add(m4);
                                pm.add(m5);
                                pm.show(b, e.getX(), e.getY());
                            }
                        }
                        @Override
                        public void mousePressed(MouseEvent e) {}
                        @Override
                        public void mouseReleased(MouseEvent e) {}
                        @Override
                        public void mouseEntered(MouseEvent e) {}
                        @Override
                        public void mouseExited(MouseEvent e) {}
                    });
                    mainPanel.add(b);
                }
            } catch (NullPointerException e) {
                System.out.println("Отказано в доступе!");
                dir = dir.getParentFile();
                updateDir();
            }
        else {
            mainPanel.setLayout(new GridLayout(21, 1));
            for (File f : roots) {
                JButton b = new JButton(f.getAbsolutePath());
                b.addActionListener(e -> {
                    dir = f;
                    updateDir();
                });
                mainPanel.add(b);
            }
        }
        if (dir != null)
            l.setText(dir.getAbsolutePath());
        else l.setText("Этот компьютер");
    }

    public void copy() {
        if (FILE != null) copyFile = FILE;
        else System.out.println("Сначала выберите объект");
    }

    public void paste() {
        copyFile(copyFile, dir);
        updateDir();
    }

    public static void main(String[] args) throws IOException, NativeHookException {
        if (mode == 0) {
            Scanner sc = new Scanner(System.in);
            String s = sc.next();
            if (s.equals("1")) m.setVisible(true);
            else {
                m.popup = new Popup();
                m.popup.setVisible(true);
            }
        } else if (mode == 1) {
            m.setVisible(true);
        } else if (mode == 2) {
            m.popup = new Popup();
            m.popup.setVisible(true);
        }
    }

    public String getFileExt(File file) {
        String fileName = file.getName();
        if (fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") != 0)
            return "." + fileName.substring(fileName.lastIndexOf(".") + 1);
        else return "";
    }

    public void delete() {
        delFile(FILE);
        FILE = null;
        updateDir();
    }

    public void rename() {
        String s = "";
        if (FILE != null)
            s = JOptionPane.showInputDialog("Введите название: ");
        if (!Objects.equals(s, "")) {
            String[] s2 = s.split("\\.");
            if (s2.length > 1) FILE.renameTo(new File(FILE.getAbsolutePath().split(FILE.getName())[0] + s));
            else FILE.renameTo(new File(FILE.getAbsolutePath().split(FILE.getName())[0] + s + getFileExt(FILE)));
        }
        updateDir();
    }

    public void createDic() {
        String h = "";
        if (dir != null)
            h = JOptionPane.showInputDialog("Введите название: ");
        if (!Objects.equals(h, ""))
            try {
                new File(dir.getAbsolutePath() + "\\" + h).mkdir();
            } catch (NullPointerException ignored){}
        updateDir();
    }

    public void createFile() {
        String s = "";
        String s2 = "";
        if (dir != null) {
            s = JOptionPane.showInputDialog("Введите название файла: ");
            s2 = JOptionPane.showInputDialog("Введите расшерение файла: ");
        }
        if (!Objects.equals(s, "") && !Objects.equals(s2, ""))
            try {
                new File(dir.getAbsolutePath() + "\\" + s + "." + s2).mkdir();
            } catch (NullPointerException ignored){}
        updateDir();
    }

    public void delFile(File dir) {
        try {
            if (dir.isDirectory()) {
                for (File file : Objects.requireNonNull(dir.listFiles())) delFile(file);
            }
            dir.delete();
        } catch (NullPointerException e) {
            System.out.println("Сначала выберите объект");
        }
    }

    public void copyFile(File f, File f2) {
        if (f != null && f2 != null)
            try {
                Files.copy(Paths.get(f.getAbsolutePath()), Paths.get(f2.getAbsolutePath() + "\\" + f.getName()));
                if (f.isDirectory()) {
                    for (File file : Objects.requireNonNull(f.listFiles())) {
                        copyFile(file, new File(f2 + "\\" + f.getName()));
                    }
                }
            } catch (FileSystemException e){
                System.out.println("Файл занят другим процессом");
            } catch (IOException ignored) {}
    }
}