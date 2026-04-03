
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

// Classe representant un graphe mixte (HO3).
// Contient a la fois des aretes non orientees et des arcs orientes.
public class GrapheMixte extends GrapheAbstrait {

    // Degre entrant de chaque sommet
    private Map<Integer, Integer> degreEntrant;

    // Degre sortant de chaque sommet
    private Map<Integer, Integer> degreSortant;

    // Indique si le graphe a ete converti en oriente
    private boolean converti;

    // Constructeur du graphe mixte.
    public GrapheMixte() {
        super();
        this.degreEntrant = new HashMap<>();
        this.degreSortant = new HashMap<>();
        this.converti = false;
    }

    // Charge le graphe depuis un fichier texte.
    // Les lignes commencant par "O:" representent des arcs orientes.
    @Override
    public boolean chargerDepuisFichier(String cheminFichier) {
        sommets.clear();
        aretes.clear();
        degreEntrant.clear();
        degreSortant.clear();
        graphePrepare = false;
        casPrepare = 0;
        converti = false;

        System.out.println("[CHARGEMENT] Ouverture du fichier : " + cheminFichier);

        try {
            FileReader fileReader = new FileReader(cheminFichier);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String ligne;
            int compteurOrientes = 0;
            int compteurNonOrientes = 0;

            while ((ligne = bufferedReader.readLine()) != null) {
                ligne = ligne.trim();
                if (ligne.isEmpty()) {
                    continue;
                }

                boolean estOriente = false;
                if (ligne.startsWith("O:")) {
                    estOriente = true;
                    ligne = ligne.substring(2);
                }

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

                    Arete arete = new Arete(sommetDepart, sommetArrivee, nomRue, estOriente);
                    aretes.add(arete);

                    if (estOriente) {
                        sommetDepart.ajouterArete(arete);
                        degreSortant.put(idDepart, degreSortant.get(idDepart) + 1);
                        degreEntrant.put(idArrivee, degreEntrant.get(idArrivee) + 1);
                        compteurOrientes++;
                    } else {
                        sommetDepart.ajouterArete(arete);
                        sommetArrivee.ajouterArete(arete);
                        degreSortant.put(idDepart, degreSortant.get(idDepart) + 1);
                        degreEntrant.put(idArrivee, degreEntrant.get(idArrivee) + 1);
                        degreSortant.put(idArrivee, degreSortant.get(idArrivee) + 1);
                        degreEntrant.put(idDepart, degreEntrant.get(idDepart) + 1);
                        compteurNonOrientes++;
                    }
                }
            }

            bufferedReader.close();
            fileReader.close();

            System.out.println("[CHARGEMENT] Fichier charge avec succes !");
            System.out.println("[CHARGEMENT] " + compteurOrientes + " arcs orientes lus.");
            System.out.println("[CHARGEMENT] " + compteurNonOrientes + " aretes non orientees lues.");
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

    // Affiche le graphe mixte.
    @Override
    public void afficherGraphe() {
        System.out.println("\n=== AFFICHAGE DU GRAPHE MIXTE ===");
        System.out.println("Nombre de sommets : " + getNombreSommets());
        System.out.println("Nombre d'aretes/arcs : " + getNombreAretes());

        if (aretes.isEmpty()) {
            System.out.println("\n[ATTENTION] Le graphe est vide !");
            return;
        }

        System.out.println("\nListe des aretes/arcs :");
        for (Arete a : aretes) {
            String type = a.estOrientee() ? "[ORIENTE]    " : "[NON-ORIENTE]";
            System.out.println("  " + type + " " + a);
        }

        System.out.println("\nDegres des sommets :");
        for (Integer id : sommets.keySet()) {
            int dIn = degreEntrant.getOrDefault(id, 0);
            int dOut = degreSortant.getOrDefault(id, 0);
            System.out.println("  Sommet " + id + " : in=" + dIn + ", out=" + dOut);
        }

        System.out.println("\nSommets disponibles : ");
        StringBuilder sb = new StringBuilder();
        for (Integer id : sommets.keySet()) {
            sb.append(id).append(" ");
        }
        System.out.println("  " + sb.toString().trim());
    }

    // Verifie si le graphe est eulerien.
    @Override
    public boolean estEulerien() {
        if (sommets.isEmpty()) {
            return false;
        }
        for (Integer id : sommets.keySet()) {
            int dIn = degreEntrant.getOrDefault(id, 0);
            int dOut = degreSortant.getOrDefault(id, 0);
            if (dIn != dOut) {
                return false;
            }
        }
        return true;
    }

    // Prepare le graphe pour un cas specifique.
    @Override
    public void preparerGraphePourCas(int cas) {
        if (graphePrepare && casPrepare == cas) {
            System.out.println("[INFO] Le graphe est deja prepare pour le cas " + cas);
            return;
        }

        System.out.println("[PREPARATION] Preparation du graphe pour le cas " + cas);

        if (!converti) {
            convertirEnOriente();
        }

        if (!estEulerien()) {
            equilibrerGraphe();
        }

        graphePrepare = true;
        casPrepare = cas;
        System.out.println("[PREPARATION] Graphe pret. Eulerien : " + estEulerien());
    }

    // Convertit le graphe mixte en graphe totalement oriente.
    private void convertirEnOriente() {
        System.out.println("[ALGO] Conversion du graphe mixte en graphe oriente...");

        List<Arete> nouvellesAretes = new ArrayList<>();
        int compteurConversions = 0;

        for (Arete a : aretes) {
            if (!a.estOrientee()) {
                Arete arc1 = new Arete(a.getDepart(), a.getArrivee(), a.getNomRue() + "_aller", true);
                Arete arc2 = new Arete(a.getArrivee(), a.getDepart(), a.getNomRue() + "_retour", true);
                nouvellesAretes.add(arc1);
                nouvellesAretes.add(arc2);
                a.getDepart().ajouterArete(arc1);
                a.getArrivee().ajouterArete(arc2);
                compteurConversions++;
            } else {
                nouvellesAretes.add(a);
            }
        }

        aretes = nouvellesAretes;
        recalculerDegres();
        converti = true;

        System.out.println("[ALGO] " + compteurConversions + " aretes converties en paires d'arcs.");
    }

    // Recalcule les degres entrants et sortants.
    private void recalculerDegres() {
        degreEntrant.clear();
        degreSortant.clear();

        for (Integer id : sommets.keySet()) {
            degreEntrant.put(id, 0);
            degreSortant.put(id, 0);
        }

        for (Arete a : aretes) {
            int idDep = a.getDepart().getId();
            int idArr = a.getArrivee().getId();
            degreSortant.put(idDep, degreSortant.get(idDep) + 1);
            degreEntrant.put(idArr, degreEntrant.get(idArr) + 1);
        }
    }

    // Equilibre le graphe en ajoutant des arcs.
    private void equilibrerGraphe() {
        List<Integer> exces = new ArrayList<>();
        List<Integer> deficit = new ArrayList<>();

        for (Integer id : sommets.keySet()) {
            int balance = degreSortant.get(id) - degreEntrant.get(id);
            for (int i = 0; i < Math.abs(balance); i++) {
                if (balance > 0) {
                    deficit.add(id);
                } else if (balance < 0) {
                    exces.add(id);
                }
            }
        }

        System.out.println("[ALGO] Equilibrage : " + deficit.size() + " exces, " + exces.size() + " deficits");

        while (!exces.isEmpty() && !deficit.isEmpty()) {
            int source = deficit.remove(0);
            int destination = exces.remove(0);

            Sommet s = sommets.get(source);
            Sommet d = sommets.get(destination);
            Arete nouvelArc = new Arete(s, d, "arc_equilibrage", true);
            aretes.add(nouvelArc);
            s.ajouterArete(nouvelArc);

            degreSortant.put(source, degreSortant.get(source) + 1);
            degreEntrant.put(destination, degreEntrant.get(destination) + 1);
        }
    }

    // Calcule le chemin entre deux sommets.
    @Override
    public List<Arete> calculerChemin(int idDepart, int idArrivee) {
        if (!sommetExiste(idDepart) || !sommetExiste(idArrivee)) {
            return new ArrayList<>();
        }

        Map<Integer, Integer> predecesseur = new HashMap<>();
        Map<Integer, Arete> areteUtilisee = new HashMap<>();
        Queue<Integer> file = new LinkedList<>();

        file.add(idDepart);
        predecesseur.put(idDepart, -1);

        while (!file.isEmpty()) {
            int courant = file.poll();

            if (courant == idArrivee) {
                break;
            }

            Sommet sommetCourant = sommets.get(courant);
            if (sommetCourant == null) {
                continue;
            }

            for (Arete a : sommetCourant.getAretesAdjacentes()) {
                Sommet voisin = null;

                if (a.estOrientee()) {
                    if (a.getDepart().getId() == courant) {
                        voisin = a.getArrivee();
                    }
                } else {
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

        List<Arete> chemin = new ArrayList<>();
        if (!predecesseur.containsKey(idArrivee)) {
            return chemin;
        }

        int courant = idArrivee;
        while (predecesseur.get(courant) != -1) {
            chemin.add(0, areteUtilisee.get(courant));
            courant = predecesseur.get(courant);
        }

        return chemin;
    }

    // Algorithme de Hierholzer pour graphe oriente.
    @Override
    public List<Arete> trouverCircuitEulerien(int sommetDepart) {
        reinitialiserAretes();
        List<Arete> circuit = new ArrayList<>();

        if (sommets.isEmpty() || !sommets.containsKey(sommetDepart)) {
            return circuit;
        }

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

    // Resout le probleme du postier chinois pour graphe mixte.
    @Override
    public List<Arete> resoudrePostierChinois(int cas, int sommetDepart) {
        System.out.println("\n========================================");
        System.out.println("RESOLUTION POSTIER CHINOIS - HO3 CAS " + cas);
        System.out.println("========================================");

        if (sommets.isEmpty()) {
            System.out.println("[ERREUR] Le graphe est vide.");
            return new ArrayList<>();
        }

        if (!converti) {
            convertirEnOriente();
        }

        System.out.println("Le graphe est maintenant totalement oriente.");
        System.out.println("Le graphe est eulerien : " + estEulerien());

        if (!estEulerien()) {
            System.out.println("Equilibrage necessaire...");
            equilibrerGraphe();
            System.out.println("Apres equilibrage, graphe eulerien : " + estEulerien());
        }

        return trouverCircuitEulerien(sommetDepart);
    }
}
