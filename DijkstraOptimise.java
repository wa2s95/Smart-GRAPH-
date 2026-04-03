import java.util.*;

public class DijkstraOptimise {
    private final GrapheRoutier graphe;
    private final int n;

    public DijkstraOptimise(GrapheRoutier graphe) {
        this.graphe = graphe;
        this.n = graphe.getNombreSommets();
    }

    public ResultatDijkstra calculer(Sommet source) {
        double[] distances = new double[n];
        int[] predecesseurs = new int[n];
        boolean[] visite = new boolean[n];

        Arrays.fill(distances, Double.POSITIVE_INFINITY);
        Arrays.fill(predecesseurs, -1);

        distances[source.getId()] = 0;

        PriorityQueue<NoeudDistance> file = new PriorityQueue<>();
        file.offer(new NoeudDistance(source.getId(), 0));

        while (!file.isEmpty()) {
            NoeudDistance courant = file.poll();
            int idCourant = courant.id;

            if (visite[idCourant]) continue;
            visite[idCourant] = true;

            Sommet sommetCourant = null;
            for (Sommet s : graphe.getTousSommets()) {
                if (s.getId() == idCourant) {
                    sommetCourant = s;
                    break;
                }
            }

            if (sommetCourant == null) continue;

            for (Rue rue : graphe.getRuesSortantes(sommetCourant)) {
                int idVoisin = rue.getSommetArrivee().getId();
                double nouvelleDist = distances[idCourant] + rue.getDistance();

                if (nouvelleDist < distances[idVoisin]) {
                    distances[idVoisin] = nouvelleDist;
                    predecesseurs[idVoisin] = idCourant;
                    file.offer(new NoeudDistance(idVoisin, nouvelleDist));
                }
            }
        }

        return new ResultatDijkstra(distances, predecesseurs);
    }

    private class NoeudDistance implements Comparable<NoeudDistance> {
        int id;
        double distance;

        NoeudDistance(int id, double distance) {
            this.id = id;
            this.distance = distance;
        }

        @Override
        public int compareTo(NoeudDistance autre) {
            return Double.compare(distance, autre.distance);
        }
    }

    public class ResultatDijkstra {
        public final double[] distances;
        public final int[] predecesseurs;

        public ResultatDijkstra(double[] distances, int[] predecesseurs) {
            this.distances = distances;
            this.predecesseurs = predecesseurs;
        }
    }
}
