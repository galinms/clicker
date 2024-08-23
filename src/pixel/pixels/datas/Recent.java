package pixel.pixels.datas;

import com.google.gson.Gson;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Recent {

    public List<File> files;

    public static class File {

        public File(String filePath, String fileName) {

            this.fileName = fileName;
            this.filePath = filePath;

        }

        public final String filePath;
        public final String fileName;
        
        
        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof File file)) return false;
			return file.fileName.equals(fileName) && file.filePath.equals(filePath);
        }
        
    }

    public static Recent read() throws IOException {
        java.io.File tempFile = java.io.File.createTempFile("123", "123");
        java.io.File file = new java.io.File(tempFile.getParent() + "\\recent");
        tempFile.delete();
        if (!file.exists()) file.createNewFile();
        Recent rc = new Gson().fromJson(new FileReader(file), Recent.class);
        if (rc == null) {
            rc = new Recent();
            rc.files = new ArrayList<>();
        }
        return rc;
    }

    public static void write(Recent recent) throws IOException {
        java.io.File tempFile = java.io.File.createTempFile("123", "123");
        java.io.File file = new java.io.File(tempFile.getParent() + "\\" + "recent");
        tempFile.delete();
        FileWriter fw = new FileWriter(file);
        fw.append(new Gson().toJson(recent));
        fw.close();
    }

}
