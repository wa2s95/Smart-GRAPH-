import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class PlanDeVilles {

    private String nomVille;
    private HashMap<String, Intersection> plan;


    private HashMap<String, Integer> nbPointsRue;// rueNom et nombre de numéros


    private HashMap<String, String[]> extremitesRue;// nom rue et intersectionDebut, intersectionFin

    public PlanDeVilles() {
        plan = new HashMap<>();
        nbPointsRue = new HashMap<>();
        extremitesRue = new HashMap<>();
    }

    public String getNomVille() {
        return nomVille;
    }

    public HashMap<String, Intersection> getPlan() {
        return plan;
    }

    public int getNbPointsRue(String rueNom) {
        return nbPointsRue.getOrDefault(rueNom, 0);
    }

    public String[] getExtremitesRue(String rueNom) {
        return extremitesRue.get(rueNom); // [debut, fin]
    }


    public void lireFichier(String chemin) {
        try {
            File fichier = new File(chemin);
            Scanner sc = new Scanner(fichier);

            if (sc.hasNextLine()) {
                nomVille = sc.nextLine().replaceAll(";", "");
            }

            while (sc.hasNextLine()) {
                String ligne = sc.nextLine();
                if (ligne.isEmpty()) continue;

                String[] p = ligne.split(";");

                String debut = p[0];
                String rueNom = p[1];
                String fin = p[2];
                int nbPoints = Integer.parseInt(p[3]);

                nbPointsRue.put(rueNom, nbPoints);// enregistre le nombre de point de collecte par rue
                extremitesRue.put(rueNom, new String[]{debut, fin});// enregistre les extrémité d'une rue

                // Ajoute les intersections si elles n'existent pas
                plan.putIfAbsent(debut, new Intersection(debut));
                plan.putIfAbsent(fin, new Intersection(fin));

                // pour avoir la rue dans les 2 sens (graph non orienté)
                plan.get(debut).connexion.add(new Rue(debut, rueNom, fin));
                plan.get(fin).connexion.add(new Rue(fin, rueNom, debut));
            }

            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + chemin);
        }
    }


    public boolean verifRue(String rueNom) { // Vérifier qu'une rue existe dans le plan
        return nbPointsRue.containsKey(rueNom);
    }


}
