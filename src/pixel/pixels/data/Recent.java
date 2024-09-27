package pixel.pixels.data;

import com.google.gson.Gson;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Recent {
	
	public List<File> files;
	
	public static final class File {
		
		private String filePath;
		private String fileName;
		
		public File(String filePath, String fileName) {
			this.filePath = filePath;
			this.fileName = fileName;
		}
		
		@Override
		public boolean equals(Object obj) {
			if (!(obj instanceof File file)) return false;
			return file.fileName.equals(fileName) && file.filePath.equals(filePath);
		}
		
		@Override
		public int hashCode() {
			return Objects.hash(filePath, fileName)*31/71 + 1;
		}
		
		public String filePath() {return filePath;}
		
		public String fileName() {return fileName;}
		
		@Override
		public String toString() {
			return "File[filePath = '" + filePath + "', fileName = '" + fileName + "']";
		}
		
		
	}
	
	public static Recent read() throws IOException {
		java.io.File file = new java.io.File(System.getProperty("java.io.tmpdir") + "\\recent");
		if (!file.exists() && !file.createNewFile()) return null;
		Recent rc = new Gson().fromJson(new FileReader(file), Recent.class);
		if (rc == null) {
			rc = new Recent();
			rc.files = new ArrayList<>();
		}
		return rc;
	}
	
	public static void write(Recent recent) throws IOException {
		java.io.File file = new java.io.File(System.getProperty("java.io.tmpdir") + "\\" + "recent");
		if (!file.exists() && !file.createNewFile()) return;
		FileWriter fw = new FileWriter(file);
		fw.append(new Gson().toJson(recent));
		fw.close();
	}
	
	public static void add(File file) throws IOException {
		Recent rc = Recent.read();
		if (rc == null || rc.files.contains(file)) return;
		rc.files.add(file);
		Recent.write(rc);
	}
	
}
