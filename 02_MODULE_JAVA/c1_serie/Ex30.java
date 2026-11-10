public class Ex30 {
    public static void main(String[] args) {
        String chaine1 = "chien" ;
        String chaine2 = "niche" ;
        boolean anagramme = false;
        int t = 0 ;
        if(chaine1.length() == chaine2.length()) {
            for(int i = 0 ; i < chaine1.length() ; i++) {
                if(chaine1.contains(chaine2.substring(i , i+ 1))) {
                    t++ ;
                }
            }
            if(t == chaine1.length()){
                anagramme = true ;
            }
        }
        String res = anagramme ? " est anagammes " : " pas anagammes" ;
        System.out.println(chaine1 + " est " + chaine2 + res);
    }
}