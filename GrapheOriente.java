
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

// Classe representant un graphe oriente (HO2).
// Les rues peuvent etre a sens unique.
public class GrapheOriente extends GrapheAbstrait {

    // Degre entrant de chaque sommet
    private Map<Integer, Integer> degreEntrant;

    // Degre sortant de chaque sommet
    private Map<Integer, Integer> degreSortant;

    // Constructeur du graphe oriente.
    public GrapheOriente() {
        super();
        this.degreEntrant = new HashMap<>();
        this.degreSortant = new HashMap<>();
    }

    // Charge le graphe depuis un fichier texte au format CSV.
    @Override
    public boolean chargerDepuisFichier(String cheminFichier) {
        sommets.clear();
        aretes.clear();
        degreEntrant.clear();
        degreSortant.clear();
        graphePrepare = false;
        casPrepare = 0;

        System.out.println("[CHARGEMENT] Ouverture du fichier : " + cheminFichier);

        try {
            FileReader fileReader = new FileReader(cheminFichier);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String ligne;
            int compteurLignes = 0;

            while ((ligne = bufferedReader.readLine()) != null) {
                ligne = ligne.trim();
                if (ligne.isEmpty()) continue;

                String[] parties = ligne.split(";");

                if (parties.length >= 3) {
                    int idDepart = Integer.parseInt(parties[0].trim());
                    String nomRue = parties[1].trim();
                    int idArrivee = Integer.parseInt(parties[2].trim());

                    Sommet sommetDepart = getOuCreerSommet(idDepart);
                    Sommet sommetArrivee = getOuCreerSommet(idArrivee);

                    degreEntrant.putIfAbsent(idDepart, 0);
                    degreEntrant.putIfAbsent(idArrivee, 0);
                    degreSortant.putIfAbsent(idDepart, 0);
                    degreSortant.putIfAbsent(idArrivee, 0);

                    Arete nouvelArc = new Arete(sommetDepart, sommetArrivee, nomRue, true);
                    aretes.add(nouvelArc);

                    sommetDepart.ajouterArete(nouvelArc);

                    degreSortant.put(idDepart, degreSortant.get(idDepart) + 1);
                    degreEntrant.put(idArrivee, degreEntrant.get(idArrivee) + 1);

                    compteurLignes++;
                }
            }

            bufferedReader.close();
            fileReader.close();

            System.out.println("[CHARGEMENT] Fichier charge avec succes !");
            System.out.println("[CHARGEMENT] " + compteurLignes + " arcs lus.");
            System.out.println("[CHARGEMENT] " + sommets.size() + " sommets crees.");

            return true;

        } catch (IOException e) {
            System.out.println("[ERREUR] Impossible de lire le fichier : " + cheminFichier);
            System.out.println("[ERREUR] Message : " + e.getMessage());
            return false;

        } catch (NumberFormatException e) {
            System.out.println("[ERREUR] Format de donnees invalide dans le fichier.");
            return false;
        }
    }

    // Affiche le graphe oriente avec les degres entrants et sortants.
    @Override
    public void afficherGraphe() {
        System.out.println("\n=== AFFICHAGE DU GRAPHE ORIENTE ===");
        System.out.println("Nombre de sommets : " + getNombreSommets());
        System.out.println("Nombre d'arcs : " + getNombreAretes());

        if (aretes.isEmpty()) {
            System.out.println("\n[ATTENTION] Le graphe est vide !");
            return;
        }

        System.out.println("\nListe des arcs :");
        for (Arete a : aretes) System.out.println("  " + a);

        System.out.println("\nDegres des sommets (in = entrant, out = sortant) :");
        for (Integer id : sommets.keySet()) {
            int dIn = degreEntrant.getOrDefault(id, 0);
            int dOut = degreSortant.getOrDefault(id, 0);
            int balance = dOut - dIn;
            String etat = (balance == 0) ? "equilibre" : "desequilibre(" + balance + ")";
            System.out.println("  Sommet " + id + " : in=" + dIn + ", out=" + dOut + " [" + etat + "]");
        }

        System.out.println("\nSommets disponibles : ");
        StringBuilder sb = new StringBuilder();
        for (Integer id : sommets.keySet()) sb.append(id).append(" ");
        System.out.println("  " + sb.toString().trim());
    }

