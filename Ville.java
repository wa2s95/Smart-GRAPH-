import java.util.*;

    public class Ville {

        // La map qui représente ton graphe : chaque intersection a une liste de voisines
        private Map<String, List<String>> voisin = new HashMap<>();


        // Ajouter une connexion (rue) entre deux intersections A et B
        public void ajouterArete(String a, String b) {

            // Si la clé 'a' n'existe pas encore, on crée une liste vide
            if (!voisin.containsKey(a)) {
                voisin.put(a, new ArrayList<>());
            }

            // Si la clé b n'existe pas encore, on crée une liste vide
            if (!voisin.containsKey(b)) {
                voisin.put(b, new ArrayList<>());
            }

            // ajoute b dans les voisins de a
            voisin.get(a).add(b);

            // ajoute a dans les voisins de b (
            voisin.get(b).add(a);
        }


        // Renvoyer la liste des voisins d'une intersection
        public List<String> getVoisins(String sommet) {

            // Si on connaît ce sommet, on renvoie ses voisins
            if (voisin.containsKey(sommet)) {
                return voisin.get(sommet);
            }

            // Sinon, on renvoie une liste vide pour éviter les erreurs
            return new ArrayList<>();
        }

        }
