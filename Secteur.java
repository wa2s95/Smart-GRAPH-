import java.util.*;

public class Secteur {

    private String nom;
    private int quantite;
    private List<Secteur> voisins = new ArrayList<>();

    public Secteur(String nom, int quantite) {
        this.nom = nom;
        this.quantite = quantite;
    }

    public void ajouterVoisin(Secteur s) {
        if (!voisins.contains(s))
            voisins.add(s);
    }

    public String getNom() {
        return nom; }
    public int getQuantite() {
        return quantite; }
    public List<Secteur> getVoisins() {
        return voisins; }
    public int getDegre() {
        return voisins.size(); }

    @Override
    public String toString() {
        return nom;
    }
}
