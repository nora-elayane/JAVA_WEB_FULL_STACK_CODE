public class Ex19 {
    public static void main (String[] args) {
        int[] tab = {3 ,  6 , 8 , 12} ;
        int nb = 13 ;
        System.out.println(recherche(tab , nb));
    }
    public static int recherche(int[] tab , int nb) {
        for(int i = 0 ; i < tab.length ; i++) {
         //  int rech =  tab[i] == nb ? i : -1 ;
            if(tab[i] == nb ) {
                return i ;
            }
        }
        return -1 ;
    }
}