public class Ex20 {
    public static void main (String[] args) {
        int[] tableau = {15 , 56 , 87 ,9 , 3 ,4} ;
        for(int i = 0 ; i < tableau.length/2 ; i++) {
           int pr = tableau[i] ;
           int dr = tableau[tableau.length - 1 - i] ;
           tableau[i] = dr ;
           tableau[tableau.length - 1 - i] = pr ;

            }

        for(int elem : tableau){
            System.out.println(elem);
        }
        }


}