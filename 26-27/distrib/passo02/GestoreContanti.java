public class GestoreContanti {
    private final CalcolaCostiResti calcolatore;
    private int creditoCent;

    public GestoreContanti(CalcolaCostiResti calcolatore) {
        this.calcolatore = calcolatore;
        this.creditoCent = 0;
    }
    public void inserisciContanti(int importoCent) {
        if (importoCent > 0) {
            this.creditoCent += importoCent;
        }
    }

    public boolean paga(int prezzoCent) {
        if (calcolatore.creditoSufficiente(creditoCent, prezzoCent)) {
            creditoCent = calcolatore.calcolaResto(creditoCent, prezzoCent);
            return true;
        }
        return false;
    }

    public int restituisciResto() {
        int resto = this.creditoCent;
        this.creditoCent = 0;
        return resto;
    }

    public int getCreditoCent() {
        return creditoCent;
    }

}