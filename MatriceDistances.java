import java.util.*;

public class MatriceDistances {
    private final double[][] distances;
    private final List<Sommet> sommetsImportants;
    private final Map<Integer, Integer> idVersIndex;

    public MatriceDistances(GrapheRoutier graphe, List<Sommet> sommetsImportants) {
        this.sommetsImportants = sommetsImportants;
        int taille = sommetsImportants.size();
        this.distances = new double[taille][taille];
        this.idVersIndex = new HashMap<>();

        for (int i = 0; i < taille; i++) {
            idVersIndex.put(sommetsImportants.get(i).getId(), i);
        }

        calculer(graphe);
    }

    private void calculer(GrapheRoutier graphe) {
        DijkstraOptimise dijkstra = new DijkstraOptimise(graphe);

        for (int i = 0; i < sommetsImportants.size(); i++) {
            Sommet source = sommetsImportants.get(i);
            DijkstraOptimise.ResultatDijkstra resultat = dijkstra.calculer(source);

            for (int j = 0; j < sommetsImportants.size(); j++) {
                if (i != j) {
                    Sommet destination = sommetsImportants.get(j);
                    distances[i][j] = resultat.distances[destination.getId()];
                }
            }
        }
    }

    public double getDistance(Sommet depart, Sommet arrivee) {
        Integer i = idVersIndex.get(depart.getId());
        Integer j = idVersIndex.get(arrivee.getId());
        return (i != null && j != null && i != j) ? distances[i][j] : 0;
    }

    public void afficher() {
        System.out.println("\n===== MATRICE DES DISTANCES =====");
        System.out.printf("%-12s", "");
        for (Sommet s : sommetsImportants) {
            System.out.printf("%-12s", s.getNom());
        }
        System.out.println();

        for (int i = 0; i < sommetsImportants.size(); i++) {
            System.out.printf("%-12s", sommetsImportants.get(i).getNom());
            for (int j = 0; j < sommetsImportants.size(); j++) {
                if (i == j) {
                    System.out.printf("%-12s", "-");
                } else if (distances[i][j] == Double.POSITIVE_INFINITY) {
                    System.out.printf("%-12s", "inf");
                } else {
                    System.out.printf("%-12.1f", distances[i][j]);
                }
            }
            System.out.println();
        }
        System.out.println("=================================\n");
    }
}
