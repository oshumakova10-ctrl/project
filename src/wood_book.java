import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class wood_book extends JFrame {
    public BufferedImage back;

    /// //////////////программа
    wood_book() {

        try {
            back = ImageIO.read(new File("src/img/fon_wood1.png"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        character panel = new character();
        panel.fon = back; //передали фон панели
        setLayout(null);
        panel.setBounds(0, 0, 1795, 896);     // на всё окно
//        panel.setBounds(0, 0, 1270, 696);
        add(panel);
//        character panel = new character();
//        JPanel panel = new JPanel() {
//            @Override
//            public void paintComponent(Graphics g) {
//                super.paintComponent(g);
//                g.drawImage(back, 0, 0, this);

//            }
            //
//        };

        setSize(1795, 896); //1024 718
        setVisible(true);
        panel.requestFocus(); //чтобы стрелки работали сразу
    }
    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(back, 0, 0, this);
    }


    public static void main(String[] args) {
        new wood_book();
    }
}

