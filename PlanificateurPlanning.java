public class PlanificateurPlanning {

    private StrategiePlanning strategie;

    public void setStrategie(StrategiePlanning s) {
        this.strategie = s;
    }

    public Planning executer(PlanDeVille plan, int capaciteMax) {
        return strategie.construirePlanning(plan, capaciteMax);
    }
}
