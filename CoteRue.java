public class CoteRue {
    public static final CoteRue PAIR = new CoteRue("PAIR");
    public static final CoteRue IMPAIR = new CoteRue("IMPAIR");

    private final String nom;

    private CoteRue(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return nom;
    }
}
