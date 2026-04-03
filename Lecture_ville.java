import java.io.*;
import java.util.*;

public class Lecture_ville {

    public static List<Rue> lire(String fichier) {
        List<Rue> rues = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {

            String ligne;

            while ((ligne = br.readLine()) != null) {

                String[] parts = ligne.split(";");

                if (parts.length == 4) {

                    String interDebut = parts[0];
                    String nomRue = parts[1];
                    String interFin = parts[2];
                    int nbPoint = Integer.parseInt(parts[3]);

                    Rue r = new Rue(nomRue, interDebut, interFin, nbPoint);
                    rues.add(r);
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de la lecture du CSV : " + e.getMessage());
        }

        return rues;
    }
}
