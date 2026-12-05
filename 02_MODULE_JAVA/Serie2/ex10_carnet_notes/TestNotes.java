package ex10_carnet_notes;

public class TestNotes {
    static void main(String[] args) {
        Carnet c1 = new Carnet() ;
        double[] v = { 14, 25, 16, 12, 18} ;
        try{
        System.out.println(c1.moyenne());
        }
        catch(IllegalStateException e){
                System.out.println(e.getMessage());
            }

        for(double val : v ){
            try{
            c1.ajouter(val);
            System.out.println(c1.moyenne());
            }catch(NoteInvalideException e){
            System.out.println(e.getMessage());
        }catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }}
    } }

