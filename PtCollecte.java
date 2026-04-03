public class PtCollecte {

    private String rueNom;
    private int numero;

    public PtCollecte(String rueNom, int numero) {
        this.rueNom = rueNom;
        this.numero = numero;
    }

    public String getRueNom() {
        return rueNom;
    }

    public int getNumero() {
        return numero;
    }


    public String getSommetNom() {
        return rueNom + "_" + numero;
    }

    @Override
    public String toString() {
        return getSommetNom();
    }
}
