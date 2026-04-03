
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

//Classe principale de l'application de collecte des dechets.
public class ApplicationCollecte {

    private Scanner scanner;
    private int centreTraitement;
    private Map<String, String> mappingFichiers;

    //Constructeur de l'application.

    public ApplicationCollecte() {
        this.scanner = new Scanner(System.in);
        this.centreTraitement = 0;
        this.mappingFichiers = new HashMap<>();
        initialiserMappingFichiers();
    }

    // le mapping entre les choix du menu et les fichiers texte.

    private void initialiserMappingFichiers() {
        mappingFichiers.put("HO1_Cas1", "src/graphe_HO1_Cas1.txt");
        mappingFichiers.put("HO1_Cas2", "src/graphe_HO1_Cas2.txt");
        mappingFichiers.put("HO1_Cas3", "src/graphe_HO1_Cas3.txt");
        mappingFichiers.put("HO2_Cas1", "src/graphe_HO2_Cas1.txt");
        mappingFichiers.put("HO2_Cas2", "src/graphe_HO2_Cas2.txt");
        mappingFichiers.put("HO2_Cas3", "src/graphe_HO2_Cas3.txt");
        mappingFichiers.put("HO3_Cas1", "src/graphe_HO3_Cas1.txt");
        mappingFichiers.put("HO3_Cas2", "src/graphe_HO3_Cas2.txt");
        mappingFichiers.put("HO3_Cas3", "src/graphe_HO3_Cas3.txt");

        System.out.println("fichiers initialise.");

    }

    private String getNomFichier(int hypothese, int cas) {
        String cle = "HO" + hypothese + "_Cas" + cas;
        return mappingFichiers.get(cle);
    }

    private void afficherMenuPrincipal() {
        System.out.println("\n========================================");
        System.out.println("  MENU PRINCIPAL - COLLECTE DES DECHETS");
        System.out.println("========================================");
        System.out.println("1. HO1 - Graphe non oriente");
        System.out.println("2. HO2 - Graphe oriente");
        System.out.println("3. HO3 - Graphe mixte");
        System.out.println("0. Quitter");
        System.out.print("\nVotre choix : ");
    }

    private void afficherSousMenu(String nomHypothese) {
        System.out.println("\n========================================");
        System.out.println("  PROBLEMATIQUE 2 - " + nomHypothese);
        System.out.println("========================================");
        System.out.println("1. Cas 1 - Graphe eulerien");
        System.out.println("2. Cas 2 - Deux sommets impairs/desequilibres");
        System.out.println("3. Cas 3 - Cas general");
        System.out.println("4. Afficher un graphe");
        System.out.println("5. Trajet personnalise");
        System.out.println("0. Retour au menu principal");
        System.out.print("\nVotre choix : ");
    }

    // Affiche le sous-menu pour le trajet personnalise.

    private void afficherMenuTrajetPersonnalise() {
        System.out.println("\n========================================");
        System.out.println("  TRAJET PERSONNALISE");
        System.out.println("========================================");
        System.out.println("1. Cas 1");
        System.out.println("2. Cas 2");
        System.out.println("3. Cas 3");
        System.out.println("0. Retour");
        System.out.print("\nChoisir le cas pour le trajet : ");
    }

    private void afficherResultat(List<Arete> parcours) {
        System.out.println("\n========================================");
        System.out.println("  RESULTAT DU PARCOURS");
        System.out.println("========================================");

        if (parcours == null || parcours.isEmpty()) {
            System.out.println("Aucun parcours trouve.");
            return;
        }

        System.out.println("Depart : Centre de traitement (sommet " + centreTraitement + ")");
        System.out.println("Nombre d'aretes/arcs parcourus : " + parcours.size());
        System.out.println("\nItineraire :");

        int etape = 1;
        for (Arete a : parcours) {
            System.out.println("  Etape " + etape + " : " + a);
            etape++;
        }

        System.out.println("\nRetour au centre de traitement (sommet " + centreTraitement + ")");
    }

