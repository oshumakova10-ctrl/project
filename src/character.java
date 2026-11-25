import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class character extends JPanel {
    public static BufferedImage pers;
    public BufferedImage book;
    public int bookY1 = 147;
    public boolean go = false;
    public int x = 35;
    public int y = 297;//277
    public int ground = 297;

    public boolean up = false;
    public BufferedImage fon;
    book_move myBook = new book_move(); //где находится книга как мы называем
    /// ////////////нажатия

    public KeyListener kl = new KeyListener() {
        @Override
        public void keyTyped(KeyEvent e) {

        }

        @Override
        public void keyPressed(KeyEvent e) {
            System.out.println(x);

            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                x+=5;
                if (x>constant.window_width) x=constant.window_width;
                if (x==constant.window_width) {
                    System.out.println("WALL");

                }

                repaint();
            }
            ////.
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                //x--;
                if (x<0) x=0;
                if (x==0) {
                    System.out.println("WALL");
                }
                x-=5;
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
            if (up) {
                if (y > constant.y_up) { //самая верхняя точка 177
                    y -= 5;
                } else up = false;
            }
            else {
                if (y < gr) {
                    y += 5;
                    if (y > gr) y = gr;
                    //fall on floor
                }
            }
            myBook.where_is_book();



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
    /// //////////////программа
    character() {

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



