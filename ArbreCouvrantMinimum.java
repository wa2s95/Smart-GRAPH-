import java.util.*;

public class ArbreCouvrantMinimum {
    private final List<AreteArbre> aretes;
    private final double poidsTotal;

    public ArbreCouvrantMinimum(MatriceDistances matrice, List<Sommet> sommets, Sommet racine) {
        aretes = new ArrayList<>();
        poidsTotal = calculerMSTKruskal(matrice, sommets);
    }

    private double calculerMSTKruskal(MatriceDistances matrice, List<Sommet> sommets) {
        List<AreteArbre> toutesAretes = new ArrayList<>();

        for (int i = 0; i < sommets.size(); i++) {
            for (int j = i + 1; j < sommets.size(); j++) {
                double dist = matrice.getDistance(sommets.get(i), sommets.get(j));
                if (dist < Double.POSITIVE_INFINITY) {
                    toutesAretes.add(new AreteArbre(sommets.get(i), sommets.get(j), dist));
                }
            }
        }

        toutesAretes.sort(Comparator.comparingDouble(a -> a.poids));

        UnionTrouve uf = new UnionTrouve(sommets);
        double poids = 0;

        for (AreteArbre arete : toutesAretes) {
            if (uf.unir(arete.depart, arete.arrivee)) {
                aretes.add(arete);
                poids += arete.poids;

                if (aretes.size() == sommets.size() - 1) {
                    break;
                }
            }
        }

        return poids;
    }

    public List<AreteArbre> getAretes() {
        return aretes;
    }

    public double getPoidsTotal() {
        return poidsTotal;
    }

    public void afficher() {
        System.out.println("\n===== ARBRE COUVRANT MINIMUM (KRUSKAL) =====");
        System.out.println("Poids total : " + poidsTotal + "m");
        System.out.println("Aretes :");
        for (AreteArbre a : aretes) {
            System.out.printf("  %s --[%.1fm]--> %s\n", a.depart, a.poids, a.arrivee);
        }
        System.out.println("============================================\n");
    }

    public class AreteArbre {
        public final Sommet depart;
        public final Sommet arrivee;
        public final double poids;

        public AreteArbre(Sommet d, Sommet a, double p) {
            this.depart = d;
            this.arrivee = a;
            this.poids = p;
        }
    }
}
