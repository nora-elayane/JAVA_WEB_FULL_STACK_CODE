package ex11_boite_paire;

public class Boite <T>{
    private T param ;
    private boolean vide = true ;
    public void ajouter(T param){
        this.param = param ;
        vide = false ;
    }
    public T getContenu() {
        return param ;
    }
    public boolean estVide() {
        return vide ;
    }
}
