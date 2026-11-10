import java.util.Arrays;

public class Ex21{
     public static void main (String[] args) {
         int[] table = {13 , 18 , 43 , 3 , 9 , 32} ;
         int[] n = Arrays.stream(table).sorted().toArray() ;
         boolean permute = true ;
         while(permute){
             permute = false ;
         for(int i = 1 ; i < table.length  ; i++) {
             if(table[i -1] > table[i]){
                 int c = table[i -1] ;
                 table[i -1] = table[i] ;
                 table[i] = c ;
                 permute = true ;

             }}

         }
         for(int elem : table) {
             System.out.println(elem);
         }
    }

}