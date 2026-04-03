import java.util.*;

public class ParcoursPrefixe {
    private final List<Sommet> ordre;
    private final double distanceTotale;

    public ParcoursPrefixe(ArbreCouvrantMinimum mst, Sommet racine, MatriceDistances matrice) {
        ordre = new ArrayList<>();

        if (mst.getAretes().isEmpty()) {
            ordre.add(racine);
            ordre.add(racine);
            distanceTotale = 0;
            return;
        }

        Map<Sommet, List<Sommet>> arbreAdj = new HashMap<>();
        for (ArbreCouvrantMinimum.AreteArbre a : mst.getAretes()) {
            arbreAdj.computeIfAbsent(a.depart, k -> new ArrayList<>()).add(a.arrivee);
            arbreAdj.computeIfAbsent(a.arrivee, k -> new ArrayList<>()).add(a.depart);
        }

        parcourirDFS(racine, null, arbreAdj, new HashSet<>());
        ordre.add(racine);

        distanceTotale = calculerDistance(matrice);
    }

    private void parcourirDFS(Sommet courant, Sommet parent, Map<Sommet, List<Sommet>> arbre, Set<Sommet> visites) {
        ordre.add(courant);
        visites.add(courant);

        for (Sommet voisin : arbre.getOrDefault(courant, Collections.emptyList())) {
            if (!voisin.equals(parent) && !visites.contains(voisin)) {
                parcourirDFS(voisin, courant, arbre, visites);
            }
        }
    }

    private double calculerDistance(MatriceDistances matrice) {
        double total = 0;
        for (int i = 0; i < ordre.size() - 1; i++) {
            double d = matrice.getDistance(ordre.get(i), ordre.get(i + 1));
            if (d == Double.POSITIVE_INFINITY) return Double.POSITIVE_INFINITY;
            total += d;
        }
        return total;
    }

    public List<Sommet> getOrdre() {
        return ordre;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public void afficher() {
        System.out.println("\n===== PARCOURS PREFIXE (SHORTCUTTING) =====");
        if (ordre.size() <= 2) {
            System.out.println("Aucun point accessible");
        } else {
            System.out.print("Ordre : ");
            for (int i = 0; i < ordre.size(); i++) {
                System.out.print(ordre.get(i));
                if (i < ordre.size() - 1) System.out.print(" -> ");
            }
            System.out.println("\nDistance : " +
                    (distanceTotale == Double.POSITIVE_INFINITY ? "infini" : distanceTotale + "m"));
        }
        System.out.println("============================================\n");
    }
}
