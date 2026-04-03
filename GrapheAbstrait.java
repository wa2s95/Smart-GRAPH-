
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * Classe abstraite representant un graphe generique.
 */
public abstract class GrapheAbstrait implements GrapheOperations {

    // Map associant chaque identifiant de sommet a son objet Sommet
    protected Map<Integer, Sommet> sommets;

    // Liste de toutes les aretes du graphe
    protected List<Arete> aretes;

    // Indique si le graphe a ete prepare pour un cas specifique
    protected boolean graphePrepare;

    // Cas pour lequel le graphe a ete prepare
    protected int casPrepare;

    /**
     * Constructeur du graphe abstrait.
     */
    public GrapheAbstrait() {
        this.sommets = new HashMap<>();
        this.aretes = new ArrayList<>();
        this.graphePrepare = false;
        this.casPrepare = 0;
    }

    /**
     * Retourne un sommet existant ou en cree un nouveau si necessaire.
     * @param id Identifiant du sommet
     * @return Le sommet correspondant
     */
    protected Sommet getOuCreerSommet(int id) {
        if (!sommets.containsKey(id)) {
            sommets.put(id, new Sommet(id));
        }
        return sommets.get(id);
    }

    /**
     * Retourne un sommet par son identifiant.
     * @param id Identifiant du sommet
     * @return Le sommet ou null s'il n'existe pas
     */
    public Sommet getSommet(int id) {
        return sommets.get(id);
    }

    /**
     * Retourne la map des sommets.
     * @return Map des sommets
     */
    public Map<Integer, Sommet> getSommets() {
        return sommets;
    }

    /**
     * Retourne la liste des aretes.
     * @return Liste des aretes
     */
    public List<Arete> getAretes() {
        return aretes;
    }

    /**
     * Retourne le nombre de sommets.
     * @return Nombre de sommets
     */
    @Override
    public int getNombreSommets() {
        return sommets.size();
    }

    /**
     * Retourne le nombre d'aretes.
     * @return Nombre d'aretes
     */
    @Override
    public int getNombreAretes() {
        return aretes.size();
    }

    /**
     * Verifie si un sommet existe dans le graphe.
     * @param idSommet Identifiant du sommet
     * @return true si le sommet existe
     */
    @Override
    public boolean sommetExiste(int idSommet) {
        return sommets.containsKey(idSommet);
    }

    /**
     * Reinitialise l'etat de parcours de toutes les aretes.
     */
    @Override
    public void reinitialiserAretes() {
        for (Arete a : aretes) {
            a.reinitialiser();
        }
    }

    /**
     * Affiche le graphe dans la console.
     */
    @Override
    public void afficherGraphe() {
        System.out.println("\n=== AFFICHAGE DU GRAPHE ===");
        System.out.println("Nombre de sommets : " + getNombreSommets());
        System.out.println("Nombre d'aretes : " + getNombreAretes());

        if (aretes.isEmpty()) {
            System.out.println("\n[ATTENTION] Le graphe est vide !");
            return;
        }

        System.out.println("\nListe des aretes :");
        for (Arete a : aretes) {
            System.out.println("  " + a);
        }
        System.out.println("\nDegres des sommets :");
        for (Sommet s : sommets.values()) {
            System.out.println("  Sommet " + s.getId() + " : degre = " + s.getDegre());
        }

        System.out.println("\nSommets disponibles : ");
        StringBuilder sb = new StringBuilder();
        for (Integer id : sommets.keySet()) {
            sb.append(id).append(" ");
        }
        System.out.println("  " + sb.toString().trim());
    }

