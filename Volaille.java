public abstract class Volaille {

    protected double poids;
    protected String numeroIdentification;
    protected int age; 

    public Volaille(String numeroIdentification, double poids, int age) {
        this.numeroIdentification = numeroIdentification;
        this.poids = poids;
        this.age = age;
    }

    public double getPoids() {
        return poids;
    }

    public String getNumeroIdentification() {
        return numeroIdentification;
    }

    public int getAge() {
        return age;
    }

    public void enregistrerPrix(double prix) {
        majPrix(prix);
    }

    public boolean isPretAAbattre() {
        return poids >= getPoidsAbattage();
    }

    public double calculerValeur() {
        if (isPretAAbattre()) {
            return poids * getPrixAuKilo();
        }
        return 0;
    }

    public abstract double getPrixAuKilo();
    public abstract double getPoidsAbattage();
    public abstract void majPrix(double nouveauPrix);
    public abstract void afficherDetails();
}
