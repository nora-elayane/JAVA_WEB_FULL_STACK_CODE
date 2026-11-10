import java.util.Locale;

public class Ex28 {
    public static void main(String[] args) {
        String  chaine = "Esope reste ici et se repose" ;
        chaine = chaine.toLowerCase(Locale.ROOT).replace(" " , "") ;
        int rev = chaine.length()   - 1;
        boolean palindrome = true ;
        for(int i = 0 ; i < chaine.length()/2 ; i++) {
            if(!chaine.substring(i , i + 1).equals(chaine.substring(rev , rev + 1))){
                palindrome = false ;
                break ;
            }
            rev-- ;
        }

       String res =  palindrome ? " est palindrome " : " est pas palindrome " ;
        System.out.println(chaine + res);
    }
}