public class Ex29 {
    public static void main(String[] args) {
        StringBuilder chaine = new StringBuilder("Nora") ;
        chaine.append(" Elayane")  ;
        System.out.println(chaine);
        System.out.println(chaine.reverse());

        String ch2 = "Nora elayane java web full stack" ;
        String[] ch = ch2.split((" ")) ;
        System.out.println("le nombre de mots est : " + ch.length);
        String maxi = ch[0] ;
        int tot = maxi.length() ;
        for( String elem : ch) {
            if(elem.length() >= tot) {
                tot  = elem.length() ;
                maxi = elem ;
            }
        }
        System.out.println("le mot le plus long est : " + maxi );

    }
}