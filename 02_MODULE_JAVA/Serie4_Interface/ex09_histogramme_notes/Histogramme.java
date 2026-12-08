package ex09_histogramme_notes;
import javax.swing.* ;
import java.awt.* ;
public class Histogramme extends JPanel {
    private final int[] notes = {12 , 17 , 8 , 15} ;
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for(int i = 0 ; i < notes.length ; i++) {
            int hauteur = notes[i] * 8 ;
            int x = 30 + i * 70 ;
            g.setColor(notes[i] >= 10 ? Color.GREEN.darker() : Color.RED) ;
            g.fillRect(x , 180 - hauteur , 40 , hauteur);
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(notes[i]) , x + 13 , 198);

        }
    }
    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Histogramme de notes") ;
            frame.add(new Histogramme()) ;
            frame.setSize(330 , 250);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
