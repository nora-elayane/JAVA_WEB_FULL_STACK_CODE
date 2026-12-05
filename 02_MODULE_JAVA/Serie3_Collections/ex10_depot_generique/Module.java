package ex10_depot_generique;

public class Module implements Identifiable{
    private int id ;
    private String name ;
    public Module(int id , String name) {
        this.id = id ;
        this.name = name ;
    }
    @Override
    public int getId() {
        return id ;
    }
}
