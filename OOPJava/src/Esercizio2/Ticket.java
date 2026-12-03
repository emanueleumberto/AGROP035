package Esercizio2;

public class Ticket {

    // a) Creare la classe Ticket con attributi private int id, String titolo, Priorita priorita e Stato stato.
    // Lo stato iniziale è APERTO.

    private int id;
    private String titolo;
    private Priorita priorita;
    private Stato stato;

    // b) L'id non viene passato al costruttore: si assegna in automatico con un contatore
    // private static int prossimoId = 1;, incrementato a ogni creazione (this.id = prossimoId++;).
    // Aggiungere il metodo statico static int getTicketCreati().
    private static int prossimoId = 1;

    public Ticket(String titolo, Priorita priorita) {
        this.titolo = titolo;
        this.id = prossimoId++;
        this.stato = Stato.APERTO;
        this.priorita = priorita;
    }

    // c) Scrivere boolean avanzaStato(), che con uno switch fa passare lo stato da APERTO a IN_LAVORAZIONE
    // e da IN_LAVORAZIONE a CHIUSO, restituendo true; se il ticket è già CHIUSO restituisce false.
    public boolean avanzaStato() {
        switch (this.stato) {
            case Stato.APERTO -> {
                this.stato = Stato.IN_LAVORAZIONE;
                System.out.println("Avanza stato in " + this.stato);
                return true;
            }
            case Stato.IN_LAVORAZIONE -> {
                this.stato = Stato.CHIUSO;
                System.out.println("Avanza stato in " + this.stato);
                return true;
            }
            case Stato.CHIUSO -> {
                System.out.println("Tiket " + this.stato);
                return false;
            }
        }
        return false;
    }

    // d) Scrivere int getTempoRispostaOre() che, con uno switch sulla priorità, restituisce
    // 2 ore per CRITICA, 8 per ALTA, 24 per MEDIA, 72 per BASSA.
    public int getTempoRispostaOre() {
        switch (this.priorita) {
            case priorita.CRITICA -> { return 2; }
            case priorita.ALTA -> { return 8; }
            case priorita.MEDIA -> { return 24; }
            case priorita.BASSA -> { return 72; }
        }
        return 0;
    }

    // e) Aggiungere i getter necessari (getId, getTitolo, getPriorita, getStato).
    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public Priorita getPriorita() { return priorita; }
    public Stato getStato() { return stato; }

    public static int getTicketCreati() {
        return prossimoId;
    }


}
