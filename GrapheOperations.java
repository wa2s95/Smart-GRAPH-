
import java.util.List;

public interface GrapheOperations {


    boolean chargerDepuisFichier(String cheminFichier);


    void afficherGraphe();


    boolean estEulerien();


    List<Arete> trouverCircuitEulerien(int sommetDepart);

    List<Arete> resoudrePostierChinois(int cas, int sommetDepart);


    void reinitialiserAretes();

    int getNombreSommets();


    int getNombreAretes();


    boolean sommetExiste(int idSommet);


    boolean trajetRealisable(int idDepart, int idArrivee);


    List<Arete> calculerChemin(int idDepart, int idArrivee);


    ResultatTrajet calculerTrajetAllerRetour(int idCentre, int idPointCollecte);


    void preparerGraphePourCas(int cas);
}
