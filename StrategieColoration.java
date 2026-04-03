import java.util.*;

public class StrategieColoration implements StrategiePlanning {

    @Override
    public Planning construirePlanning(PlanDeVille plan, int capaciteMax) {

        List<Secteur> secteurs = new ArrayList<>(plan.getSecteurs());
        secteurs.sort((a, b) -> b.getDegre() - a.getDegre()); // tri décroissant

        Map<Secteur, Integer> couleur = new HashMap<>();// map secteur->colo(jour)
        int currentColor = 1;//1er color

        for (Secteur s : secteurs) {//on parcout tous les secteurs
            if (!couleur.containsKey(s)) {//pas de couleur alors attribution de color
                couleur.put(s, currentColor);//current color à Quartier ou sommet

                for (Secteur s2 : secteurs) {//parcours autre secteur non colorié
                    if (!couleur.containsKey(s2)) {
                        boolean compatible = true;//vérification secteur
                        for (Secteur c : couleur.keySet()) {//vérification tout les secteurs soit coloré et color différent de s2
                            if (couleur.get(c) == currentColor &&
                                    plan.getVoisins(s2).contains(c)) {
                                compatible = false;
                                break;
                            }
                        }
                        if (compatible) couleur.put(s2, currentColor);// si compatible , om met s2 dans color
                    }
                }

                currentColor++; // nouvelle color prochian groupe
            }
        }

        Planning planning = new Planning();

        for (int c = 1; c < currentColor; c++) { // color utilisé
            JourCollecte j = new JourCollecte(c);
            for (Secteur s : couleur.keySet()) {// on met dans ce jour toute les meme couleur
                if (couleur.get(s) == c)
                    j.ajouterSecteur(s); // ajout au planning
            }
            planning.ajouterJour(j); // ajouter le jour au planning
        }

        return planning;
    }
}
