public class GestoreChiavetta {
    private final CalcolaCostiResti calcolatore;
    private int saldoCent;

    public GestoreChiavetta(CalcolaCostiResti calcolatore, int saldoInizialeCent) {
        this.calcolatore = calcolatore;
        this.saldoCent = Math.max(0, saldoInizialeCent);
    }

    public GestoreChiavetta(CalcolaCostiResti calcolatore) {
        this(calcolatore, 0);
    }

    public void ricarica(int importoCent) {
        if (importoCent > 0) {
            this.saldoCent += importoCent;
        }
    }

    public int calcolaPrezzoScontato(int prezzoCent) {
        return (int) Math.round(prezzoCent * 0.9);
    }

    public boolean paga(int prezzoCent) {
        int prezzoScontato = calcolaPrezzoScontato(prezzoCent);
        if (calcolatore.creditoSufficiente(saldoCent, prezzoScontato)) {
            saldoCent = calcolatore.calcolaResto(saldoCent, prezzoScontato);
            return true;
        }
        return false;
    }

    public int getSaldoCent() {
        return saldoCent;
    }
    }