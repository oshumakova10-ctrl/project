import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class book {
    public int x,y,height,width;
    public BufferedImage img;
    int  direction;

    public book(int x_coord, int y_coord, String way)
    {
        direction = 1;
        x= x_coord;
        y = y_coord;
        try {
            img = ImageIO.read(new File(way));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        width= img.getWidth();
        height= img.getHeight();
    }
    ///

    public void move(int mn, int mx)
    {
        if (direction==1)
        {
            y+=5;
            if (y==mx) direction=0;
        }
        else
        {
            y-=5;
            if (y==mn) direction=1;
        }


    }

}
