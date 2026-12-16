import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class character {
    public int x, y;
    public int width, height;
    public BufferedImage img;

    public character(int x_coord, int y_coord, String way) {
        x = x_coord;
        y = y_coord;
        try {
            img = ImageIO.read(new File(way));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        width = img.getWidth();
        height = img.getHeight();
    }
}
