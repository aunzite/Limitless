package main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

// Reads each image file from disk once, then hands back the same copy every time after that
public class Images {
    private static final Map<String, BufferedImage> cache = new HashMap<>();

    public static BufferedImage load(String path) throws IOException {
        BufferedImage image = cache.get(path);
        if (image == null) {
            image = ImageIO.read(new File(path));
            cache.put(path, image);
        }
        return image;
    }

    // Resizes an image once, so it does not have to be resized again on every frame
    public static BufferedImage scale(BufferedImage src, int width, int height) {
        BufferedImage scaled = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = scaled.createGraphics();
        g2.drawImage(src, 0, 0, width, height, null);
        g2.dispose();
        return scaled;
    }
}
