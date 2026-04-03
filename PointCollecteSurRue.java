class PointCollecteSurRue {
    private Arete arete;
    private int numeroRue;

    public PointCollecteSurRue(Arete arete, int numeroRue) {
        this.arete = arete;
        this.numeroRue = numeroRue;
    }

    public Arete getArete() {
        return arete;
    }

    public int getNumeroRue() {
        return numeroRue;
    }

    public String getCoteDeLaRue() {
        return (numeroRue % 2 == 0) ? "droit" : "gauche";
    }

    public double getPositionEnMetres() {
        return numeroRue * 10.0;
    }

    public boolean estValide() {
        return getPositionEnMetres() <= arete.getLongueur();
    }

    public double getDistanceDepuisSommet(int idSommet) {
        if (idSommet == arete.getIdSommet1()) {
            return getPositionEnMetres();
        } else if (idSommet == arete.getIdSommet2()) {
            return arete.getLongueur() - getPositionEnMetres();
        }
        return Double.POSITIVE_INFINITY;
    }
}
