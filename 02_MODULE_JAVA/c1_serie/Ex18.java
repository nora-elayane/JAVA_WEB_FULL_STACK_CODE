import java.util.Scanner ;
public class Ex18 {
    public static void main (String[] args) {
            Scanner input = new Scanner(System.in) ;
            System.out.println("Donner un nombre ");
            int nb = input.nextInt() ;
            int[] tab = new int[nb] ;
            int somme = 0 ;
            for(int i = 0 ; i < nb  ; i++) {
                System.out.println("donner le nombre de l'indice : " + i);
                int elem = input.nextInt() ;
                tab[i] = elem ;
                somme += elem ;
            }

            int max = tab[0] ;
            int min = tab[0] ;
            for(int elem : tab) {
                if(elem > max) {
                    max = elem ;
                }
                if(elem < min ) {
                    min = elem ;
                }
            }
        System.out.println("le nombre minimal : " + min);
        System.out.println("le nombre maximal : " + max);
        System.out.println("La somme : " + somme);
        System.out.println("la moyenne : " + ((double) somme / nb ));

    }
}