import java.util.*;

public class RechercheItineraire {

    public static List<String> bfs(PlanDeVilles plan, String depart, String arrivee) { // on fait le bfs par raport au intersection car comme on est pas dans un graph pondéré la rue vaut 1 ou à la même valeur entre chaque intersection

        Queue<String> file = new LinkedList<>();
        Map<String, String> precedent = new HashMap<>();
        Set<String> visite = new HashSet<>();// liste contenant les intersection visité

        file.add(depart);
        visite.add(depart);

        while (!file.isEmpty()) {
            String intersection = file.poll();

            if (intersection.equals(arrivee)) {
                break;
            }

            for (Rue rue : plan.getPlan().get(intersection).connexion) {
                String voisin = rue.getFin();

                if (!visite.contains(voisin)) {
                    visite.add(voisin);
                    precedent.put(voisin, intersection);
                    file.add(voisin);
                }
            }
        }


        List<String> chemin = new ArrayList<>();
        String interArrive = arrivee;

        if (!arrivee.equals(depart) && !precedent.containsKey(arrivee)) {// on vérifie qu'on a bien un une arrivé
            chemin.add("IMPOSSIBLE");
            return chemin;
        }

        while (interArrive != null && !interArrive.equals(depart)) {
            chemin.add(0, interArrive);
            interArrive = precedent.get(interArrive);
        }

        chemin.add(0, depart);
        return chemin;
    }

    // Chemin complet jusqu'à un point de collecte
    public static String trouverChemin(PlanDeVilles plan, String depart, PtCollecte pt) {

        String rueNom = pt.getRueNom();
        int numero = pt.getNumero();

        int nbPoints = plan.getNbPointsRue(rueNom);// on vérifie si on a des numéros de rue
        if (nbPoints <= 0) {
            return "La rue " + rueNom + " n'a pas de numéros.";
        }

        String[] extremite = plan.getExtremitesRue(rueNom);// on vérifie si on a bien des intersection au bout de la rue
        if (extremite == null || extremite.length != 2) {
            return "Rue " + rueNom + " introuvable dans les extrémités.";
        }

        String interA = extremite[0]; // début
        String interB = extremite[1]; // fin

        // BFS vers les extrémité de la rue pour trouver le meilleur chemin
        List<String> cheminA = bfs(plan, depart, interA);
        List<String> cheminB = bfs(plan, depart, interB);

        boolean impossibleA = cheminA.contains("IMPOSSIBLE");
        boolean impossibleB = cheminB.contains("IMPOSSIBLE");

        if (impossibleA && impossibleB) {
            return "Aucun chemin trouvé vers la rue " + rueNom;
        }
        // on enregistre le nombre d'intersection pour A et pour B
        int edgesA =cheminA.size() - 1;
        int edgesB = cheminB.size() - 1;

        int segmentsA = numero - 1;          // nb de segments dans la rue côté A (1 → numero)
        int segmentsB = nbPoints - numero;   // nb de segments côté B (nbPoints → numero)

        List<String> cheminFinal;

        if (edgesA < edgesB) { // si le nombre d'intersection par A est plus petit on passe par A
            cheminFinal = new ArrayList<>(cheminA);
            for (int i = 1; i <= numero; i++) {
                cheminFinal.add(rueNom + "_" + i);
            }

        } else if (edgesB < edgesA) { // si c'est l'inverse on passe par B
            cheminFinal = new ArrayList<>(cheminB);
            for (int i = nbPoints; i >= numero; i--) {
                cheminFinal.add(rueNom + "_" + i);
            }

        } else { // et si on à le même nombre, on regarde quel est le chemin le plus cour en nombre d'arrète
            if (segmentsA <= segmentsB) {
                cheminFinal = new ArrayList<>(cheminA);
                for (int i = 1; i <= numero; i++) {
                    cheminFinal.add(rueNom + "_" + i);
                }
            } else {
                cheminFinal = new ArrayList<>(cheminB);
                for (int i = nbPoints; i >= numero; i--) {
                    cheminFinal.add(rueNom + "_" + i);
                }
            }
        }

        return "Chemin vers " + pt.getSommetNom() + " : " + cheminFinal;
    }
}
