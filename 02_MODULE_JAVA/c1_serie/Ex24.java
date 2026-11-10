public class Ex24 {
    public static void main(String[] args) {
        int[] table = {12 , 4 , 5 , 34 , 9 } ;
        int fin = table[table.length - 1] ;

        for(int i = table.length -1 ; i > 0 ; i--) {
            table[i] = table[i-1] ;
        }
        table[0] = fin ;

        for(int elem : table) {
            System.out.println(elem);
        }
        
    }
}