    /**
     * Trouve le plus court chemin entre deux sommets avec BFS.
     * Methode generique utilisable par tous les types de graphes.
     * @param depart Identifiant du sommet de depart
     * @param arrivee Identifiant du sommet d'arrivee
     * @return Liste des aretes du plus court chemin
     */
    protected List<Arete> bfsCheminAretes(int depart, int arrivee) {
        Map<Integer, Integer> predecesseur = new HashMap<>();
        Map<Integer, Arete> areteUtilisee = new HashMap<>();
        Queue<Integer> file = new LinkedList<>();

        file.add(depart);
        predecesseur.put(depart, -1);

        while (!file.isEmpty()) {
            int courant = file.poll();

            if (courant == arrivee) {
                break;
            }

            Sommet sommetCourant = sommets.get(courant);
            if (sommetCourant == null) {
                continue;
            }

            for (Arete a : sommetCourant.getAretesAdjacentes()) {
                Sommet voisin = null;

                // Determiner le voisin selon le type d'arete
                if (a.estOrientee()) {
                    // Pour les aretes orientees, on ne peut aller que dans le sens de l'arc
                    if (a.getDepart().getId() == courant) {
                        voisin = a.getArrivee();
                    }
                } else {
                    // Pour les aretes non orientees, on peut aller dans les deux sens
                    voisin = a.getSommetOppose(sommetCourant);
                }

                if (voisin != null) {
                    int voisinId = voisin.getId();
                    if (!predecesseur.containsKey(voisinId)) {
                        predecesseur.put(voisinId, courant);
                        areteUtilisee.put(voisinId, a);
                        file.add(voisinId);
                    }
                }
            }
        }

        // Reconstruction du chemin
        List<Arete> chemin = new ArrayList<>();
        if (!predecesseur.containsKey(arrivee)) {
            return chemin; // Pas de chemin trouve
        }

        int courant = arrivee;
        while (predecesseur.get(courant) != -1) {
            chemin.add(0, areteUtilisee.get(courant));
            courant = predecesseur.get(courant);
        }

        return chemin;
    }

    /**
     * Verifie si un trajet est realisable entre deux sommets.
     * @param idDepart Identifiant du sommet de depart
     * @param idArrivee Identifiant du sommet d'arrivee
     * @return true si le trajet est possible
     */
    @Override
    public boolean trajetRealisable(int idDepart, int idArrivee) {
        if (!sommetExiste(idDepart) || !sommetExiste(idArrivee)) {
            return false;
        }
        List<Arete> chemin = calculerChemin(idDepart, idArrivee);
        return !chemin.isEmpty();
    }

    /**
     * Calcule le chemin entre deux sommets.
     * Implementation par defaut utilisant BFS.
     * @param idDepart Identifiant du sommet de depart
     * @param idArrivee Identifiant du sommet d'arrivee
     * @return Liste des aretes formant le chemin
     */
    @Override
    public List<Arete> calculerChemin(int idDepart, int idArrivee) {
        if (!sommetExiste(idDepart) || !sommetExiste(idArrivee)) {
            return new ArrayList<>();
        }
        return bfsCheminAretes(idDepart, idArrivee);
    }

    /**
     * Calcule un trajet aller-retour entre deux sommets.
     * @param idCentre Identifiant du centre de collecte
     * @param idPointCollecte Identifiant du point de collecte
     * @return Objet ResultatTrajet contenant les chemins aller et retour
     */
    @Override
    public ResultatTrajet calculerTrajetAllerRetour(int idCentre, int idPointCollecte) {
        ResultatTrajet resultat = new ResultatTrajet(idCentre, idPointCollecte);

        // Verification des sommets
        if (!sommetExiste(idCentre)) {
            resultat.setMessageErreur("Le sommet centre " + idCentre + " n'existe pas dans le graphe.");
            return resultat;
        }

        if (!sommetExiste(idPointCollecte)) {
            resultat.setMessageErreur("Le sommet point de collecte " + idPointCollecte + " n'existe pas dans le graphe.");
            return resultat;
        }

        // Calcul du chemin aller
        List<Arete> cheminAller = calculerChemin(idCentre, idPointCollecte);
        resultat.setCheminAller(cheminAller);

        if (cheminAller.isEmpty()) {
            resultat.setMessageErreur("Aucun chemin aller possible entre les sommets " + idCentre + " et " + idPointCollecte);
        }

        // Calcul du chemin retour
        List<Arete> cheminRetour = calculerChemin(idPointCollecte, idCentre);
        resultat.setCheminRetour(cheminRetour);

        if (cheminRetour.isEmpty() && !cheminAller.isEmpty()) {
            resultat.setMessageErreur("Le retour n'est pas possible avec l'orientation imposee dans ce cas.");
        }

        return resultat;
    }

    // Methodes abstraites
    @Override
    public abstract boolean chargerDepuisFichier(String cheminFichier);

    @Override
    public abstract boolean estEulerien();

    @Override
    public abstract List<Arete> trouverCircuitEulerien(int sommetDepart);

    @Override
    public abstract List<Arete> resoudrePostierChinois(int cas, int sommetDepart);

    @Override
    public abstract void preparerGraphePourCas(int cas);
}
