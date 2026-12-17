//В ЭТОМ ФАЙЛЕ ВСЯ ОТРИСОВКА
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
public class game extends JPanel {
    character pers = new character(constant.x, constant.ground, "src/img/mouse_mini1.png");
    book book1 = new book(constant.bookX1, constant.bookY1, "src/img/book6at2.png", constant.book1Top, constant.book1Bottom);
    book book2 = new book(constant.bookX2, constant.bookY2, "src/img/book1at4.png", constant.book2Top, constant.book2Bottom);
    book book3 = new book(constant.bookX3, constant.bookY3, "src/img/book2at2.png", constant.book3Top, constant.book3Bottom);
    public book[] books = new book[3];
    for (int i=0; i<3> ;i++) {
        /////////
    }


    public boolean up = false;
    public BufferedImage fon;
//public class game {
//        public character pers;
//        public boolean go = false;
//        public int ground = 297;
//        public book[] books = new book[3];
//        public boolean up = false;
//        public BufferedImage fon;
//        book_move myBook = new book_move(); //где находится книга как мы называем
//        ///////////////нажатия
//        /// moving
        public int moving_x(int nx, book b, int bookX){
//            boolean vertically = character_new.y + constant.persH > myBook.bookY1&& y < myBook.bookY1 + myBook.book1.getHeight();
            boolean vertically = pers.y + pers.height > b.y && pers.y < b.y + b.height;
            boolean horizontally = nx>bookX && nx<bookX + b.width + constant.smesh; //90 чтобы до конца книги
            if (vertically && horizontally) return 0;
            else return 1;
//        if (nx>constant.bookX1) return 0;
//        else return 1;
        }
        public int moving_y(int ny, book b, int bookX) {
            boolean horizontally = pers.x + constant.persShift > bookX
                    && pers.x + constant.persShift < bookX + b.width + constant.smesh;
            if (!horizontally) return 1;
            int top = b.y;
            int foot = ny + pers.height; //ноги персонажа
            if (!up) {
                if (foot >= top) {
                    pers.y = top - pers.height;   //СТАВИМ ровно на верх книги
                    return 0;                     //падать дальше нельзя
                }
            } else {
                if (ny < top + b.height && foot > top) return 0; //барьер при прыжке
            }
            return 1;
}
//        public int moving_y (int ny){
//            boolean horizontally = x+ constant.persShift>constant.bookX1 && x+ constant.persShift<constant.bookX1+myBook.book1.getWidth()+90; //180 так как мне нужно не по ширине
//            if (horizontally==false) return 1;
//            int top = myBook.bookY1;
//            int foot = ny + constant.persH; //ноги персонажа
////        if (foot>=top) return 0;
//            if (up==false) {
//                if (foot >= top) {
//                    y = top - constant.persH;          // СТАВИМ ровно на верх книги
//                    return 0;                 // падать дальше нельзя
//                }
//            }
//            else {
//                if (ny < top + myBook.book1.getHeight() && foot > top) return 0; //только барьер
//            }
//            return 1;
//        if (ny+constant.persH>=myBook.bookY1) return 1;
//        else return 0;
//        }
/// /////////////
        public KeyListener kl = new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                System.out.println(pers.x);

                if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    int hyp_x = pers.x + 5; //hyp_x гипотетическое икс, которое возможно проверяя то что не пересякается с книгой
                    if (hyp_x > constant.window_width) hyp_x = constant.window_width;
                    if (hyp_x == constant.window_width) {
                        System.out.println("WALL");
                    }
//                if (!hitsBook(hyp_x, y)) {// там НЕТ книжки?
//                moving(hyp_x, y);
//                System.out.println(hyp_x);
                    if (moving_x(hyp_x + constant.persShift, book1, constant.bookX1) == 1
                            && moving_x(hyp_x + constant.persShift, book2, constant.bookX2) == 1
                            && moving_x(hyp_x + constant.persShift, book3, constant.bookX3) == 1)
                        pers.x = hyp_x;
////////
//                    if (moving_x(hyp_x + constant.persShift, book1, constant.bookX1) == 1
//                            || moving_x(hyp_x + constant.persShift, book2, constant.bookX2) == 1)
//                        pers.x = hyp_x;   // тогда шагаем
//                }

                    repaint();
                }
                ////
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    //x--;
                    int hyp_x = pers.x - 5;
                    if (hyp_x < 0) hyp_x = 0;
                    if (hyp_x == 0) {
                        System.out.println("WALL");
                    }
                    if (moving_x(hyp_x + constant.persShift, book1, constant.bookX1) == 1
                            || moving_x(hyp_x + constant.persShift, book2, constant.bookX2) == 1
                            || moving_x(hyp_x + constant.persShift, book3, constant.bookX3) == 1)
                        pers.x = hyp_x;
                    /// ////////
