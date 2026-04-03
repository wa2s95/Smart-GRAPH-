import java.util.*;
import java.time.LocalDate;

public class LireDemande {

    public static Map<LocalDate, List<List<DemandeCollecte>>> saisir() {

        Scanner SC = new Scanner(System.in);
        List<DemandeCollecte> demandes = new ArrayList<>();

        System.out.println("Combien de demandes de collecte ");
        int nb_demande = 0;
        while (true) {
            if (SC.hasNextInt()) {
                nb_demande = SC.nextInt();
                SC.nextLine();
                if (nb_demande > 0) break;
            }
            System.out.println("Erreur : saisir un nombre valide > 0 : ");
            SC.nextLine();
        }

        for (int i = 0; i < nb_demande; i++) {

            System.out.println("Saisir le nom de la rue : ");
            String rue = SC.nextLine();

            System.out.println("Saisir le numero du point de collecte : ");
            int numero_de_rue = SC.nextInt();
            SC.nextLine();

            System.out.println("Date (AAAA-MM-JJ) : ");
            LocalDate date = null;
            boolean correcte = false;
            while (!correcte) {
                String saisie = SC.nextLine();
                try {
                    date = LocalDate.parse(saisie);
                    correcte = true;
                } catch (Exception e) {
                    System.out.println("Format incorrect, ressaisir la date (AAAA-MM-JJ) : ");
                }
            }

            demandes.add(new DemandeCollecte(rue, numero_de_rue, date));
        }

        Map<LocalDate, List<DemandeCollecte>> demandesParDate = new HashMap<>();

        for (DemandeCollecte d : demandes) {

            LocalDate date = d.getDate();

            if (!demandesParDate.containsKey(date)) {
                demandesParDate.put(date, new ArrayList<>());
            }

            demandesParDate.get(date).add(d);
        }

        Map<LocalDate, List<List<DemandeCollecte>>> tourneesParDate = new HashMap<>();

        for (LocalDate date : demandesParDate.keySet()) {

            List<DemandeCollecte> liste = demandesParDate.get(date); // on prend les info de Demandecollecte et on lis pour une date toute les demande
            List<List<DemandeCollecte>> tournees = new ArrayList<>(); // la liste de tournée contient les info de la liste de demande de collecte

            int taille = liste.size(); //prend le nb de demande dans la liste
            int i = 0;

            while ( i < taille) { // i à 0 donc on met les dix premier dans une tournée mais il en reste on augment la variable fin pour ne pas finir la bloucle
                int fin = i + 10;

                if (fin > taille) {
                    fin = taille;
                }

                List<DemandeCollecte> sousListe = liste.subList(i, fin); // ajoute une partie de la liste demande dans la tournee
                tournees.add(sousListe);

                i+= 10;
            }

            tourneesParDate.put(date, tournees);
        }

        return tourneesParDate;
    }
}
