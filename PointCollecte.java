public class PointCollecte {
    private final Sommet sommet;
    private final String nomRue;
    private final int numeroRue;
    private final boolean estPair;
    private final double contenance;
    private final CoteRue cote;

    public PointCollecte(Sommet sommet, String nomRue, int numeroRue, double contenance) {
        this.sommet = sommet;
        this.nomRue = nomRue;
        this.numeroRue = numeroRue;
        this.estPair = (numeroRue % 2 == 0);
        this.cote = estPair ? CoteRue.PAIR : CoteRue.IMPAIR;
        this.contenance = contenance;
    }

    public Sommet getSommet() {
        return sommet;
    }

    public String getNomRue() {
        return nomRue;
    }

    public int getNumeroRue() {
        return numeroRue;
    }

    public boolean estPair() {
        return estPair;
    }

    public CoteRue getCote() {
        return cote;
    }

    public double getContenance() {
        return contenance;
    }

    @Override
    public String toString() {
        return numeroRue + " " + nomRue + " (c=" + contenance + "kg)";
    }

    public String toStringDetaille() {
        return numeroRue + " " + nomRue + " [" + sommet + "] - Cote " +
                (estPair ? "PAIR" : "IMPAIR") + " (c=" + contenance + "kg)";
    }
}
