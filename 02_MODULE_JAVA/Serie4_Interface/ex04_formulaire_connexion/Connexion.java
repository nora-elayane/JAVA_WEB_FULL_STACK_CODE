package ex04_formulaire_connexion;
import javax.swing.* ;
import java.awt.*;

public class Connexion {
    static void main() {
        SwingUtilities.invokeLater(()->{
            String iden = "admin" ;
            String mot = "java2026" ;
            JFrame frame = new JFrame("Connection") ;
            JLabel l1 = new  JLabel("Identifiant : ");
            JTextField id = new JTextField(15) ;
            JLabel l2 =  new JLabel("Mot de passe : ") ;
            JTextField mdp = new JTextField(15) ;
            JButton eff = new JButton("Effacer") ;
            JButton conn = new JButton("Se connecter") ;
            frame.setLayout(new GridLayout(3 , 2 , 10 , 10));
            frame.add(l1) ;
            frame.add(id) ;
            frame.add(l2) ;
            frame.add(mdp) ;
            frame.add(eff) ;
            frame.add(conn) ;
            eff.addActionListener(e->{id.setText("") ; mdp.setText("") ;});
            conn.addActionListener(e->{
                if(id.getText().isEmpty() || mdp.getText().isEmpty()) JOptionPane.showMessageDialog(null , "viide");
                else if(id.getText().equals(iden) && mdp.getText().equals(mot)) JOptionPane.showMessageDialog(null , "connecté ! ");
                else {JOptionPane.showMessageDialog(null , "incorrect ! ");}
            });
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400 , 250);
            frame.setVisible(true);
        });
    }
}
