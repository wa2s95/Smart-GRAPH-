
import java.util.ArrayList;
import java.util.List;


 //Classe representant le resultat d'un calcul de trajet aller-retour.
 // Contient le chemin aller, le chemin retour et des informations sur la reussite.

public class ResultatTrajet {

    // Chemin aller (du centre vers le point de collecte)
    private List<Arete> cheminAller;

    // Chemin retour (du point de collecte vers le centre)
    private List<Arete> cheminRetour;

    // Indique si le trajet aller a ete trouve
    private boolean allerPossible;

    // Indique si le trajet retour a ete trouve
    private boolean retourPossible;

    // Message d'erreur eventuel
    private String messageErreur;

    // Identifiant du centre de collecte
    private int idCentre;

    // Identifiant du point de collecte
    private int idPointCollecte;


    public ResultatTrajet(int idCentre, int idPointCollecte) {
        this.idCentre = idCentre;
        this.idPointCollecte = idPointCollecte;
        this.cheminAller = new ArrayList<>();
        this.cheminRetour = new ArrayList<>();
        this.allerPossible = false;
        this.retourPossible = false;
        this.messageErreur = "";
    }

    public void setCheminAller(List<Arete> chemin) {
        this.cheminAller = chemin;
        this.allerPossible = (chemin != null && !chemin.isEmpty());
    }


    public void setCheminRetour(List<Arete> chemin) {
        this.cheminRetour = chemin;
        this.retourPossible = (chemin != null && !chemin.isEmpty());
    }


    public List<Arete> getCheminAller() {
        return cheminAller;
    }


    public List<Arete> getCheminRetour() {
        return cheminRetour;
    }


    public boolean isAllerPossible() {
        return allerPossible;
    }


    public boolean isRetourPossible() {
        return retourPossible;
    }


    public boolean isTrajetCompletPossible() {
        return allerPossible && retourPossible;
    }


    public void setMessageErreur(String message) {
        this.messageErreur = message;
    }


    public String getMessageErreur() {
        return messageErreur;
    }

    public int getIdCentre() {
        return idCentre;
    }


    public int getIdPointCollecte() {
        return idPointCollecte;
    }


    public int getDistanceTotale() {
        return cheminAller.size() + cheminRetour.size();
    }


    public void afficher() {
        System.out.println("\n========================================");
        System.out.println("  RESULTAT DU TRAJET PERSONNALISE");
        System.out.println("========================================");
        System.out.println("Centre de collecte : Sommet " + idCentre);
        System.out.println("Point de collecte  : Sommet " + idPointCollecte);
        System.out.println();

        // Affichage du chemin aller
        System.out.println("--- CHEMIN ALLER ---");
        if (allerPossible) {
            System.out.println("Trajet : Sommet " + idCentre + " -> Sommet " + idPointCollecte);
            System.out.println("Nombre d'aretes : " + cheminAller.size());
            int etape = 1;
            for (Arete a : cheminAller) {
                System.out.println("  " + etape + ". " + a);
                etape++;
            }
        } else {
            System.out.println("[IMPOSSIBLE] Aucun trajet possible du centre vers le point de collecte.");
        }

        System.out.println();

        // Affichage du chemin retour
        System.out.println("--- CHEMIN RETOUR ---");
        if (retourPossible) {
            System.out.println("Trajet : Sommet " + idPointCollecte + " -> Sommet " + idCentre);
            System.out.println("Nombre d'aretes : " + cheminRetour.size());
            int etape = 1;
            for (Arete a : cheminRetour) {
                System.out.println("  " + etape + ". " + a);
                etape++;
            }
        } else {
            System.out.println("[IMPOSSIBLE] Le retour n'est pas possible avec les contraintes de ce cas.");
        }

        System.out.println();

        // Resume
        System.out.println("--- RESUME ---");
        if (isTrajetCompletPossible()) {
            System.out.println("Trajet complet REALISABLE");
            System.out.println("Distance totale : " + getDistanceTotale() + " aretes");
        } else {
            System.out.println("Trajet complet NON REALISABLE");
            if (!messageErreur.isEmpty()) {
                System.out.println("Raison : " + messageErreur);
            }
        }
        System.out.println("========================================");
    }
}
