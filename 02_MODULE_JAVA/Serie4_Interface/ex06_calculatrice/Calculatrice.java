package ex06_calculatrice;
import javax.swing.* ;
import java.awt.*;

public class Calculatrice {
    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Calculatrice") ;
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(350 , 250);
            frame.setVisible(true) ;
            frame.setLayout(new GridLayout(3 , 1 , 8 , 8));
            JPanel inputs = new JPanel() ;
            JTextField n1= new JTextField(8) ;
            JTextField n2= new JTextField(8) ;
            inputs.add(n1) ;
            inputs.add(n2) ;
            frame.add(inputs) ;
            JLabel res = new JLabel("0") ;
            JPanel operations = new JPanel() ;

            String[] op = {"+" , "-" , "x" , "/"} ;
            for(int i = 1 ; i <= 4 ; i++) {
                String signe = op[i - 1] ;
               JButton a =  new JButton(op[i - 1]) ;
                       a.addActionListener((e)->{
                           try{
                    res.setText(String.valueOf(calculer(Double.valueOf(n1.getText()), Double.valueOf(n2.getText()) , signe)))  ;
                           }catch(ArithmeticException | NumberFormatException m ) {
                                JOptionPane.showMessageDialog(frame, m.getMessage()) ;
                           }
                }) ;
                       operations.add(a) ;
            }

            operations.setLayout(new GridLayout(1 , 4 , 8 , 8));
            frame.add(operations) ;
            JLabel text = new JLabel("Resultat : ") ;
            JPanel last = new JPanel() ;
            last.add(text) ;
            last.add(res) ;
            frame.add(last) ;

        });
    }
    static double calculer(double a , double b , String op) throws ArithmeticException {
       if(op.equals("+")) {
           return a + b ;
       }else if(op.equals("-")) {
           return a - b ;
       }else if(op.equals("x")) {
           return a * b ;
       }else if(op.equals("/")) {
           if(b == 0) throw new ArithmeticException("division par 0  impossible!! ") ;
           return a / b ;
       }
       return 0 ;
    }
}
