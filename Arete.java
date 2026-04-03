
public class Arete {

    // Sommet de depart de l'arete
    private Sommet depart;

    // Sommet d'arrivee de l'arete
    private Sommet arrivee;

    // Nom de la rue representee par cette arete
    private String nomRue;

    // Indique si l'arete est orientee (true) ou non orientee (false)
    private boolean orientee;

    // Indique si l'arete a deja ete parcourue (pour les algorithmes)
    private boolean parcourue;

    public Arete(Sommet depart, Sommet arrivee, String nomRue, boolean orientee) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.nomRue = nomRue;
        this.orientee = orientee;
        this.parcourue = false;
    }


    public Sommet getDepart() {
        return depart;
    }


    public Sommet getArrivee() {
        return arrivee;
    }


    public String getNomRue() {
        return nomRue;
    }


    public boolean estOrientee() {
        return orientee;
    }

    //Indique si l'arete a ete parcourue.* @return True si parcourue, false sinon

    public boolean estParcourue() {
        return parcourue;
    }

    //Marque l'arete comme parcourue.

    public void marquerParcourue() {
        this.parcourue = true;
    }

    //Reinitialise l'etat de parcours de l'arete.

    public void reinitialiser() {
        this.parcourue = false;
    }

    //Retourne le sommet oppose a celui passe en parametre Utile pour les graphes non orientes.

    public Sommet getSommetOppose(Sommet sommet) {
        if (sommet.getId() == depart.getId()) {
            return arrivee;
        } else if (sommet.getId() == arrivee.getId()) {
            return depart;
        }
        return null;
    }


    @Override
    public String toString() {
        String fleche = orientee ? " -> " : " -- ";
        return depart.getId() + fleche + arrivee.getId() + " (" + nomRue + ")";
    }
}
