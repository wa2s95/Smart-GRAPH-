import java.time.LocalDate;

    public class DemandeCollecte {
        private String rue;
        private int numeroPoint;
        private LocalDate date;

        public DemandeCollecte(String rue, int numeroPoint, LocalDate date) {
            this.rue = rue;
            this.numeroPoint = numeroPoint;
            this.date = date;
        }

        public String getRue() { return rue; }
        public int getNumeroPoint() { return numeroPoint; }
        public LocalDate getDate() { return date;}
    }
