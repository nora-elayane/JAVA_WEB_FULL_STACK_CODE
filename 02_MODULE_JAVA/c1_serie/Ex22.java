public class Ex22 {
    public static void main (String[] args) {
        int[] t = {1 , 1 , 12 , 15 , 45 , 8 , 98 , 12 , 8 , 3 , 3 } ;
        for ( int i = 0 ; i < t.length ; i++) {
            for(int j = 0 ; j < t.length ; j++) {
                if( j != i ) {
                    if(t[i] == t[j]) {
                        t[j] = 0 ;
                    }
                }
            }
        }
        for(int elem : t){
            System.out.println(elem);
        }
    }
}