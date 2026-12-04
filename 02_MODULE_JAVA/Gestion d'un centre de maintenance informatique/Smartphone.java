public Smartphone extends Appareil {

    private int capaciteBatterie ; 
    private boolean estEtanche ; 
    
    public Smartphone (int id , String marque , String model , double prixAchat , boolean etat , int capaciteBatterie , boolean estEtanche) {

        super(id , marque , model ,prixAchat , etat) ;
        this.capaciteBatterie = capaciteBatterie ; 
        this.estEtanche = estEtanche ; 
        } 

    public int getCapaciteBatterie() {
          return this.capaciteBatterie ; 
    }
    
    public void setCapaciteBatterie(int capaciteBatterie) {
        this.capaciteBatterie = capaciteBatterie ; 
    }

    public boolean getEstEtanche() {
        return this.estEtanche ; 
    }

    public void setEstEtanche(boolean estEtanche) {
        this.estEtanche = estEtanche ; 
    }
    public double calculerCoutReparation() {
        if(estEtanche) {
            return 100 * 1.15 ; 
        }
        return 100 ; 

    }
    
    
    public void afficherDetails() {
            System.out.println("l'appareil de marque : " + this.marque + "\nmodel : " + this.model  +            "\nprix d'achat : " + this.prixAchat + "\n etat : " + etat ? "fonctionne" : "fonctionne pas" + " capacité de batterie " + capaciteBatterie + " etanche " + estEtanche) : 
        }

    public String getType() {
               return "Smartphone" ; 
        }



}
