public class Ordinateur {
    private int ram ; 
    private String typeProcesseur ; 

    public Ordinateur(int id , String marque , String model , double prixAchat , boolean etat , int ram , String typeProcesseur) {
            super(id , model , marque , prixAchat , etat) ; 
            this.ram = ram ; 
            this.typeProcesseur = typeProcesseur ; 
        }


    public int getRam() {
        return this.ram ; 
    }

    public void setRam(int ram) {
        this.ram = ram ; 
    }
    
    public String getTypeProcesseur() {
        return this.typeProcesseur ; 
    }

    public void setTypeProcesseur(String typeProcesseur) {
        this.typeProcesseur = typeProcesseur ; 
    }
    public double calculerCoutReparation() {
        if(this.ram <= 8) {
            return 150 ; 
        }else {
            return 250 ; 
        }
    }

public void afficherDetails() {
            System.out.println("l'appareil de marque : " + this.marque + "\nmodel : " + this.model  +            "\nprix d'achat : " + this.prixAchat + "\n etat : " + etat ? "fonctionne" : "fonctionne pas" + " nombre de rams" + ram + " type de processeur : " + typeProcesseur) ;
        }

    public String getType() {
        return "Ordinateur" ; 
    }

}
