import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Elevage {

    private List<Volaille> volailles;

    public Elevage() {
        volailles = new ArrayList<>();
    }

    public void enregistrerVolaille(Volaille v) {
        volailles.add(v);
    }

    public void afficherVolailles() {
        for (Volaille v : volailles) {
            v.afficherDetails();
        }
    }

    public List<Volaille> trierVolaillesAAbattre() {
        List<Volaille> aAbattre = new ArrayList<>();

        for (Volaille v : volailles) {
            if (v.isPretAAbattre()) {
                aAbattre.add(v);
            }
        }

        aAbattre.sort(Comparator.comparingDouble(Volaille::getPoids));
        return aAbattre;
    }

    public double evaluerPrixTotal() {
        double total = 0;
        for (Volaille v : volailles) {
            total += v.calculerValeur();
        }
        return total;
    }

    public double calculerRevenusEstimes() {
        return evaluerPrixTotal();
    }
}
