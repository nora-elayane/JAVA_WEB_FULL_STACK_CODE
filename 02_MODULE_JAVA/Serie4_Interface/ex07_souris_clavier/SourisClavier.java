package ex07_souris_clavier;
import javax.swing.* ;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SourisClavier {
    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Sourie et Clavier") ;
            frame.setSize(300 , 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(3 , 1));
            frame.setVisible(true);

            JTextField zone = new JTextField(12) ;
            frame.add(zone) ;
            JLabel res = new JLabel("") ;

            zone.addKeyListener(
                    new KeyAdapter() {
                        @Override
                        public void keyReleased(KeyEvent e) {
                            res.setText(zone.getText().length() + " caracteres") ;
                        }
                    }
            );
            JPanel sens = new JPanel() ;
            sens.setBackground(Color.white);
            sens.setToolTipText("zone sensible");
            sens.addMouseListener(
                    new MouseAdapter() {
                        @Override
                        public void mouseEntered(MouseEvent e) {
                            sens.setBackground(Color.yellow);
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                            sens.setBackground(Color.white);
                        }

                        @Override
                        public void mouseClicked(MouseEvent e) {
                            res.setText(e.getX() + " " +  e.getY()) ;
                        }
                    }
            );
            frame.add(sens) ;
            frame.add(res) ;
        });
    }
}
