
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

// Classe representant un graphe non oriente (HO1).
// Toutes les rues sont a double sens.
public class GrapheNonOriente extends GrapheAbstrait {

    // Constructeur du graphe non oriente.
    public GrapheNonOriente() {
        super();
    }

    // Charge le graphe depuis un fichier texte au format CSV.
    // Format attendu : idDepart;NomRue;idArrivee;Poids
    @Override
    public boolean chargerDepuisFichier(String cheminFichier) {
        sommets.clear();
        aretes.clear();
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
                if (ligne.isEmpty()) {
                    continue;
                }

                String[] parties = ligne.split(";");

                if (parties.length >= 3) {
                    int idDepart = Integer.parseInt(parties[0].trim());
                    String nomRue = parties[1].trim();
                    int idArrivee = Integer.parseInt(parties[2].trim());

                    Sommet sommetDepart = getOuCreerSommet(idDepart);
                    Sommet sommetArrivee = getOuCreerSommet(idArrivee);

                    Arete nouvelleArete = new Arete(sommetDepart, sommetArrivee, nomRue, false);
                    aretes.add(nouvelleArete);

                    sommetDepart.ajouterArete(nouvelleArete);
                    sommetArrivee.ajouterArete(nouvelleArete);

                    compteurLignes++;
                }
            }

            bufferedReader.close();
            fileReader.close();

            System.out.println("[CHARGEMENT] Fichier charge avec succes !");
            System.out.println("[CHARGEMENT] " + compteurLignes + " aretes lues.");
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

    // Retourne la liste des sommets de degre impair.
    public List<Sommet> getSommetsImpairs() {
        List<Sommet> impairs = new ArrayList<>();
        for (Sommet s : sommets.values()) {
            if (s.getDegre() % 2 != 0) {
                impairs.add(s);
            }
        }
        return impairs;
    }

    // Verifie si le graphe est eulerien.
    @Override
    public boolean estEulerien() {
        if (sommets.isEmpty()) {
            return false;
        }
        for (Sommet s : sommets.values()) {
            if (s.getDegre() % 2 != 0) {
                return false;
            }
        }
        return true;
    }

    // Verifie si le graphe est semi-eulerien.
    public boolean estSemiEulerien() {
        return getSommetsImpairs().size() == 2;
    }

    // Prepare le graphe pour un cas specifique.
    // Applique les modifications necessaires (duplication d'aretes).
    @Override
    public void preparerGraphePourCas(int cas) {
        if (graphePrepare && casPrepare == cas) {
            System.out.println("[INFO] Le graphe est deja prepare pour le cas " + cas);
            return;
        }

        System.out.println("[PREPARATION] Preparation du graphe pour le cas " + cas);

        if (cas == 2 || cas == 3) {
            if (!estEulerien()) {
                dupliquerAretesPostierChinois();
            }
        }

        graphePrepare = true;
        casPrepare = cas;
        System.out.println("[PREPARATION] Graphe pret. Eulerien : " + estEulerien());
    }

