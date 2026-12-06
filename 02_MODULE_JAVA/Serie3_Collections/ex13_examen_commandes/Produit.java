package ex13_examen_commandes;
 abstract class Produit {
     private String code ;
     private double prixHT ;
     private int stock ;
     public Produit(String code , double prixHT , int stock) {
         this.code = code ;
         this.prixHT = prixHT ;
         this.stock = stock ;
     }

     public int getStock() {
         return stock;
     }

     public String getCode() {
         return code;
     }

     public double getPrixHT() {
         return prixHT;
     }

     public abstract double tauxTVA() ;

    public double prixTTC() {
        return prixHT + prixHT * tauxTVA() ;
    }
    public void retirer(int qte) throws StockInsuffisantException {
        if(stock == 0) throw new StockInsuffisantException("Stock insuffisant !!") ;
       stock -=  qte ;
    }


}
