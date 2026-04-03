public class TypeRue {
    public static final TypeRue DOUBLE_SENS_UNE_VOIE = new TypeRue(
            1, "DOUBLE_SENS_UNE_VOIE", true, true
    );

    public static final TypeRue DOUBLE_SENS_PLUSIEURS_VOIES = new TypeRue(
            2, "DOUBLE_SENS_PLUSIEURS_VOIES", true, false
    );

    public static final TypeRue SENS_UNIQUE = new TypeRue(
            3, "SENS_UNIQUE", false, false
    );

    private final int code;
    private final String nom;
    private final boolean doubleSens;
    private final boolean collecteDeuxCotes;

    private TypeRue(int code, String nom, boolean doubleSens, boolean collecteDeuxCotes) {
        this.code = code;
        this.nom = nom;
        this.doubleSens = doubleSens;
        this.collecteDeuxCotes = collecteDeuxCotes;
    }

    public int getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public boolean estDoubleSens() {
        return doubleSens;
    }

    public boolean collecteDeuxCotes() {
        return collecteDeuxCotes;
    }

    @Override
    public String toString() {
        return nom;
    }
}
