import java.util.*;

public class StrategieCapacite implements StrategiePlanning {
//HO2-BIN Packing utilise Welsh and Powel
    @Override
    public Planning construirePlanning(PlanDeVille plan, int capaciteMax) {

        StrategieColoration sc = new StrategieColoration(); // application HO1 ou de Weslh and Powel
        Planning colored = sc.construirePlanning(plan, capaciteMax); // planning avec jour de base

        Planning finalPlanning = new Planning();
        int numero = 1; // nouveau planning avec les capacité maximal

        for (JourCollecte jc : colored.getJours()) {// cahque jour coloré

            List<Secteur> secteurs = new ArrayList<>(jc.getSecteurs());
            secteurs.sort((a, b) -> b.getQuantite() - a.getQuantite()); // Tri des quantité décroissante

            JourCollecte courant = new JourCollecte(numero);// nouveau jour vide
            int charge = 0; // somme quantité

            for (Secteur s : secteurs) { // on place un secteur à la fois
                if (charge + s.getQuantite() > capaciteMax) { // si secteur sup à quantité maximal
                    finalPlanning.ajouterJour(courant);
                    numero++;
                    courant = new JourCollecte(numero);
                    charge = 0;
                }
                courant.ajouterSecteur(s);//on ferme le jour
                charge += s.getQuantite();// mise à jour de la charge à 0
            }

            finalPlanning.ajouterJour(courant);// fint avec HO1
            numero++;//on ajoute les nouveau jour crée
        }

        return finalPlanning;
    }
}
