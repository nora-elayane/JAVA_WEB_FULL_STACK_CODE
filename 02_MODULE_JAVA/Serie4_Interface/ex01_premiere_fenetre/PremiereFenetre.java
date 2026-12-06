package ex01_premiere_fenetre;
import javax.swing.* ;
import java.awt.*;

public class PremiereFenetre {
    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Bien venue ") ;
            JLabel label = new JLabel("Bien venue au CMC") ;
            JPanel panel = new JPanel() ;
            panel.add(label) ;
            JButton  button = new JButton("Commencer") ;
            panel.add(button) ;
            frame.setLayout(new FlowLayout());
            frame.setSize(320 , 120);
            frame.add(panel) ;
            frame.setVisible(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    });


    }
}
