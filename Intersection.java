import java.util.ArrayList;

public class Intersection {
    private String nom;
    public ArrayList<Rue> connexion;

    public Intersection(String nom) {
        this.nom = nom;
        this.connexion = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

}

