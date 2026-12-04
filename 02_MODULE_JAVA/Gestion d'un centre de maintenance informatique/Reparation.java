public class Reparation {

    private int id ; 
    private Appareil appareil ; 
    private Technicien technicien ; 
    private String descriptionPanne ; 
    private String statut = "EN_ATTENTE" ; 
    private double coutMainOeuvre ; 

    public Reparation(int id , Appareil appareil , String descriptionPanne , String statut , double coutMainOeuvre , Technicien technicien) {
        this.id = id ; 
        this.appareil = appareil ; 
        this.descriptionPanne = descriptionPanne ; 
        this.statut = statut ; 
        this.coutMainOeuvre =  coutMainOeuvre ; 
        this.technicien = affecterTechnicien(Technicien technicien) ; 
    }

    public int getId() {
        return id ;
    }
     public Technicien getTechnicien() {
        return technicien ;
    }
    
    
    
    public Appareil getAppareil() {
        return appareil ;
    }
    public void setAppareil(Appareil appareil) {
        if(!statut.equals("- ANNULEE")){
        this.appareil  = appareil;}
    }
    
    public String getDescriptionPanne() {
        return descriptionPanne ;
    }
    
    public String getStatut() {
        return statut ;
    }
    
    public void setStatut(String statut) {
        if(statut.equals("EN_ATTENTE") || statut.equals("EN_COURS") || statut.equals("TERMINEE") || statut.equals("- ANNULEE") ){
         this.statut = statut ;
            }
    }

    public double getCoutMainOeuvre() {
        return coutMainOeuvre ;
    }


    public void affecterTechnicien(Technicien t) {
        if(t.isActif) {
            this.technicien = t ; 
        }
    }

    public void demarrerReparation() {
            if(statut.equals("TERMINEE")) {
                            return ; 
                    }
            statut = "EN_COURS" ; 
    }

    public void terminerReparation() {
        statut = "TERMINEE" ; 
        technicien.effectuerReparation() ; 
    }
    
    public void annulerReparation() {
        statut = "ANNULEE" ; 
    }

    public double calculerFacture() {
        return appareil.calculerCoutReparation() + coutMainOeuvre ; 
    }

    public void afficherReparation() {
        System.out.println("Reparation de id : " + id ) ; 
    }
    



    

    
    


}
