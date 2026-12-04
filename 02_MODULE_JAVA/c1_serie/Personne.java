public class Personne {
    private String name ;
    private String prenom ;
    private int age ;

    public Personne(){} ;
    public Personne(String name , String prenom , int age) {
        this.name = name ;
        this.prenom = prenom ;
        this.age = age ;
    }
    public Personne(String name , String prenom) {
        this.name = name ;
        this.prenom = prenom ;
    }
    public String getName() {
        return this.name ;
    }
    public String getPrenom() {
        return this.prenom ;
    }

    public String toString(){
        return "Name : " + this.name + " \n Last name : " + this.prenom + " \nAge : " + this.age ;
    }
    public boolean equals(Personne other) {
        return this.age == other.getAge() ;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public int getAge() {
        return this.age ;
    }
    public void setName(String name) {
        this.name = name ;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom ;
    }
    public void setAge(int age) {
        if(age > 0) {
            this.age = age ;
        }else{
            System.out.println("invalid value");
        }
    }
    public static void main(String[] args) {

    }
}