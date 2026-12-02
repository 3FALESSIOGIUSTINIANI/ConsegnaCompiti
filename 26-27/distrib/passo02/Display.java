public class Display {

    public void mostraSnack(Vano[] vani) {
        System.out.println("=== PRODOTTI DISPONIBILI ===");
        for (int i = 0; i < vani.length; i++) {
            Vano vano = vani[i];
            if (vano != null && vano.getProdotto() != null) {
                Prodotto p = vano.getProdotto();
                double prezzoEuro = p.getPrezzoCent() / 100.0;
                System.out.printf("[%s] %s - %.2f € (Disponibili: %d)%n",
                        p.getCodice(), p.getNome(), prezzoEuro, vano.getQuantita());
            }
        }
        System.out.println("============================");
    }

    public void mostraCredito(int creditoCent) {
        double creditoEuro = creditoCent / 100.0;
        System.out.printf("Credito disponibile: %.2f €%n", creditoEuro);
    }

    public void mostraMessaggio(String messaggio) {
        System.out.println("[DISPLAY] " + messaggio);
    }
}