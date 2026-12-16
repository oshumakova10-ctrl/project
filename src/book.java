//ЧИСТО ДВИЖЕНИЕ КНИИГ + ПРОВЕРКА СТОИТ ЛИ ПЕРСОНАЖ НА КНИГЕ
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class book {
    public int x,y,height,width;
    public BufferedImage img;
    int  direction; //направление

    public book(int x_coord, int y_coord, String way)
    { //инструкция по передче данных для книги и как мы все делаем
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
            if (y >= mx) {
                y = mx;
                direction = 0;
            }
        }
        else
        {
            y-=5;
            y -= 5;
            if (y <= mn) {
                y = mn;
                direction = 1;
            }
        }
    }
    ///
    public boolean Stand_on_book (character pers) {
//        ///вставить позже!!!////////////////
////        int mouseBottom = mouse.y + mouse.height;
////        boolean onTop = Math.abs(mouseBottom - this.y) <= 5;
////
////        boolean above = mouse.x + mouse.width > this.x && mouse.x < this.x + this.width;
////
////        return onTop && above;
    ///
        int foot = pers.y + pers.height;
        boolean onTop = Math.abs(foot - this.y) <= 5;
        boolean above = pers.x + pers.width > this.x && pers.x < this.x + this.width;
        return onTop && above;
    }
}
