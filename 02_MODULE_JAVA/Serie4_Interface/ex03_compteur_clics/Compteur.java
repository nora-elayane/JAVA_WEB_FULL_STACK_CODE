package ex03_compteur_clics;
import javax.swing.* ;
import java.awt.*;

public class Compteur {
    static void main() {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Compteur") ;
            JLabel label = new JLabel("Clics : ") ;
            JLabel res = new JLabel("0") ;
            JButton button = new JButton("+1") ;
            JButton rem = new JButton("Remise à Zéro") ;
            frame.setLayout(new FlowLayout());
            frame.add(label) ;
            frame.add(res) ;
            frame.add(button) ;
            frame.add(rem) ;
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            button.addActionListener((e)-> res.setText(String.valueOf(Integer.valueOf(res.getText()) + 1)));
            rem.addActionListener(e->res.setText("0"));
            frame.setSize(500 , 500);
            frame.setVisible(true) ;


        });
    }
}
