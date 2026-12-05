package ex13_examen_mediatheque ;
abstract class Media implements Empruntable{
    protected String titre  ;
    protected boolean disponible ;
    public Media(String titre  , boolean disponible) {
        this.titre = titre ;
        this.disponible = disponible ;
    }
    abstract int dureePret() ;

    @Override
    public void emprunter() throws IndisponibleException {
        if(this.disponible == false) throw new IndisponibleException("Media  pas disponible") ;
        this.disponible = false ;
    }

    @Override
    public void rendre() {
        this.disponible = true ;
    }


}