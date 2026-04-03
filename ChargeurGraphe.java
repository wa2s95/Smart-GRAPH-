import java.io.*;

public class ChargeurGraphe {
    public static GrapheRoutier chargerDepuisFichier(String nomFichier) {
        GrapheRoutier graphe = new GrapheRoutier();

        try (BufferedReader lecteur = new BufferedReader(new FileReader(nomFichier))) {
            String ligne;
            int numeroLigne = 0;

            while ((ligne = lecteur.readLine()) != null) {
                numeroLigne++;
                ligne = ligne.trim();

                if (ligne.isEmpty() || ligne.startsWith("#")) continue;

                String[] parties = ligne.split(";");
                if (parties.length < 4) {
                    System.out.println("Ligne " + numeroLigne + " ignoree (format invalide)");
                    continue;
                }

                String nomA = parties[0].trim();
                String nomRue = parties[1].trim();
                String nomB = parties[2].trim();
                double distance = Double.parseDouble(parties[3].trim());

                TypeRue typeRue = determinerTypeRue(parties);
                boolean sensUnique = determinerSensUnique(parties);

                Sommet a = graphe.ajouterOuRecupererSommet(nomA);
                Sommet b = graphe.ajouterOuRecupererSommet(nomB);

                Rue rue = new Rue(a, b, nomRue, distance, typeRue, sensUnique);

                if (parties.length >= 5) {
                    genererPointsCollecte(rue, parties[4].trim());
                }

                graphe.ajouterRue(rue);
            }

            System.out.println("Graphe charge : " + graphe.getNombreSommets() + " sommets, " +
                    graphe.getToutesLesRues().size() + " rues");
            return graphe;

        } catch (IOException e) {
            System.out.println("Erreur lecture fichier : " + e.getMessage());
            return null;
        }
    }

    private static TypeRue determinerTypeRue(String[] parties) {
        if (parties.length >= 6) {
            String type = parties[5].trim().toUpperCase();
            if (type.contains("UNIQUE")) return TypeRue.SENS_UNIQUE;
            if (type.contains("PLUSIEURS")) return TypeRue.DOUBLE_SENS_PLUSIEURS_VOIES;
            return TypeRue.DOUBLE_SENS_UNE_VOIE;
        }
        return TypeRue.DOUBLE_SENS_UNE_VOIE;
    }

    private static boolean determinerSensUnique(String[] parties) {
        if (parties.length >= 6) {
            return parties[5].trim().toUpperCase().contains("UNIQUE");
        }
        return false;
    }

    private static void genererPointsCollecte(Rue rue, String specification) {
        if (specification.isEmpty()) return;

        int maxNumeros = rue.getNombreMaxNumerosParCote();

        if (specification.startsWith("AUTO:")) {
            String[] params = specification.split(":");
            int nombrePoints = Integer.parseInt(params[1]);
            double contenance = params.length >= 3 ? Double.parseDouble(params[2]) : 100.0;

            Sommet depart = rue.getSommetDepart();
            Sommet arrivee = rue.getSommetArrivee();

            for (int i = 0; i < nombrePoints && i < maxNumeros * 2; i++) {
                int numero = (i + 1);
                Sommet sommetPoint = (i % 2 == 0) ? depart : arrivee;

                PointCollecte point = new PointCollecte(
                        sommetPoint,
                        rue.getNomRue(),
                        numero,
                        contenance
                );
                rue.ajouterPointCollecte(point);
            }
        }
    }
}
