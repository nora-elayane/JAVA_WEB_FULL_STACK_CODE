package ex05_commande_cafe;
import javax.swing.* ;
import java.awt.*;

public class CommandeCafe {
    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Commande") ;
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(250 , 300);
            JComboBox select = new JComboBox<>() ;
            select.addItem("Cafe");
            select.addItem("The");
            select.addItem("Jus");
            JPanel rad = new JPanel() ;
            JRadioButton pet = new JRadioButton("Petit" , true) ;
            JRadioButton grand = new JRadioButton("Grand") ;
            rad.add(pet) ;
            rad.add(grand) ;
            ButtonGroup r = new ButtonGroup() ;
            r.add(pet);
            r.add(grand);
            JCheckBox check = new JCheckBox("Avec sucre") ;
            JButton comm = new JButton("Commander") ;
            JLabel res = new JLabel("") ;
            frame.setLayout(new GridLayout(5 , 1));
            frame.add(select) ;
            frame.add(rad) ;
            frame.add(check) ;
            frame.add(comm) ;
            frame.add(res) ;
            check.addItemListener(e->{
                System.out.println(check.isSelected() ? "Sucre ajouté" : "Sans sucre");
            });
            comm.addActionListener((e)->{
                int prix = pet.isSelected() ? 10 : 15 ;
               res.setText(select.getSelectedItem() + (pet.isSelected() ? " petit " : " grand ") + (check.isSelected() ? " sucré " : " Sans sucre ") + prix + " DH");
            });
            frame.setVisible(true);
        });
    }
}
