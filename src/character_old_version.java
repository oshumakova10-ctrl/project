import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class character_old_version extends JPanel {
    public static BufferedImage pers;
    public BufferedImage book;
    public boolean go = false;
    public int x = 35;
    public int y = 297;//277
    public int ground = 297;

    public boolean up = false;
    public BufferedImage fon;
    book_move myBook = new book_move(); //где находится книга как мы называем
    ///////////////нажатия

    public KeyListener kl = new KeyListener() {
        @Override
        public void keyTyped(KeyEvent e) {

        }

        @Override
        public void keyPressed(KeyEvent e) {
            System.out.println(x);

            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                int hyp_x=x+5; //hyp_x гипотетическое икс, которое возможно проверяя то что не пересякается с книгой
                if (hyp_x>constant.window_width) hyp_x=constant.window_width;
                if (hyp_x==constant.window_width) {
                    System.out.println("WALL");
                }
                if (!hitsBook(hyp_x, y)) {                  // там НЕТ книжки?
                    x = hyp_x;                              // тогда шагаем
                }

                repaint();
            }
            ////
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                //x--;
                int hyp_x=x-5;
                if (hyp_x<0) hyp_x=0;
                if (hyp_x==0) {
                    System.out.println("WALL");
                }
                if (!hitsBook(hyp_x, y)) {
                    x = hyp_x;
                }

                repaint();
            }
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {

                if (y == ground) {
                    up=true;
                    time.start();
                    repaint();
                }

            }


        }

        @Override
        public void keyReleased(KeyEvent e) {

        }
    };
    /// //////////прыжки
    ActionListener al = new ActionListener() { //слушаем события таймера
        @Override
        //сама рисовалка прыжочки
        public void actionPerformed(ActionEvent e) {
            int gr = ground;
            myBook.where_is_book();
            if (up) {
                int hyp_y = y - 5;
                if (y > constant.y_up) {
                    if (!hitsBook(x, hyp_y)) {
                        y = hyp_y;
                    } else {
                        up = false;
                    }
                } else up = false;
            }
            else {
                if (y < gr) {
                    int hyp_y = y + 5;
//                    y += 5;
                    if (y > gr) y = gr;
                    if (!hitsBook(x, hyp_y)) {                  // там НЕТ книжки?
                        y=hyp_y;                             // тогда шагаем
                    }
                    //fall on floor
                }
            }
//            myBook.where_is_book();

//            moving(x,y); //вызываем именно здесь потому что надо привязать мышь к конкреттному полложению книги

            repaint();
        }
    };
    Timer time = new Timer(30, al);//10
    //зачем-то таймер с которым разберемся потом
    //setOpaque(false);      // панель прозрачная виден фон окна
    //сама игра
    MouseListener ml = new MouseListener() {
        @Override
        public void mouseClicked(MouseEvent e) {
            int a=e.getX();
            int b=e.getY();
            System.out.println(a + " " + b);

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
    /// //пересечение картинок
    // проверяет: наложится ли мышка (в точке nx, ny) на книжку (в точке bx, by)?
    boolean overlaps(int nx, int ny, int bx, int by, BufferedImage book) {
        return nx < bx + book.getWidth() &&          // мышка левее правого края книжки
                nx + pers.getWidth() > bx &&          // мышка правее левого края книжки
                ny < by + book.getHeight() &&         // мышка выше нижнего края книжки
                ny + pers.getHeight() > by;           // мышка ниже верхнего края книжки
    }

    // проверяет все книжки, пересекается ли мышка
    boolean hitsBook(int nx, int ny) {
        return overlaps(nx, ny, constant.bookX1, myBook.bookY1, myBook.book1) ||
                overlaps(nx, ny, constant.bookX2, myBook.bookY2, myBook.book2) ||
                overlaps(nx, ny, constant.bookX3, myBook.bookY3, myBook.book3);
    }
    ///
//    void moving(int x, int y) {
//        if (x+constant.persW> constant.bookX1 && x+constant.persW< constant.bookX1+constant.bookx1W) {
//            y= myBook.bookY1;
//        }
//    }

    /////////////////////программа
    character_old_version() {

        try {
            pers = ImageIO.read(new File("src/img/mouse_mini1.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        setOpaque(false);     //  панель прозрачная виден фон окна
        setFocusable(true);   //  чтобы клавиши попадали в панель


//        setSize(1795, 896);
//        setVisible(true);
        addKeyListener(kl);
        addMouseListener(ml);

        time.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fon, 0, 0, this);
        myBook.draw(g);
        g.drawImage(pers, x, y, this); //y=277


    }

    public static void main(String[] args) {
        new wood_book();
    }
}