    // Algorithme de Hierholzer pour trouver un circuit eulerien.
    @Override
    public List<Arete> trouverCircuitEulerien(int sommetDepart) {
        reinitialiserAretes();
        List<Arete> circuit = new ArrayList<>();

        if (sommets.isEmpty()) {
            System.out.println("[ERREUR] Le graphe est vide.");
            return circuit;
        }

        if (!sommets.containsKey(sommetDepart)) {
            System.out.println("[ERREUR] Le sommet de depart " + sommetDepart + " n'existe pas.");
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

            Arete areteDisponible = null;

            for (Arete a : sommetCourant.getAretesAdjacentes()) {
                if (!a.estParcourue()) {
                    areteDisponible = a;
                    break;
                }
            }

            if (areteDisponible != null) {
                areteDisponible.marquerParcourue();
                Sommet voisin = areteDisponible.getSommetOppose(sommetCourant);
                if (voisin != null) {
                    pile.push(voisin.getId());
                }
            } else {
                pile.pop();
                if (!pile.isEmpty()) {
                    int precedent = pile.peek();
                    for (Arete a : aretes) {
                        if ((a.getDepart().getId() == precedent && a.getArrivee().getId() == courant) ||
                                (a.getDepart().getId() == courant && a.getArrivee().getId() == precedent)) {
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

    // Duplique les aretes pour rendre le graphe eulerien.
    private void dupliquerAretesPostierChinois() {
        List<Sommet> impairs = getSommetsImpairs();
        System.out.println("[ALGO] Sommets de degre impair : " + impairs.size());

        while (impairs.size() >= 2) {
            Sommet s1 = impairs.remove(0);
            Sommet s2 = impairs.remove(0);

            System.out.println("[ALGO] Appariement des sommets " + s1.getId() + " et " + s2.getId());

            List<Arete> chemin = bfsCheminAretes(s1.getId(), s2.getId());
            System.out.println("[ALGO] Chemin trouve de longueur " + chemin.size());

            for (Arete a : chemin) {
                Arete copie = new Arete(a.getDepart(), a.getArrivee(), a.getNomRue() + "_dup", false);
                aretes.add(copie);
                a.getDepart().ajouterArete(copie);
                a.getArrivee().ajouterArete(copie);
            }
        }
    }

    // Calcule un trajet aller-retour pour un graphe non oriente.
    // Pour HO1, les trajets sont toujours possibles dans les deux sens.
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

        // Dans un graphe non oriente, le chemin aller et retour sont identiques (inversés)
        List<Arete> cheminAller = calculerChemin(idCentre, idPointCollecte);
        resultat.setCheminAller(cheminAller);

        if (cheminAller.isEmpty()) {
            resultat.setMessageErreur("Aucun chemin possible entre les sommets " + idCentre + " et " + idPointCollecte);
            return resultat;
        }

        // Pour le retour, on inverse le chemin (même arêtes dans l'ordre inverse)
        List<Arete> cheminRetour = new ArrayList<>();
        for (int i = cheminAller.size() - 1; i >= 0; i--) {
            cheminRetour.add(cheminAller.get(i));
        }
        resultat.setCheminRetour(cheminRetour);

        return resultat;
    }

    // Resout le probleme du postier chinois selon le cas.
    @Override
    public List<Arete> resoudrePostierChinois(int cas, int sommetDepart) {
        System.out.println("\n========================================");
        System.out.println("RESOLUTION POSTIER CHINOIS - HO1 CAS " + cas);
        System.out.println("========================================");

        if (sommets.isEmpty()) {
            System.out.println("[ERREUR] Le graphe est vide.");
            return new ArrayList<>();
        }

        List<Sommet> impairs = getSommetsImpairs();
        System.out.println("Nombre de sommets de degre impair : " + impairs.size());

        if (cas == 1) {
            if (estEulerien()) {
                System.out.println("Le graphe est eulerien. Application de Hierholzer.");
                return trouverCircuitEulerien(sommetDepart);
            } else {
                System.out.println("[ATTENTION] Le graphe n'est pas eulerien pour le cas 1.");
                return new ArrayList<>();
            }
        } else if (cas == 2) {
            if (impairs.size() == 2) {
                System.out.println("Deux sommets impairs detectes. Duplication du chemin.");
                dupliquerAretesPostierChinois();
                System.out.println("Apres duplication, graphe eulerien : " + estEulerien());
                return trouverCircuitEulerien(sommetDepart);
            } else {
                System.out.println("[ATTENTION] Le graphe n'a pas exactement 2 sommets impairs.");
                return new ArrayList<>();
            }
        } else {
            System.out.println("Cas general. Application de l'heuristique.");
            if (!estEulerien()) {
                dupliquerAretesPostierChinois();
            }
            System.out.println("Apres traitement, graphe eulerien : " + estEulerien());
            return trouverCircuitEulerien(sommetDepart);
        }
    }
}