    // Verifie si le graphe est eulerien.
    @Override
    public boolean estEulerien() {
        if (sommets.isEmpty()) return false;

        for (Integer id : sommets.keySet()) {
            int dIn = degreEntrant.getOrDefault(id, 0);
            int dOut = degreSortant.getOrDefault(id, 0);
            if (dIn != dOut) return false;
        }
        return true;
    }

    // Retourne la liste des sommets desequilibres avec leur balance.
    public Map<Integer, Integer> getSommetsDesequilibres() {
        Map<Integer, Integer> desequilibres = new HashMap<>();
        for (Integer id : sommets.keySet()) {
            int dIn = degreEntrant.getOrDefault(id, 0);
            int dOut = degreSortant.getOrDefault(id, 0);
            if (dIn != dOut) desequilibres.put(id, dOut - dIn);
        }
        return desequilibres;
    }

    // Prepare le graphe pour un cas specifique.
    @Override
    public void preparerGraphePourCas(int cas) {
        if (graphePrepare && casPrepare == cas) {
            System.out.println("[INFO] Le graphe est deja prepare pour le cas " + cas);
            return;
        }

        System.out.println("[PREPARATION] Preparation du graphe pour le cas " + cas);

        if (cas == 2 || cas == 3) {
            if (!estEulerien()) equilibrerGraphe();
        }

        graphePrepare = true;
        casPrepare = cas;
        System.out.println("[PREPARATION] Graphe pret. Eulerien : " + estEulerien());
    }

    // Calcule le chemin entre deux sommets en respectant l'orientation.
    @Override
    public List<Arete> calculerChemin(int idDepart, int idArrivee) {
        if (!sommetExiste(idDepart) || !sommetExiste(idArrivee)) return new ArrayList<>();

        Map<Integer, Integer> predecesseur = new HashMap<>();
        Map<Integer, Arete> arcUtilise = new HashMap<>();
        Queue<Integer> file = new LinkedList<>();

        file.add(idDepart);
        predecesseur.put(idDepart, -1);

        while (!file.isEmpty()) {
            int courant = file.poll();
            if (courant == idArrivee) break;

            Sommet sommetCourant = sommets.get(courant);
            if (sommetCourant == null) continue;

            for (Arete a : sommetCourant.getAretesAdjacentes()) {
                if (a.getDepart().getId() == courant) {
                    int voisinId = a.getArrivee().getId();
                    if (!predecesseur.containsKey(voisinId)) {
                        predecesseur.put(voisinId, courant);
                        arcUtilise.put(voisinId, a);
                        file.add(voisinId);
                    }
                }
            }
        }

        List<Arete> chemin = new ArrayList<>();
        if (!predecesseur.containsKey(idArrivee)) return chemin;

        int courant = idArrivee;
        while (predecesseur.get(courant) != -1) {
            chemin.add(0, arcUtilise.get(courant));
            courant = predecesseur.get(courant);
        }

        return chemin;
    }

    // Calcule un trajet aller-retour pour un graphe oriente.
    @Override
    public ResultatTrajet calculerTrajetAllerRetour(int idCentre, int idPointCollecte) {
        ResultatTrajet resultat = new ResultatTrajet(idCentre, idPointCollecte);

        if (!sommetExiste(idCentre)) {
            resultat.setMessageErreur("Le sommet centre " + idCentre + " n'existe pas dans le graphe.");
            return resultat;
        }

        if (!sommetExiste(idPointCollecte)) {
            resultat.setMessageErreur("Le sommet point de collecte " + idPointCollecte + " n'existe pas dans le graphe.");
            return resultat;
        }

        List<Arete> cheminAller = calculerChemin(idCentre, idPointCollecte);
        resultat.setCheminAller(cheminAller);

        if (cheminAller.isEmpty()) {
            resultat.setMessageErreur("Aucun trajet possible du centre vers le point de collecte (orientation des arcs).");
        }

        List<Arete> cheminRetour = calculerChemin(idPointCollecte, idCentre);
        resultat.setCheminRetour(cheminRetour);

        if (cheminRetour.isEmpty() && !cheminAller.isEmpty()) {
            resultat.setMessageErreur("Le retour n'est pas possible avec l'orientation imposee dans ce cas.");
        }

        return resultat;
    }

