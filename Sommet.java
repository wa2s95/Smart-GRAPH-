
import java.util.ArrayList;
import java.util.List;

//Classe representant un sommet (intersection/carrefour)
public class Sommet {

    // Identifiant unique du sommet
    private int id;

    // Liste des aretes connectees a ce sommet
    private List<Arete> aretesAdjacentes;

    //Constructeur du sommet.Initialise le sommet avec son identifiant et une liste vide d'aretes.


    public Sommet(int id) {
        this.id = id;
        this.aretesAdjacentes = new ArrayList<>();
    }


    public int getId() {
        return id;
    }

    public List<Arete> getAretesAdjacentes() {
        return aretesAdjacentes;
    }


    public void ajouterArete(Arete arete) {
        this.aretesAdjacentes.add(arete);
    }


    public int getDegre() {
        return aretesAdjacentes.size();
    }


    @Override
    public String toString() {
        return "Sommet " + id;
    }
}
