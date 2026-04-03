import java.util.*;

public class BFS {

    public static int distance(Ville ville, String depart, String arrivee) {

        // Une file d'attente pour parcourir les sommets
        Queue<String> file = new LinkedList<>();

        Map<String, Integer> distance = new HashMap<>();

        // On commence au point de départ
        file.add(depart);
        distance.put(depart, 0);

        while (!file.isEmpty()) {

            // On enlève un sommet de la file
            String sommet = file.poll();

            int d = distance.get(sommet);

            // Si on a trouvé l'arrivée on renvoie la distance
            if (sommet.equals(arrivee)) {
                return d;
            }

            // Parcours des voisins
            for (String voisin : ville.getVoisins(sommet)) {

                // Si le voisin n'a jamais été visité
                if (!distance.containsKey(voisin)) {

                    distance.put(voisin, d + 1); // on augmente la distance
                    file.add(voisin); // on ajoute le voisin dans la file
                }
            }
        }

        // Si on ne trouve pas de chemin
        return Integer.MAX_VALUE;
    }

    public static List<String> chemin(Ville ville, String depart, String arrivee) {

        Queue<String> file = new LinkedList<>();

        Map<String, String> parent = new HashMap<>();

        file.add(depart);
        parent.put(depart, null); // le départ n'a pas de parent

        // BFS classique
        while (!file.isEmpty()) {

            String sommet = file.poll();

            if (sommet.equals(arrivee)) {
                break;
            }

            for (String voisin : ville.getVoisins(sommet)) {

                if (!parent.containsKey(voisin)) {

                    parent.put(voisin, sommet); // on enregistre le parent
                    file.add(voisin);
                }
            }
        }

        // Maintenant on reconstruit le chemin depuis l'arrivée
        List<String> chemin = new ArrayList<>();

        if (!parent.containsKey(arrivee)) {
            return chemin; // chemin vide si pas de chemin
        }

        String sommet = arrivee;

        while (sommet != null) {
            chemin.add(sommet);
            sommet = parent.get(sommet); // remonte vers le départ
        }

        // Le chemin est à l'envers on le renverse
        Collections.reverse(chemin);

        return chemin;
    }
}
