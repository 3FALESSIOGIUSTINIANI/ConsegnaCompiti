public class CalcolaCostiResti {
    public boolean creditoSufficiente(int creditoCent, int prezzoCent) {
        return creditoCent >= prezzoCent && prezzoCent >= 0;
    }

    public int calcolaResto(int creditoCent, int prezzoCent) {
        if (!creditoSufficiente(creditoCent, prezzoCent)) {
            throw new IllegalArgumentException("Credito insufficiente o prezzo non valido.");
        }
        return creditoCent - prezzoCent;
    }
}