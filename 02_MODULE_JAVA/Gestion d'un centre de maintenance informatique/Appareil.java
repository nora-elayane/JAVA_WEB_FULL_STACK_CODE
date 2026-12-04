
public abstract class Appareil {

    private int id;
    private String marque;
    private String model;
    private double prixAchat;
    private boolean etat = true;

    public Appareil(int id, String marque, String model,
                    double prixAchat, boolean etat) {

        this.id = id;
        this.marque = marque;
        this.model = model;
        this.prixAchat = prixAchat;
        this.etat = etat;
    }

    public int getId() {
        return this.id;
    }

    public String getMarque() {
        return this.marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrixAchat() {
        return this.prixAchat;
    }

    public void setPrixAchat(double prixAchat) {
        this.prixAchat = prixAchat;
    }

    public boolean isEtat() {
        return this.etat;
    }

    public void setEtat(boolean etat) {
        this.etat = etat;
    }

    public void afficherDetails() {
        System.out.println(
                "Appareil de marque : " + this.marque +
                        "\nModèle : " + this.model +
                        "\nPrix d'achat : " + this.prixAchat +
                        "\nÉtat : " + (this.etat ? "Fonctionne" : "Ne fonctionne pas")
        );
    }

    public abstract double calculerCoutReparation();

    public abstract String getType();

    @Override
    public String toString() {
        return "Appareil de marque : " + this.marque +
                "\nModèle : " + this.model +
                "\nPrix d'achat : " + this.prixAchat +
                "\nÉtat : " + (this.etat ? "Fonctionne" : "Ne fonctionne pas");
    }
}