    // Algorithme de Hierholzer pour graphe oriente.
    @Override
    public List<Arete> trouverCircuitEulerien(int sommetDepart) {
        reinitialiserAretes();
        List<Arete> circuit = new ArrayList<>();

        if (sommets.isEmpty() || !sommets.containsKey(sommetDepart)) return circuit;

        Stack<Integer> pile = new Stack<>();
        pile.push(sommetDepart);

        while (!pile.isEmpty()) {
            int courant = pile.peek();
            Sommet sommetCourant = sommets.get(courant);

            if (sommetCourant == null) {
                pile.pop();
                continue;
            }

            Arete arcDisponible = null;

            for (Arete a : sommetCourant.getAretesAdjacentes()) {
                if (!a.estParcourue() && a.getDepart().getId() == courant) {
                    arcDisponible = a;
                    break;
                }
            }

            if (arcDisponible != null) {
                arcDisponible.marquerParcourue();
                pile.push(arcDisponible.getArrivee().getId());
            } else {
                pile.pop();
                if (!pile.isEmpty()) {
                    int precedent = pile.peek();
                    for (Arete a : aretes) {
                        if (a.getDepart().getId() == precedent && a.getArrivee().getId() == courant) {
                            if (!circuit.contains(a)) {
                                circuit.add(a);
                                break;
                            }
                        }
                    }
                }
            }
        }

        return circuit;
    }

    // Equilibre le graphe en ajoutant des arcs.
    private void equilibrerGraphe() {
        Map<Integer, Integer> desequilibres = getSommetsDesequilibres();

        List<Integer> exces = new ArrayList<>();
        List<Integer> deficit = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : desequilibres.entrySet()) {
            int balance = entry.getValue();
            for (int i = 0; i < Math.abs(balance); i++) {
                if (balance > 0) deficit.add(entry.getKey());
                else exces.add(entry.getKey());
            }
        }

        System.out.println("[ALGO] Sommets en exces : " + deficit);
        System.out.println("[ALGO] Sommets en deficit : " + exces);

        while (!exces.isEmpty() && !deficit.isEmpty()) {
            int source = deficit.remove(0);
            int destination = exces.remove(0);

            System.out.println("[ALGO] Ajout d'un arc de " + source + " vers " + destination);

            Sommet s = sommets.get(source);
            Sommet d = sommets.get(destination);

            Arete nouvelArc = new Arete(s, d, "arc_equilibrage", true);
            aretes.add(nouvelArc);
            s.ajouterArete(nouvelArc);

            degreSortant.put(source, degreSortant.get(source) + 1);
            degreEntrant.put(destination, degreEntrant.get(destination) + 1);
        }
    }

    // Resout le probleme du postier chinois pour graphe oriente.
    @Override
    public List<Arete> resoudrePostierChinois(int cas, int sommetDepart) {
        System.out.println("\n========================================");
        System.out.println("RESOLUTION POSTIER CHINOIS - HO2 CAS " + cas);
        System.out.println("========================================");

        if (sommets.isEmpty()) {
            System.out.println("[ERREUR] Le graphe est vide.");
            return new ArrayList<>();
        }

        Map<Integer, Integer> desequilibres = getSommetsDesequilibres();
        System.out.println("Nombre de sommets desequilibres : " + desequilibres.size());

        if (cas == 1) {
            if (estEulerien()) {
                System.out.println("Le graphe est eulerien. Application de Hierholzer.");
                return trouverCircuitEulerien(sommetDepart);
            } else {
                System.out.println("[ATTENTION] Le graphe n'est pas eulerien pour le cas 1.");
                return new ArrayList<>();
            }
        } else {
            System.out.println("Equilibrage du graphe necessaire.");
            equilibrerGraphe();
            System.out.println("Apres equilibrage, graphe eulerien : " + estEulerien());
            return trouverCircuitEulerien(sommetDepart);
        }
    }
}
