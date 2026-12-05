package ex10_carnet_notes;

public class Carnet {
    private double[] notes = new double[3] ;
    private int index = 0 ;
    public void ajouter(double note) throws NoteInvalideException {
        if(note < 0 || note > 20 ) throw new NoteInvalideException("valeur invalid ! ") ;
        if(index > 2) throw new ArrayIndexOutOfBoundsException("le maximum est trois notes") ;
        notes[index] = note ;
        index++ ;
    }
    public double moyenne() throws IllegalStateException{
        if(index <= 0 ) throw new IllegalStateException("il faux avoir au moins une valeur") ;
        double somme = 0 ;
        for(double n : notes) {
            somme+= n ;
        }
        return somme / (index) ;
    }
}
