public class Technicien {
    private int id  ; 
    private String nom ; 
    private String specialite ; 
    private int reparationsTerminees = 0 ; 
    private boolean actif ; 

    public Technicien(int id , String nom , String specialite , int reparationsTerminees , boolean actif ){
        this.id = id ; 
        this.nom = nom ; 
        this.specialite = specialite ; 
        this.reparationsTerminees = reparationsTerminees ; 
        this.actif = actif ; 
    }

    public int getId() {
        return this.id ; 
    }

    public String getNom() {
        return this.nom ; 
    }

    public String getSpecialite() {
        return this.specialite ; 
    }
    
    public int getReparationsTerminees() {
        return this.reparationsTerminees ; 
    }

    public boolean isActif() {
        return this.actif ; 
    }
    
    public void setSpecialite(String specialite) {
         this.specialite = specialite ; 
    }

    public void setNom(String nom) {
        this.nom  = nom ; 
    }

    public void setReparationsTerminees(int reparationsTerminees) {
         this.reparationsTerminees = reparationsTerminees ; 
    }

    public void setActif(boolean actif) {
         this.actif = actif ; 
    }
    
    public void effectuerReparation() {
        if(actif) {
        this.reparationsTerminees++ ; 
                }

    }
    

    public void afficherInformations() {
          System.out.println("technicien : " + nom + " specialité : " + specialite + " nombre de reparations : " + reparationsTerminees + " actif : " + actif) ; 
    } 

    public String toString() {
        return "technicien : " + nom + " specialité : " + specialite + " nombre de reparations : " + reparationsTerminees + " actif : " + actif ; 
    }
    
    









}
