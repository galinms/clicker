package pixel.pixels.data;

import com.google.gson.Gson;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Recent {

    public List<RecentFile> recentFiles;

    public static class RecentFile {

        public RecentFile(String filePath, String fileName) {

            this.fileName = fileName;
            this.filePath = filePath;

        }

        public final String filePath;
        public final String fileName;
        
        
        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof RecentFile recentFile)) return false;
			return recentFile.fileName.equals(fileName) && recentFile.filePath.equals(filePath);
        }
        
    }

    public static Recent read() throws IOException {
        File tempFile = File.createTempFile("123", "123");
        File file = new File(tempFile.getParent() + "\\recent");
        tempFile.delete();
        if (!file.exists()) file.createNewFile();
        Recent rc = new Gson().fromJson(new FileReader(file), Recent.class);
        if (rc == null) {
            rc = new Recent();
            rc.recentFiles = new ArrayList<>();
        }
        return rc;
    }

    public static void write(Recent recent) throws IOException {
        
        File tempFile = File.createTempFile("123", "123");
        File file = new File(tempFile.getParent() + "\\" + "recent");
        tempFile.delete();
        FileWriter fw = new FileWriter(file);
        fw.append(new Gson().toJson(recent));
        fw.close();
    }

}
