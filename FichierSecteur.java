import java.io.*;
import java.util.*;

public class FichierSecteur {

    public static PlanDeVille lire(String fichier) { // méthode static retourne plan Ville
        PlanDeVille plan = new PlanDeVille();
        Map<String, Secteur> secteursTemp = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) { //ouvre le fichier

            String ligne = br.readLine(); // ignore la première ligne
            String[] p;

            while ((ligne = br.readLine()) != null) { // lecture ligne par ligne

                ligne = ligne.trim();//suprime la ligne
                if (ligne.isEmpty()) continue;//ligne vide = ligne suivante

                p = ligne.split(";");
                if (p.length < 4) {
                    System.out.println("Ligne ignorée : " + ligne);
                    continue;
                }//lecture de la ligne

                String nom = p[0].trim();//nom du secteur
                int quantite = Integer.parseInt(p[3].trim());// lecture degré

                Secteur s = new Secteur(nom, quantite);
                plan.ajouterSecteur(s);
                secteursTemp.put(nom, s);// stock dans la map
            }
        } catch (Exception e) {
            System.out.println("Erreur lecture secteurs : " + e.getMessage());
        }//exeption

        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {//on rouvre le fichier du début

            br.readLine(); // ignorer entête
            String ligne;
            String[] p;

            while ((ligne = br.readLine()) != null) {// lit toute les lignes restantesx

                ligne = ligne.trim();
                if (ligne.isEmpty()) continue;

                p = ligne.split(";");
                String nomSecteur = p[0].trim();//nom Secteur principal
                String[] voisins = p[1].split(",");// Sépare les voisins par une virgules

                Secteur s = secteursTemp.get(nomSecteur); //
                if (s == null) continue;

                for (String v : voisins) {//on récupère le voisin et si le lien existe alors on crée un lien
                    v = v.trim();
                    Secteur voisin = secteursTemp.get(v);
                    if (voisin != null) {
                        plan.ajouterVoisin(s, voisin);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lecture voisins : " + e.getMessage());
        }

        return plan;
    }
}
