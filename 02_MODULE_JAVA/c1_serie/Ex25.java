import java.util.Scanner ;
public class Ex25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in) ;
        int[][] matrice = new int[3][3] ;
        int sommeRows = 0 ;
        int sommeColumns = 0 ;
        int sommeDiagonal = 0 ;
        int pas = 0 ;
        for(int i = 0  ; i < 3 ; i++){
            for(int j = 0 ; j < 3 ; j++){
                System.out.println("donner le nombre de l'indice [" + i + "][" + j + "]" );
                int nb = input.nextInt() ;
                matrice[i][j] = nb ;
            }
        }

        for(int i = 0 ; i < 3 ; i++) {
            sommeRows = 0 ;
            for(int j = 0 ; j < 3 ; j++){
                sommeRows += matrice[i][j] ;
                if(pas == j){
                    sommeDiagonal += matrice[i][j] ;
                }
            }
            System.out.println("somme de ligne " + i + " : " + sommeRows);
            pas++ ;
        }
        for(int p = 0 ; p < 3 ; p++){
            sommeColumns = 0 ;
        for(int i = 0 ; i < 3 ; i++) {
                sommeColumns += matrice[i][p] ;

        }
            System.out.println("somme de column " + p + " : " + sommeColumns);

        }
        System.out.println("somme de diagonale est "  + sommeDiagonal);


        for(int[] elem : matrice) {
            for(int el : elem){
                System.out.print(el + " ");
            }
            System.out.println(" ");
        }
        int[][] tronspose = tronsposee(matrice) ;

        for(int[] elem : tronspose) {
            for(int el : elem){
                System.out.print(el + " ");
            }
            System.out.println(" ");
        }

        int[][] produit = produit(matrice , matrice) ;
        for(int[] elem : produit) {
            for(int el : elem){
                System.out.print(el + " ");
            }
            System.out.println(" ");
        }

    }

    public static int[][] tronsposee(int[][] matrice) {
        int[][] transpose = new int[3][matrice.length] ;
        for(int i = 0 ; i < 3 ; i++) {
            for(int j = 0 ; j < 3 ; j++) {
                transpose[i][j] = matrice[j][i] ;
            }
        }
        return transpose ;
    }
    public static int[][] produit(int[][] mat1 , int[][] mat2) {
        int lignes = mat1.length ;
        int columns = mat1[0].length ;
        int[][] produit = new int[lignes][columns] ;
        for(int i = 0 ; i < lignes ; i++) {
            for(int j = 0 ; j < columns ; j++) {
                produit[i][j] = mat1[i][j] * mat2[i][j] ;
            }
        }
        return  produit ;
    }
}