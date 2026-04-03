import java.util.*;

public class GestionnaireTournees {

    public static List<Tournee> decouper(ParcoursPrefixe parcours,
                                         GrapheRoutier graphe,
                                         Sommet depot,
                                         double capaciteMax,
                                         MatriceDistances matrice,
                                         List<PointCollecte> pointsSelectionnes) {

        List<Tournee> tournees = new ArrayList<>();

        List<PointCollecte> ordreCollecte = creerOrdreCollecte(
                parcours.getOrdre(), pointsSelectionnes, graphe
        );

        System.out.println("\n[DEBUG] Ordre de collecte des points:");
        for (int i = 0; i < ordreCollecte.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + ordreCollecte.get(i).toStringDetaille());
        }

        List<PointCollecte> tourneeCourante = new ArrayList<>();
        double chargeCourante = 0;

        for (PointCollecte point : ordreCollecte) {
            double quantite = point.getContenance();

            if (chargeCourante + quantite <= capaciteMax) {
                tourneeCourante.add(point);
                chargeCourante += quantite;
            } else {
                if (!tourneeCourante.isEmpty()) {
                    List<Sommet> itineraire = creerItineraire(depot, tourneeCourante);
                    double distance = calculerDistanceTournee(itineraire, matrice);
                    tournees.add(new Tournee(tourneeCourante, distance, chargeCourante, itineraire));
                }

                tourneeCourante = new ArrayList<>();
                tourneeCourante.add(point);
                chargeCourante = quantite;
            }
        }

        if (!tourneeCourante.isEmpty()) {
            List<Sommet> itineraire = creerItineraire(depot, tourneeCourante);
            double distance = calculerDistanceTournee(itineraire, matrice);
            tournees.add(new Tournee(tourneeCourante, distance, chargeCourante, itineraire));
        }

        return tournees;
    }

    private static List<PointCollecte> creerOrdreCollecte(List<Sommet> ordreSommets,
                                                          List<PointCollecte> pointsSelectionnes,
                                                          GrapheRoutier graphe) {
        List<PointCollecte> ordre = new ArrayList<>();
        Set<PointCollecte> pointsRestants = new HashSet<>(pointsSelectionnes);

        for (int i = 1; i < ordreSommets.size() - 1; i++) {
            Sommet sommetCourant = ordreSommets.get(i);

            for (PointCollecte point : pointsRestants) {
                if (point.getSommet().equals(sommetCourant)) {
                    ordre.add(point);
                }
            }
        }

        for (PointCollecte point : pointsRestants) {
            if (!ordre.contains(point)) {
                ordre.add(point);
            }
        }

        return ordre;
    }

    private static List<Sommet> creerItineraire(Sommet depot, List<PointCollecte> points) {
        List<Sommet> itineraire = new ArrayList<>();
        itineraire.add(depot);

        for (PointCollecte point : points) {
            if (itineraire.isEmpty() || !itineraire.get(itineraire.size() - 1).equals(point.getSommet())) {
                itineraire.add(point.getSommet());
            }
        }

        itineraire.add(depot);
        return itineraire;
    }

    private static double calculerDistanceTournee(List<Sommet> itineraire, MatriceDistances matrice) {
        if (itineraire.size() < 2) return 0;

        double total = 0;
        for (int i = 0; i < itineraire.size() - 1; i++) {
            total += matrice.getDistance(itineraire.get(i), itineraire.get(i + 1));
        }

        return total;
    }

    public static void afficherTournees(List<Tournee> tournees, Sommet depot, double capaciteMax) {
        System.out.println("\n===== TOURNEES (GRAPHE MIXTE HO3) =====");

        if (tournees.isEmpty()) {
            System.out.println("Aucune tournee possible");
            System.out.println("========================================\n");
            return;
        }

        double distanceTotale = 0;
        double poidsTotal = 0;

        for (int i = 0; i < tournees.size(); i++) {
            Tournee t = tournees.get(i);
            System.out.println("\n--- Tournee " + (i + 1) + " ---");

            System.out.print("Itineraire : ");
            for (int j = 0; j < t.getItineraire().size(); j++) {
                System.out.print(t.getItineraire().get(j));
                if (j < t.getItineraire().size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println();

            System.out.println("Points collectes :");
            for (PointCollecte p : t.getPoints()) {
                System.out.println("   " + p.toStringDetaille());
            }

            System.out.printf("Distance totale : %.1fm\n", t.getDistanceTotale());
            System.out.printf("Charge transportee : %.1fkg / %.1fkg (%.1f%%)\n",
                    t.getChargeTransportee(), capaciteMax,
                    (t.getChargeTransportee() / capaciteMax) * 100);

            distanceTotale += t.getDistanceTotale();
            poidsTotal += t.getChargeTransportee();
        }

        System.out.println("\n===== BILAN FINAL =====");
        System.out.println("Nombre de tournees : " + tournees.size());
        System.out.printf("Distance totale parcourue : %.1fm\n", distanceTotale);
        System.out.printf("Poids total collecte : %.1fkg\n", poidsTotal);
        System.out.println("=======================\n");
    }
}
