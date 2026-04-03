import java.util.*;

public class Tournee {
    private final List<PointCollecte> points;
    private final double distanceTotale;
    private final double chargeTransportee;
    private final List<Sommet> itineraire;

    public Tournee(List<PointCollecte> points, double distance, double charge, List<Sommet> itineraire) {
        this.points = new ArrayList<>(points);
        this.distanceTotale = distance;
        this.chargeTransportee = charge;
        this.itineraire = new ArrayList<>(itineraire);
    }

    public List<PointCollecte> getPoints() {
        return points;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public double getChargeTransportee() {
        return chargeTransportee;
    }

    public List<Sommet> getItineraire() {
        return itineraire;
    }
}
