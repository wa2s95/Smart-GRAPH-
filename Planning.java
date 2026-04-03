import java.util.*;

public class Planning {

    private List<JourCollecte> jours = new ArrayList<>();

    public void ajouterJour(JourCollecte j) {
        jours.add(j);
    }

    public List<JourCollecte> getJours() {
        return jours; }

    public void afficher() {
        for (JourCollecte j : jours) {
            System.out.print(j + " : ");
            for (Secteur s : j.getSecteurs()) {
                System.out.print(s.getNom() + " ");
            }
            System.out.println(" | Total : " + j.getQuantiteTotale() + " tonnes");
        }
        System.out.println();
    }
}
