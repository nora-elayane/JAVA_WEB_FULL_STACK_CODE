public class Ex26 {
    public static void main (String[] args) {
        String chaine = "Nora Elayane" ;
        System.out.println("la longueure de la chaine " + chaine + " est : " + chaine.length());

        System.out.println(chaine.toUpperCase() );
        System.out.println(chaine.substring(0 , 1));
        System.out.println(chaine.substring(chaine.length() - 1 , chaine.length()  ));
    }
}