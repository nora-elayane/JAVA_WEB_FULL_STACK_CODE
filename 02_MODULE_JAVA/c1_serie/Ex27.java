import java.util.Locale;

public class Ex27 {
    public static void main (String[] args) {
        String chaine= "Nora elayane" ;
        String voyelles = "aeuioy" ;
        int compt = 0 ;
        for(int i = 0 ; i < chaine.length() ; i++){
            for(int j = 0 ; j < voyelles.length() ; j++) {
            if(chaine.toLowerCase(Locale.ROOT).charAt(i) == voyelles.charAt(j)) {
                compt++ ;
            }
        }}
        System.out.println(compt);
    }
}