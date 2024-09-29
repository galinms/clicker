package pixel.pixels.data.program.field.fileFields;

import pixel.pixels.data.program.Program;
import pixel.pixels.data.program.field.Field;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageFileField extends Field {
	
	public String path;
	
	public ImageFileField(String name, String path) {
		super(name);
		this.path = path;
	}
	
	@Override
	public String getValue() {
		return path;
	}
	
	@Override
	public String getNameAsString() {
		return "Изображение";
	}
	
	@Override
	public void addToFieldList(Program program) {
		program.imageFileFields.add(this.cloneField());
	}
	
	@Override
	public boolean compare(Object value, String mode) {
		if (value instanceof String v) {
			try {
				int startX = Integer.parseInt(mode);
				int startY = Integer.parseInt(v);
				File file = new File(path);
				if (file.exists()) {
					BufferedImage image2 = ImageIO.read(file);
					BufferedImage image = new Robot().createScreenCapture(new Rectangle(startX, startY, image2.getWidth(), image2.getHeight()));
					for (int x = 0; x < image2.getWidth(); x++)
						for (int y = 0; y < image2.getHeight(); y++) {
							int i = image.getRGB(x, y) - image2.getRGB(x, y);
							if (i != image.getRGB(x, y) && i < -512) return false;
						}
					return true;
				}
				
			} catch (NumberFormatException|IOException|AWTException ignored) {
			}
		}
		return false;
	}
	
	@Override
	public ImageFileField cloneField() {
		return new ImageFileField(name, path);
	}
	
}