    private int lireChoix() {
        try {
            String saisie = scanner.nextLine().trim();
            return Integer.parseInt(saisie);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    //Gere la fonctionnalite de trajet personnalise pour HO1.

    private void gererTrajetPersonnaliseHO1(int cas) {
        String nomFichier = getNomFichier(1, cas);
        System.out.println("\n>>> Trajet personnalise HO1 Cas " + cas + " <<<");

        GrapheNonOriente graphe = new GrapheNonOriente();
        if (!graphe.chargerDepuisFichier(nomFichier)) {
            System.out.println("[ERREUR] Impossible de charger le graphe.");
            return;
        }

        // Preparer le graphe pour le cas
        graphe.preparerGraphePourCas(cas);
        graphe.afficherGraphe();

        // Saisie du centre de collecte
        System.out.print("\nEntrez l'identifiant du centre de collecte : ");
        int idCentre = lireChoix();

        // Saisie du point de collecte
        System.out.print("Entrez l'identifiant du point de collecte a atteindre : ");
        int idPointCollecte = lireChoix();

        // Calcul et affichage du trajet
        ResultatTrajet resultat = graphe.calculerTrajetAllerRetour(idCentre, idPointCollecte);
        resultat.afficher();
    }

    //Gere la fonctionnalite de trajet personnalise pour HO2.

    private void gererTrajetPersonnaliseHO2(int cas) {
        String nomFichier = getNomFichier(2, cas);
        System.out.println("\n>>> Trajet personnalise HO2 Cas " + cas + " <<<");

        GrapheOriente graphe = new GrapheOriente();
        if (!graphe.chargerDepuisFichier(nomFichier)) {
            System.out.println("[ERREUR] Impossible de charger le graphe.");
            return;
        }

        graphe.preparerGraphePourCas(cas);
        graphe.afficherGraphe();

        System.out.print("\nEntrez l'identifiant du centre de collecte : ");
        int idCentre = lireChoix();

        System.out.print("Entrez l'identifiant du point de collecte a atteindre : ");
        int idPointCollecte = lireChoix();

        ResultatTrajet resultat = graphe.calculerTrajetAllerRetour(idCentre, idPointCollecte);
        resultat.afficher();
    }

    //Gere la fonctionnalite de trajet personnalise pour HO3.

    private void gererTrajetPersonnaliseHO3(int cas) {
        String nomFichier = getNomFichier(3, cas);
        System.out.println("\n>>> Trajet personnalise HO3 Cas " + cas + " <<<");

        GrapheMixte graphe = new GrapheMixte();
        if (!graphe.chargerDepuisFichier(nomFichier)) {
            System.out.println("[ERREUR] Impossible de charger le graphe.");
            return;
        }

        graphe.preparerGraphePourCas(cas);
        graphe.afficherGraphe();

        System.out.print("\nEntrez l'identifiant du centre de collecte : ");
        int idCentre = lireChoix();

        System.out.print("Entrez l'identifiant du point de collecte a atteindre : ");
        int idPointCollecte = lireChoix();

        ResultatTrajet resultat = graphe.calculerTrajetAllerRetour(idCentre, idPointCollecte);
        resultat.afficher();
    }

    //Gere le menu pour HO1 (graphe non oriente).

    private void gererMenuHO1() {
        boolean continuer = true;

        while (continuer) {
            afficherSousMenu("HO1 - Graphe non oriente");
            int choix = lireChoix();

            if (choix >= 1 && choix <= 3) {
                String nomFichier = getNomFichier(1, choix);
                System.out.println("\n>>> Selection : HO1 Cas " + choix + " <<<");

                GrapheNonOriente graphe = new GrapheNonOriente();
                boolean chargementOK = graphe.chargerDepuisFichier(nomFichier);

                if (chargementOK) {
                    graphe.afficherGraphe();
                    List<Arete> parcours = graphe.resoudrePostierChinois(choix, centreTraitement);
                    afficherResultat(parcours);
                } else {
                    System.out.println("\n[ERREUR] Impossible de continuer sans fichier valide.");
                }

            } else if (choix == 4) {
                System.out.println("\nQuel graphe afficher ? (1, 2 ou 3) : ");
                int choixAffichage = lireChoix();
                if (choixAffichage >= 1 && choixAffichage <= 3) {
                    String nomFichier = getNomFichier(1, choixAffichage);
                    GrapheNonOriente graphe = new GrapheNonOriente();
                    if (graphe.chargerDepuisFichier(nomFichier)) {
                        graphe.afficherGraphe();
                    }
                }

            } else if (choix == 5) {
                // Menu trajet personnalise
                afficherMenuTrajetPersonnalise();
                int choixCas = lireChoix();
                if (choixCas >= 1 && choixCas <= 3) {
                    gererTrajetPersonnaliseHO1(choixCas);
                }

            } else if (choix == 0) {
                continuer = false;
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }

    //Gere le menu pour HO2 (graphe oriente).

    private void gererMenuHO2() {
        boolean continuer = true;

        while (continuer) {
            afficherSousMenu("HO2 - Graphe oriente");
            int choix = lireChoix();

            if (choix >= 1 && choix <= 3) {
                String nomFichier = getNomFichier(2, choix);
                System.out.println("\n>>> Selection : HO2 Cas " + choix + " <<<");

                GrapheOriente graphe = new GrapheOriente();
                boolean chargementOK = graphe.chargerDepuisFichier(nomFichier);

                if (chargementOK) {
                    graphe.afficherGraphe();
                    List<Arete> parcours = graphe.resoudrePostierChinois(choix, centreTraitement);
                    afficherResultat(parcours);
                } else {
                    System.out.println("\n[ERREUR] Impossible de continuer sans fichier valide.");
                }

            } else if (choix == 4) {
                System.out.println("\nQuel graphe afficher ? (1, 2 ou 3) : ");
                int choixAffichage = lireChoix();
                if (choixAffichage >= 1 && choixAffichage <= 3) {
                    String nomFichier = getNomFichier(2, choixAffichage);
                    GrapheOriente graphe = new GrapheOriente();
                    if (graphe.chargerDepuisFichier(nomFichier)) {
                        graphe.afficherGraphe();
                    }
                }

            } else if (choix == 5) {
                afficherMenuTrajetPersonnalise();
                int choixCas = lireChoix();
                if (choixCas >= 1 && choixCas <= 3) {
                    gererTrajetPersonnaliseHO2(choixCas);
                }

            } else if (choix == 0) {
                continuer = false;
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }

    //Gere le menu pour HO3 (graphe mixte).

    private void gererMenuHO3() {
        boolean continuer = true;

        while (continuer) {
            afficherSousMenu("HO3 - Graphe mixte");
            int choix = lireChoix();

            if (choix >= 1 && choix <= 3) {
                String nomFichier = getNomFichier(3, choix);
                System.out.println("\n>>> Selection : HO3 Cas " + choix + " <<<");

                GrapheMixte graphe = new GrapheMixte();
                boolean chargementOK = graphe.chargerDepuisFichier(nomFichier);

                if (chargementOK) {
                    graphe.afficherGraphe();
                    List<Arete> parcours = graphe.resoudrePostierChinois(choix, centreTraitement);
                    afficherResultat(parcours);
                } else {
                    System.out.println("\n[ERREUR] Impossible de continuer sans fichier valide.");
                }

            } else if (choix == 4) {
                System.out.println("\nQuel graphe afficher ? (1, 2 ou 3) : ");
                int choixAffichage = lireChoix();
                if (choixAffichage >= 1 && choixAffichage <= 3) {
                    String nomFichier = getNomFichier(3, choixAffichage);
                    GrapheMixte graphe = new GrapheMixte();
                    if (graphe.chargerDepuisFichier(nomFichier)) {
                        graphe.afficherGraphe();
                    }
                }

            } else if (choix == 5) {
                afficherMenuTrajetPersonnalise();
                int choixCas = lireChoix();
                if (choixCas >= 1 && choixCas <= 3) {
                    gererTrajetPersonnaliseHO3(choixCas);
                }

            } else if (choix == 0) {
                continuer = false;
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }

    //Lance l'application.

    public void lancer() {
        System.out.println("================================================");
        System.out.println("  APPLICATION DE COLLECTE DES DECHETS");
        System.out.println("  Problematique 2 - Theme 1 : Postier Chinois");
        System.out.println("================================================");
        System.out.println("Centre de traitement par defaut : Sommet " + centreTraitement);

        boolean continuer = true;

        while (continuer) {
            afficherMenuPrincipal();
            int choix = lireChoix();

            switch (choix) {
                case 1:
                    gererMenuHO1();
                    break;
                case 2:
                    gererMenuHO2();
                    break;
                case 3:
                    gererMenuHO3();
                    break;
                case 0:
                    continuer = false;
                    System.out.println("\nAu revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        ApplicationCollecte application = new ApplicationCollecte();
        application.lancer();
    }
}