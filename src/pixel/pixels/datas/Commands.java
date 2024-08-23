package pixel.pixels.datas;


import pixel.pixels.Popup;

import java.util.ArrayList;
import java.util.List;

public class Commands {
    
    private Commands() {}

    public static class Command {

        public Command(String name, long delay, int place) {

            this.name = name;
            this.delay = delay;
            this.place = place;

        }

        public String name;
        public long delay;
        public int place;

    }

    public static class TextCommand extends Command {

        public TextCommand(long delay, int place, String text) {

            super(Popup.commands[2], delay, place);
            this.text = text;

        }

        public String text;

    }

    public static class MouseClickCommand extends Command {

        public MouseClickCommand(long delay, int place, int button, short mode, long clickDelay) {

            super(Popup.commands[1], delay, place);
            this.clickDelay = clickDelay;
            this.button = button;
            this.mode = mode;

        }

        public int button;
        public short mode;
        public long clickDelay;

    }

    public static class MouseMoveCommand extends Command {

        public MouseMoveCommand(long delay, int place, List<Point> cords, short speed, MouseClickCommand mouse) {

            super(Popup.commands[0], delay, place);
            this.cords = new ArrayList<>(cords);
            this.speed = speed;
            this.mouse = mouse;

        }

        public List<Point> cords;
        public short speed;
        public MouseClickCommand mouse;

        public static class Point {

            public Point(int x, int y, long delay) {

                this.x = x;
                this.y = y;
                this.delay = delay;

            }

            public int x;
            public int y;
            public long delay;

        }

    }

    public static class MouseWheelCommand extends Command {

        public MouseWheelCommand(long delay, int place, int count) {

            super(Popup.commands[3], delay, place);
            this.count = count;

        }

        public int count;

    }

    public static class CustomCommand extends Command {

        public CustomCommand(String name, long delay, int place, Condition condition, String programName) {

            super(name, delay, place);
            this.condition = condition;
            this.programName = programName;

        }

        public Condition condition;
        public String programName;
        
        public static class Condition {
            
            public Condition(String left, String right, String middle) {
                
                this.left = left;
                this.right = right;
                this.middle = middle;
                
            }
            
            public String left;
            public String right;
            public String middle;
            
        }

    }

    public static class FieldCommand extends Command {
        
        public FieldCommand(long delay, int place, String fieldName, int value, int mode, String field) {
            
            super(Popup.commands[4], delay, place);
            this.fieldName = fieldName;
            this.intValue = value;
            isNum = true;
            this.mode = mode;
            this.field = field;
            
        }
        public FieldCommand(long delay, int place, String fieldName, boolean value, String field) {
            
            super(Popup.commands[4], delay, place);
            this.fieldName = fieldName;
            this.boolValue = value;
            isNum = false;
            mode = 0;
            this.field = field;
            
        }

        public String fieldName;
        public String field = "";

        public int intValue;
        public int mode;
        public boolean boolValue;
        public boolean isNum;

    }

}
