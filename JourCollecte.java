import java.util.*;

public class JourCollecte {

    private int numero;
    private Set<Secteur> secteurs = new HashSet<>();
    private int quantiteTotale = 0;

    public JourCollecte(int numero) {
        this.numero = numero;
    }

    public void ajouterSecteur(Secteur s) {
        secteurs.add(s);
        quantiteTotale += s.getQuantite();
    }

    public int getQuantiteTotale() {
        return quantiteTotale; }
    public int getNumero() {
        return numero; }
    public Set<Secteur> getSecteurs() {
        return secteurs; }

    @Override
    public String toString() {
        return "Jour " + numero;
    }
}
