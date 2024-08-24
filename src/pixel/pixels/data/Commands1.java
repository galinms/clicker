package pixel.pixels.data;


import java.util.logging.Level;
import java.util.logging.Logger;

public class Commands1 {
    
    private Commands1() {}

    public static class Command {

        public Command(String name, long delay, int place) {

            this.name = name;
            this.delay = delay;
            this.place = place;

        }
        
        private static final Logger logger = Logger.getLogger(Command.class.getName());
        
        public void run() {
            logger.log(Level.INFO, "{0} - неизвестная команда", name);
        }

        public String name;
        public long delay;
        public int place;

    }

}
