import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String chemin = "src/PLANVILLE.txt";

        PlanDeVille plan = FichierSecteur.lire(chemin);

        PlanificateurPlanning planner = new PlanificateurPlanning();

        Scanner sc = new Scanner(System.in);

        System.out.println("MENU :");
        System.out.println("1 - Hypothese 1 (Coloration)");
        System.out.println("2 - Hypothese 2 (Coloration + Capacite)");
        System.out.print("Votre choix : ");
        int choix = sc.nextInt();

        if (choix == 1) {
            planner.setStrategie(new StrategieColoration());
            Planning p = planner.executer(plan, 0);
            p.afficher();

        } else if (choix == 2) {
            System.out.print("Capacité maximale journalière ? ");
            int cap = sc.nextInt();

            planner.setStrategie(new StrategieCapacite());
            Planning p = planner.executer(plan, cap);
            p.afficher();
        }
    }
}

