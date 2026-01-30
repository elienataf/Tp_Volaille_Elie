public class Main {

    public static void main(String[] args) {

        Elevage elevage = new Elevage();

        Canard cTemp = new Canard("TEMP", 0, 3);
        cTemp.majPrix(6.5);

        Poulet pTemp = new Poulet("TEMP", 0, 3);
        pTemp.majPrix(4.2);

        elevage.enregistrerVolaille(new Canard("C001", 3.8, 10));
        elevage.enregistrerVolaille(new Canard("C002", 3.2, 9));
        elevage.enregistrerVolaille(new Poulet("P001", 2.5, 8));
        elevage.enregistrerVolaille(new Poulet("P002", 1.9, 7));

        System.out.println("Toutes les volailles");
        elevage.afficherVolailles();

        System.out.println("\n Volailles prêtes à abattre (triées par poids)");
        for (Volaille v : elevage.trierVolaillesAAbattre()) {
            v.afficherDetails();
        }

        System.out.println("\nRevenus estimés : " +
                elevage.calculerRevenusEstimes() + " €");
    }
}
