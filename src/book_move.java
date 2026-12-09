import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class book_move  {
    public BufferedImage pers;
    public BufferedImage book1, book2, book3;
    public int bookY1 = 364;//147
    public int bookY2 = 344;//354
    public int bookY3 = 271;////371
    public int min1 = 364;//454
    public int max1 = 326;
    public int min2 = 372;//366
    public int max2 = 330;//350
    public int min3 = 330;////290//411
    public int max3 = 276;////226//266

    public boolean go1 = false;
    public boolean go2 = false;
    public boolean go3 = false;



    MouseListener ml = new MouseListener() {
        @Override
        public void mouseClicked(MouseEvent e) {
            int a=e.getX();
            int b=e.getY();
            System.out.println("x: " + a + " " + "y: " + b);

        }

        @Override
        public void mousePressed(MouseEvent e) {    }

        @Override
        public void mouseReleased(MouseEvent e) {      }

        @Override
        public void mouseEntered(MouseEvent e) {        }

        @Override
        public void mouseExited(MouseEvent e) {     }

    };
//            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
//
//
//
//                if (y == ground) {
//                    up=true;
//                    time.start();
//                    repaint();
//                }
//
//            }
//
//
//        }


            //repaint();


    //зачем-то таймер с которым разберемся потом
    //setOpaque(false);      // панель прозрачная виден фон окна
    //сама игра

    /// //////////////программа
    book_move() {

        try {
            book1 = ImageIO.read(new File("src/img/book6at2.png"));
            book2 = ImageIO.read(new File("src/img/book1at4.png"));
            book3 = ImageIO.read(new File("src/img/book2at2.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

        void where_is_book () {
            if (go1) {
                bookY1 += 5;                          // вниз
                if (bookY1 >= min1) go1 = false;        // дно — разворот
            } else {
                bookY1 -= 5;                          // вверх
                if (bookY1 <= max1) go1 = true;         // вершина — разворот
            }
            if (go2) {
                bookY2 += 5;                          // вниз
                if (bookY2 >= min2) go2 = false;        // дно — разворот
            } else {
                bookY2 -= 5;                          // вверх
                if (bookY2 <= max2) go2 = true;         // вершина — разворот
            }
            if (go3) {
                bookY3 += 5;                          // вниз
                if (bookY3 >= min3) go3 = false;        // дно — разворот
            } else {
                bookY3 -= 5;                          // вверх
                if (bookY3 <= max3) go3 = true;         // вершина — разворот
            }
        }



        void draw(Graphics g) {
            g.drawImage(book1, constant.bookX1, bookY1, null);
            g.drawImage(book2, constant.bookX2, bookY2, null);
            g.drawImage(book3, constant.bookX3, bookY3, null);
//            System.out.println(book3.getWidth(null));
        }
}