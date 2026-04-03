import java.util.*;

public class GrapheRoutier {
    private final Map<Integer, Sommet> sommets;
    private final Map<Integer, List<Rue>> adjacence;
    private final List<Rue> toutesLesRues;
    private int compteurIdSommet;

    public GrapheRoutier() {
        this.sommets = new HashMap<>();
        this.adjacence = new HashMap<>();
        this.toutesLesRues = new ArrayList<>();
        this.compteurIdSommet = 0;
    }

    public Sommet ajouterOuRecupererSommet(String nom) {
        for (Sommet s : sommets.values()) {
            if (s.getNom().equalsIgnoreCase(nom)) return s;
        }
        Sommet nouveau = new Sommet(nom, compteurIdSommet++);
        sommets.put(nouveau.getId(), nouveau);
        adjacence.put(nouveau.getId(), new ArrayList<>());
        return nouveau;
    }

    public void ajouterRue(Rue rue) {
        toutesLesRues.add(rue);
        adjacence.get(rue.getSommetDepart().getId()).add(rue);

        if (!rue.estSensUnique()) {
            Rue rueRetour = new Rue(rue.getSommetArrivee(), rue.getSommetDepart(),
                    rue.getNomRue(), rue.getDistance(),
                    rue.getTypeRue(), rue.estSensUnique());
            for (PointCollecte p : rue.getPointsCotePair()) {
                rueRetour.ajouterPointCollecte(p);
            }
            for (PointCollecte p : rue.getPointsCoteImpair()) {
                rueRetour.ajouterPointCollecte(p);
            }
            adjacence.get(rue.getSommetArrivee().getId()).add(rueRetour);
        }
    }

    public List<Rue> getRuesSortantes(Sommet s) {
        return adjacence.getOrDefault(s.getId(), Collections.emptyList());
    }

    public Collection<Sommet> getTousSommets() {
        return sommets.values();
    }

    public List<Rue> getToutesLesRues() {
        return toutesLesRues;
    }

    public int getNombreSommets() {
        return sommets.size();
    }

    public Sommet trouverSommet(String nom) {
        for (Sommet s : sommets.values()) {
            if (s.getNom().equalsIgnoreCase(nom)) return s;
        }
        return null;
    }

    public List<PointCollecte> getTousLesPointsCollecte() {
        List<PointCollecte> points = new ArrayList<>();
        for (Rue rue : toutesLesRues) {
            points.addAll(rue.getTousLesPoints());
        }
        return points;
    }
}