//                    if (moving_x(hyp_x + constant.persShift, book1, constant.bookX1) == 1
//                            || moving_x(hyp_x + constant.persShift, book2, constant.bookX2) == 1) pers.x = hyp_x;

//                }

                    repaint();
                }
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {

                    if (pers.y == constant.ground) {
                        up = true;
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
                int gr = constant.ground;
//                myBook.where_is_book();
                book1.move(constant.book1Top, constant.book1Bottom);
                book2.move(constant.book2Top, constant.book2Bottom);
                book3.move(constant.book3Top, constant.book3Bottom);
                ///////
                //////////////
                ////////////
                ///////////////
                ////////////////
                /////////
                ///////////
                ////////////
                if (book1.Stand_on_book(pers))
                {
                    pers.y= book1.y+pers.height;
                }
                if (up) {
                    int hyp_y = pers.y - 5;
                    if (pers.y > constant.y_up) {
                        /// ///////
                        if (moving_y(hyp_y, book1, constant.bookX1) == 1
                                || moving_y(hyp_y, book2, constant.bookX2) == 1
                                || moving_y(hyp_y, book3, constant.bookX3) == 1) {
                            pers.y = hyp_y; //свободно — падаем
                        }

//                        if (moving_y(hyp_y, book1, constant.bookX1) == 1
//                                || moving_y(hyp_y, book2, constant.bookX2) == 1) pers.y = hyp_y;
                        else up = false;
                    }
                    else {
                        up = false;
                    }
////                } else up = false;
////                }
                }
                else {
                if (pers.y < gr) {
                    int hyp_y = pers.y + 5;
                    if (hyp_y > gr) hyp_y = gr;
//                    if (moving_y(hyp_y, book1, constant.bookX1) == 1
//                            || moving_y(hyp_y, book2, constant.bookX2) == 1) {
//                        pers.y = hyp_y; //свободно — падаем
//                    }
                    if (moving_y(hyp_y, book1, constant.bookX1) == 1
                            && moving_y(hyp_y, book2, constant.bookX2) == 1
                            && moving_y(hyp_y, book3, constant.bookX3) == 1) {
                        pers.y = hyp_y; //свободно — падаем
                    }

                }
            }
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
//
            @Override
            public void mousePressed(MouseEvent e) {    }
            @Override
            public void mouseReleased(MouseEvent e) {      }
            @Override
            public void mouseEntered(MouseEvent e) {        }
            @Override
            public void mouseExited(MouseEvent e) {     }
        };
        public game() {
                    try {
                        fon = ImageIO.read(new File("src/img/fon.png")); //путь подставь свой
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    setOpaque(false);     //панель прозрачная — виден фон окна
                    setFocusable(true);   //чтобы клавиши попадали в панель
                    addKeyListener(kl);
                    addMouseListener(ml);
                    time.start();
                }
//        /// //пересечение картинок
//        // проверяет: наложится ли мышка (в точке nx, ny) на книжку (в точке bx, by)?
////    boolean overlaps(int nx, int ny, int bx, int by, BufferedImage book) {
////        return nx < bx + book.getWidth() &&          // мышка левее правого края книжки
////                nx + pers.getWidth() > bx &&          // мышка правее левого края книжки
////                ny < by + book.getHeight() &&         // мышка выше нижнего края книжки
////                ny + pers.getHeight() > by;           // мышка ниже верхнего края книжки
////    }
////
////    // проверяет все книжки, пересекается ли мышка
////    boolean hitsBook(int nx, int ny) {
////        return overlaps(nx, ny, constant.bookX1, myBook.bookY1, myBook.book1) ||
////                overlaps(nx, ny, constant.bookX2, myBook.bookY2, myBook.book2) ||
////                overlaps(nx, ny, constant.bookX3, myBook.bookY3, myBook.book3);
////    }
//        ////////////////
//        /// /////////////////
//        /// //////////////////
//        ///
//        ///
//        /// //
////    void moving(int x, int y) {
////        if (x+constant.persW> constant.bookX1 && x+constant.persW< constant.bookX1+constant.bookx1W && y==myBook.bookY1) { //>=
////            y= myBook.bookY1;
////        }
////        if (x+constant.persW> constant.bookX1 && x+constant.persW< constant.bookX1+constant.bookx1W && y>myBook.bookY1) {
////            if (up==true) {
////                x= constant.bookX1;
////            }
////            else {
////                y= myBook.bookY1;
////            }
////        }
////    }
//        /// /////////////
//        /// /
//        ///
//        ///
//        ///
//        /////////////////////программа
//        character() {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
        g.drawImage(fon, 0, 0, this);
        g.drawImage(book1.img, book1.x, book1.y, null);
        g.drawImage(book2.img, book2.x, book2.y, null);
        g.drawImage(book3.img, book3.x, book3.y, null);
        g.drawImage(pers.img, pers.x, pers.y, this);
        }
//
        public static void main(String[] args) {
            new wood_book();
        }
    }
//}
