public abstract class GestorePagamento {
    protected final CalcolaCostiResti calcolatore;

    public GestorePagamento(CalcolaCostiResti calcolatore) {
        this.calcolatore = calcolatore;
    }

    // Metodi astratti: ogni sottoclasse decide come gestirli
    public abstract boolean paga(int prezzoCent);

    public abstract int getCreditoCent();
}