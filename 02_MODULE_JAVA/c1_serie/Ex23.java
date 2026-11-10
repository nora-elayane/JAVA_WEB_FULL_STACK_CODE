public class Ex23 {
    public static void main (String[] args) {
        int[] table = {1 , 2 , 2 , 3 , 1 , 1 } ;
        String res = " " ;
        for(int i = 0 ; i < table.length ; i++) {
            int freq = 0 ;
            for(int j = 0 ; j < table.length ; j++) {
                if(table[i] == table[j]) {
                    freq++ ;
                }
            }
            res += " " + table[i] + " : " + freq + " | ";
        }
        System.out.println(res) ;


    }
}