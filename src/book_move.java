//import javax.imageio.ImageIO;
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.MouseEvent;
//import java.awt.event.MouseListener;
//import java.awt.image.BufferedImage;
//import java.io.File;
//
////public class book_move {
////}
//
//public class book_move extends JFrame {
//    public BufferedImage book;
//    public int bookY1;
//    boolean go=true;
//
//    Timer time = new Timer(10);
//
//    MouseListener ml = new MouseListener() {
//        @Override
//        public void mouseClicked(MouseEvent e) {
//            int a=e.getX();
//            int b=e.getY();
//            System.out.println(a + " " + b);
//
//        }
//        ////43
//
//        @Override
//        public void mousePressed(MouseEvent e) {    }
//
//        @Override
//        public void mouseReleased(MouseEvent e) {      }
//
//        @Override
//        public void mouseEntered(MouseEvent e) {        }
//
//        @Override
//        public void mouseExited(MouseEvent e) {     }
//
//    };
//
////    public static int move()
////    {
////        while (getY() > constant.bookY + 43) {
////            bookY1 += 5;
////            time.start();
////            repaint();
////        }
////        while (getY() < constant.bookY + 43) {
////            bookY1 -= 5;
////            time.start();
////            repaint();
////        }
////    }
////    }
////        if (up) {
////            if (y > constant.y_up) { //самая верхняя точка 177
////                y -= 5;
////            } else up = false;
////        }
////        else {
////            if (y < gr) {
////                y += 5;
////                if (y > gr) y = gr;
////                //fall on floor
////            }
//
//
//    book_move ()
//    {
//        try {
//
//            book = ImageIO.read(new File("src/img/book6at2.png"));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        bookY1 = 147; //137
//        setSize(1795, 896);
//        setVisible(true);
/////        addKeyListener(kl);
//        addMouseListener(ml);
//        JPanel panel = new JPanel()
//        {
//            @Override
//            public void paintComponent(Graphics g) {
//                super.paintComponent(g);
//
//                g.drawImage(book, constant.bookX, bookY1, this); ///277
//
//                while (getY() > constant.bookY + 43) {
//                    bookY1 += 5;
//                    time.start();
//                    repaint();
//                }
//                while (getY() < constant.bookY + 43) {
//                    bookY1 -= 5;
//                    time.start();
//                    repaint();
//                }
//
//
//
//            }
//            //
//        };
//        add(panel);
//
//    }
//
//
//    public static void main(String[] args) {
//        new book_move();
//    }
//
//
//
//}