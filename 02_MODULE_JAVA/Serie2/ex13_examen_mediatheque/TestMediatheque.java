import ex13_examen_mediatheque.Catalogue;
import ex13_examen_mediatheque.Film;
import ex13_examen_mediatheque.IndisponibleException;
import ex13_examen_mediatheque.Livre;

void main() {
    Livre l1 = new Livre("Antigone" , true) ;
    Film f1 = new Film(" Ali Zaoua" , true) ;
    l1.emprunter();
    Catalogue cat = new Catalogue() ;
    cat.ajouter(l1);
    cat.ajouter(f1);
    try{
        l1.emprunter() ;
    }catch (IndisponibleException e){
        System.out.println(e.getMessage());
    }


}