public class Imprimante extends Appareil {
    
        private String typeImpression ; 
        private int nombrePages ; 
        
        public Imprimante(int id , String marque , String model , double prixAchat , boolean etat , String typeImpression , int nombrePages) {

    super(id , model , marque , prixAchat , etat) ; 
    this.typeImpression = typeImpression ; 
    this.nombrePages = nombrePages ; 
}

         public String getTypeImpression() {
                return this.typeImpression ; 
         }
            
         public void setTypeImpression( String typeImpression) {
                this.typeImpression = typeImpression ; 
         }

         public int getNombrePages() {
            return this.nombrePages ; 
         }

         public setNombrePages(int nombrePages) {
            this.nombrePages = nombrePages ; 
         }

        public double calculerCoutReparation() {
            if(nombrePages > 10000) {
                return 80 * 1.3 ; 
            }
            return 80 ; 
        }

        public String getType() {
            return "Imprimante" ; 
        }

public void afficherDetails() {
            System.out.println("l'appareil de marque : " + this.marque + "\nmodel : " + this.model  +            "\nprix d'achat : " + this.prixAchat + "\n etat : " + etat ? "fonctionne" : "fonctionne pas" + " type impression" + typeImpression + " nombre de pages " + nombrePages) ;
        }
}
