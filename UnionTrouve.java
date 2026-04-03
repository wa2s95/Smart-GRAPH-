import java.util.*;

public class UnionTrouve {
    private final Map<Sommet, Sommet> parent;
    private final Map<Sommet, Integer> rang;

    public UnionTrouve(Collection<Sommet> sommets) {
        parent = new HashMap<>();
        rang = new HashMap<>();

        for (Sommet s : sommets) {
            parent.put(s, s);
            rang.put(s, 0);
        }
    }

    public Sommet trouver(Sommet s) {
        if (!parent.get(s).equals(s)) {
            parent.put(s, trouver(parent.get(s)));
        }
        return parent.get(s);
    }

    public boolean unir(Sommet s1, Sommet s2) {
        Sommet racine1 = trouver(s1);
        Sommet racine2 = trouver(s2);

        if (racine1.equals(racine2)) {
            return false;
        }

        int rang1 = rang.get(racine1);
        int rang2 = rang.get(racine2);

        if (rang1 < rang2) {
            parent.put(racine1, racine2);
        } else if (rang1 > rang2) {
            parent.put(racine2, racine1);
        } else {
            parent.put(racine2, racine1);
            rang.put(racine1, rang1 + 1);
        }

        return true;
    }
}
