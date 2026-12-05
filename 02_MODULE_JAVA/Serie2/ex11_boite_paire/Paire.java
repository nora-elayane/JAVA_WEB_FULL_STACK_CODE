package ex11_boite_paire;

public class Paire <K , V>{
    private K key ;
    private V value ;
    public Paire(K key , V value) {
        this.key = key ;
        this.value = value ;
    }
    public K getKey() {
        return key ;
    }
    public V getValue() {
        return value ;
    }
    public void afficherPaire(){
        System.out.println(key + " , " + value);
    }
}
