package ex02_tableau_de_bord;
import javax.swing.* ;
import javax.swing.border.Border;
import java.awt.*;

public class TableauBord {
    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Tableau de bord") ;
            frame.setLayout(new BorderLayout()) ;
            JPanel haut = new JPanel() ;
            haut.add(new JLabel("Gestion du centre")) ;
            JPanel centre = new JPanel() ;
            centre.add(new JLabel("Zone de travail")) ;
            JPanel gauche = new JPanel() ;
            gauche.setLayout(new GridLayout(3 , 1 , 5 , 5));
            gauche.add(new JButton("Stagiaires")) ;
            gauche.add(new JButton("Modules")) ;
            gauche.add(new JButton("Notes")) ;
            JPanel bas = new JPanel() ;
            bas.setLayout(new FlowLayout(FlowLayout.RIGHT));
            bas.add(new JButton("Aide")) ;
            bas.add(new JButton("Quitter")) ;
            frame.setSize(420 , 260);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(haut , BorderLayout.NORTH) ;
            frame.add(gauche , BorderLayout.WEST) ;
            frame.add(bas , BorderLayout.SOUTH) ;
            frame.add(centre , BorderLayout.CENTER) ;
            frame.setVisible(true);
        });
    }
}
