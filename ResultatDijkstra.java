import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class ResultatDijkstra {
    private Map<Integer, Double> distances;
    private Map<Integer, Integer> predecesseurs;

    public ResultatDijkstra(Map<Integer, Double> distances, Map<Integer, Integer> predecesseurs) {
        this.distances = distances;
        this.predecesseurs = predecesseurs;
    }

    public double getDistance(int idSommet) {
        return distances.getOrDefault(idSommet, Double.POSITIVE_INFINITY);
    }

    public List<Integer> getChemin(int idDestination) {
        List<Integer> chemin = new ArrayList<>();
        Integer courant = idDestination;

        while (courant != null) {
            chemin.add(0, courant);
            courant = predecesseurs.get(courant);
        }

        return chemin;
    }
}
