package pixel.pixels;

import pixel.pixels.datas.Recent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static pixel.pixels.Main.m;

public class OpenRecent extends JFrame implements KeyListener {
    private JPanel p;
    private JButton b1;
    private JPanel panel;
    private JButton b2;

    List<Recent.File> list = new ArrayList<>();
    int selected = -1;
    int pressed = -1;

    public OpenRecent() {
        super("Открыть последние");
        addKeyListener(this);
        setFocusable(true);
        add(p);
        setBounds(0, 0, 800, 600);
        b1.addActionListener(e -> {
            if (pressed!=-1) {
                File file = new File(panel.getComponent(pressed).getName());
                try {
                    m.popup.save();
                    m.popup.temp=false;
                    m.popup.load(file.getParent()+"\\", file.getName());
                    m.popup.updateList2();
                    m.popup.updateList();
                    setVisible(false);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        b2.addActionListener(e -> {
            if (pressed!=-1) {
                File file = new File(panel.getComponent(pressed).getName());
                file.delete();
                try {
                    updateList();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    private void updateList() throws IOException {
        pressed=-1;
        selected=-1;
        Recent recent = Recent.read();
        Recent recent1 = new Recent();
        recent1.files = new ArrayList<>();
        panel.removeAll();
        panel.updateUI();
        panel.setLayout(new GridLayout(recent.files.size(), 1));
        int i = 0;
        for (Recent.File file : recent.files) {
            File f = new File(file.filePath+file.fileName);
            if (!f.exists()) continue;
            recent1.files.add(file);
            JPanel pan = new JPanel();
            pan.setName(file.filePath+file.fileName);
            pan.add(new JLabel(file.filePath+file.fileName));
            int finalI = i;
            pan.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    if (pressed!=-1) panel.getComponent(pressed).setBackground(new Color(255, 255, 255));
                    if (pressed!=finalI) {
                        pan.setBackground(new Color(91, 165, 190));
                        pressed = finalI;
                    } else {
                        pan.setBackground(new Color(136, 208, 229));
                        pressed = -1;
                    }
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    selected=finalI;
                    if (pressed!=selected) panel.getComponent(selected).setBackground(new Color(255, 255, 255));
                    if (pressed!=finalI) pan.setBackground(new Color(136, 208, 229));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (finalI != pressed) pan.setBackground(new Color(255, 255, 255));
                }
            });
            panel.add(pan);
            i++;
        }
        Recent.write(recent1);
        list = recent1.files;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        String str = e.paramString().split(",")[2].split("=")[1];
        switch (str) {
            case "F5": {
                try {
                    updateList();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                break;
            }
            case "Up": {
                if (pressed > -1) pressed--;
                panel.getComponent(pressed + 1).setBackground(new Color(255, 255, 255));
                if (pressed != -1) {
                    panel.getComponent(pressed).setBackground(new Color(91, 165, 190));
                }
                break;
            }
            case "Down": {
                if (pressed < list.size()-1) pressed++;
                if (pressed > 0) panel.getComponent(pressed - 1).setBackground(new Color(255, 255, 255));
                panel.getComponent(pressed).setBackground(new Color(91, 165, 190));
                break;
            }
            case "Delete": {
                if (pressed!=-1) {
                    File file = new File(panel.getComponent(pressed).getName());
                    file.delete();
                    try {
                        updateList();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                break;
            }
            case "Enter": {
                if (pressed!=-1) {
                    File file = new File(panel.getComponent(pressed).getName());
                    try {
                        m.popup.load(file.getParent()+"\\", file.getName());
                        m.popup.updateList2();
                        m.popup.updateList();
                        setVisible(false);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                break;
            }
        }
    }

    public void setVisible() {
        selected=-1;
        pressed=-1;
        list = new ArrayList<>();
        try {
            updateList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        super.setVisible(true);
    }

}
