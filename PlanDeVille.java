import java.util.*;

public class PlanDeVille {

    private List<Secteur> secteurs = new ArrayList<>();

    public void ajouterSecteur(Secteur s) {
        secteurs.add(s);
    }

    public List<Secteur> getSecteurs() { return secteurs; }

    public void ajouterVoisin(Secteur a, Secteur b) {
        a.ajouterVoisin(b);
        b.ajouterVoisin(a);
    }

    public List<Secteur> getVoisins(Secteur s) {
        return s.getVoisins();
    }
}
