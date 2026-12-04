package ex04_formes_geometriques ;
public abstract class Forme {
    protected  String name ;
    public Forme(String name){
        this.name = name ;
    }
    public abstract double aire() ;
    public void afficher() {
        System.out.println("le nom du forme : " + name + " " + aire());
    }
}