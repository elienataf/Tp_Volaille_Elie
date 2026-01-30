public class Canard extends Volaille {

    private static double prixAuKilo;
    private static final double POIDS_ABATTAGE = 3.5; // kg

    public Canard(String numeroIdentification, double poids, int age) {
        super(numeroIdentification, poids, age);
    }

    @Override
    public double getPrixAuKilo() {
        return prixAuKilo;
    }

    @Override
    public double getPoidsAbattage() {
        return POIDS_ABATTAGE;
    }

    @Override
    public void majPrix(double nouveauPrix) {
        prixAuKilo = nouveauPrix;
    }

    @Override
    public void afficherDetails() {
        System.out.println(
            "Canard | ID: " + numeroIdentification +
            " | Poids: " + poids + " kg" +
            " | Prix/kg: " + prixAuKilo +
            " | Prêt à abattre: " + isPretAAbattre()
        );
    }
}
