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
    public BufferedImage book;
    public int bookY1 = 364;//147
    public int min = 364;//454
    public int max = 326;//376

    public boolean go = false;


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
            book = ImageIO.read(new File("src/img/book6at2.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

        void where_is_book () {
            if (go) {
                bookY1 += 5;                          // вниз
                if (bookY1 >= min) go = false;        // дно — разворот
            } else {
                bookY1 -= 5;                          // вверх
                if (bookY1 <= max) go = true;         // вершина — разворот
            }
        }



        void draw(Graphics g) {
            g.drawImage(book, constant.bookX, bookY1, null);
        }
}