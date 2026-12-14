import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class game {


        public character pers;
        public boolean go = false;

        public int ground = 297;
        public book[] books = new book[3];
        public boolean up = false;
        public BufferedImage fon;
        book_move myBook = new book_move(); //где находится книга как мы называем
        ///////////////нажатия
        /// moving
        public int moving_x(int nx){
            boolean vertically = y + constant.persH > myBook.bookY1&& y < myBook.bookY1 + myBook.book1.getHeight();
//        boolean horizontally = nx>constant.bookX1 && nx<constant.bookX1+myBook.book1.getWidth();
            boolean horizontally = nx>constant.bookX1 && nx<constant.bookX1+myBook.book1.getWidth()+90; //50 чтобы до конца книги
            if (vertically && horizontally) return 0;
            else return 1;
//        if (nx>constant.bookX1) return 0;
//        else return 1;
        }
        public int moving_y (int ny){
            boolean horizontally = x+ constant.persShift>constant.bookX1 && x+ constant.persShift<constant.bookX1+myBook.book1.getWidth()+90; //180 так как мне нужно не по ширине
            if (horizontally==false) return 1;
            int top = myBook.bookY1;
            int foot = ny + constant.persH; //ноги персонажа
//        if (foot>=top) return 0;
            if (up==false) {
                if (foot >= top) {
                    y = top - constant.persH;          // СТАВИМ ровно на верх книги
                    return 0;                 // падать дальше нельзя
                }
            }
            else {
                if (ny < top + myBook.book1.getHeight() && foot > top) return 0; //только барьер
            }
            return 1;
//        if (ny+constant.persH>=myBook.bookY1) return 1;
//        else return 0;
        }
        /// moving book 2
        public int moving_x2(int nx){
            boolean vertically = y + constant.persH > myBook.bookY2&& y < myBook.bookY2 + myBook.book2.getHeight();
//        boolean horizontally = nx>constant.bookX1 && nx<constant.bookX1+myBook.book1.getWidth();
            boolean horizontally = nx>constant.bookX2 && nx<constant.bookX2+myBook.book2.getWidth()+90; //50 чтобы до конца книги
            if (vertically && horizontally) return 0;
            else return 1;
//        if (nx>constant.bookX1) return 0;
//        else return 1;
        }
        public int moving_y2 (int ny){
            boolean horizontally = x+ constant.persShift>constant.bookX2 && x+ constant.persShift<constant.bookX2+myBook.book2.getWidth()+90; //180 так как мне нужно не по ширине
            if (horizontally==false) return 1;
            int top = myBook.bookY2;
            int foot = ny + constant.persH; //ноги персонажа
//        if (foot>=top) return 0;
            if (up==false) {
                if (foot >= top) {
                    y = top - constant.persH;          // СТАВИМ ровно на верх книги
                    return 0;                 // падать дальше нельзя
                }
            }
            else {
                if (ny < top + myBook.book2.getHeight() && foot > top) return 0; //только барьер
            }
            return 1;
//        if (ny+constant.persH>=myBook.bookY1) return 1;
//        else return 0;
        }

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
//                if (!hitsBook(hyp_x, y)) {// там НЕТ книжки?
//                moving(hyp_x, y);
//                System.out.println(hyp_x);
                    if (moving_x(hyp_x+ constant.persShift)==1 || moving_x2(hyp_x+ constant.persShift)==1) x = hyp_x;                              // тогда шагаем
//                }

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
//                if (!hitsBook(hyp_x, y)) {
//                x = hyp_x;
                    if (moving_x(hyp_x+ constant.persShift)==1 || moving_x2(hyp_x+ constant.persShift)==1) x = hyp_x;
//                }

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
            //        @Override
            //сама рисовалка прыжочки
            public void actionPerformed(ActionEvent e) {
                int gr = ground;
                myBook.where_is_book();

                if (up) {

                    int hyp_y = y - 5;
                    if (y > constant.y_up) {
                        if (moving_y(hyp_y) == 1 || moving_y2(hyp_y) == 1) y = hyp_y;
                        else up = false;
                    }
                    else {
                        up = false;
                    }
//                } else up = false;
//                }
                }
                else {
                    if (y < gr) {
                        int hyp_y = y + 5;
//                    y += 5;
                        if (hyp_y > gr) {
                            hyp_y = gr;
                        }

//                    if (!hitsBook(x, hyp_y)) {
                        //////////////.
//                        moving(x, hyp_y);// там НЕТ книжки?
                        // тогда шагаем
                        if (moving_y(hyp_y) == 1 || moving_y2(hyp_y) == 1) {
                            y = hyp_y;                // свободно? падаем
                        }
//                    }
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
//    boolean overlaps(int nx, int ny, int bx, int by, BufferedImage book) {
//        return nx < bx + book.getWidth() &&          // мышка левее правого края книжки
//                nx + pers.getWidth() > bx &&          // мышка правее левого края книжки
//                ny < by + book.getHeight() &&         // мышка выше нижнего края книжки
//                ny + pers.getHeight() > by;           // мышка ниже верхнего края книжки
//    }
//
//    // проверяет все книжки, пересекается ли мышка
//    boolean hitsBook(int nx, int ny) {
//        return overlaps(nx, ny, constant.bookX1, myBook.bookY1, myBook.book1) ||
//                overlaps(nx, ny, constant.bookX2, myBook.bookY2, myBook.book2) ||
//                overlaps(nx, ny, constant.bookX3, myBook.bookY3, myBook.book3);
//    }
        ////////////////
        /// /////////////////
        /// //////////////////
        ///
        ///
        /// //
//    void moving(int x, int y) {
//        if (x+constant.persW> constant.bookX1 && x+constant.persW< constant.bookX1+constant.bookx1W && y==myBook.bookY1) { //>=
//            y= myBook.bookY1;
//        }
//        if (x+constant.persW> constant.bookX1 && x+constant.persW< constant.bookX1+constant.bookx1W && y>myBook.bookY1) {
//            if (up==true) {
//                x= constant.bookX1;
//            }
//            else {
//                y= myBook.bookY1;
//            }
//        }
//    }
        /// /////////////
        /// /
        ///
        ///
        ///
        /////////////////////программа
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





}
