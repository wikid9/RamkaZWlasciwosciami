import javax.swing.*;
import java.awt.*;

public class RamkaZWlasciwosciami {
    public static void main(String[] args){
        JFrame ramka = new JFrame();
        ramka.setTitle("Aplikacja z ustawionymi właściwościami");
        ramka.setMinimumSize(new Dimension(500,200));
        ramka.getContentPane().setBackground(Color.LIGHT_GRAY);
        ramka.setResizable(false);
        ramka.setLocationRelativeTo(null);
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ramka.pack();
        ramka.setVisible(true);

    }
}