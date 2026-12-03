package Esercizio3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Abbonamento {

    // a) Creare la classe Abbonamento con attributi private String iscritto, TipoAbbonamento tipo
    // e LocalDate dataInizio, un costruttore a tre parametri e il contatore private static int totale
    // con il getter statico getTotale().

    private String iscritto;
    private TipoAbbonamento tipo;
    private LocalDate dataInizio;
    private static int totale = 0;
    private LocalDate dataFine; // Aggiungo alla traccia questa nuova variabile

    public Abbonamento(String iscritto, TipoAbbonamento tipo, LocalDate dataInizio) {
        this.iscritto = iscritto;
        this.tipo = tipo;
        this.dataInizio = dataInizio;
        this.dataFine = this.getDataScadenza(); // Aggiungo alla traccia questo calcolo
        totale++;
    }

    public static int getTotale() {
        return totale;
    }

    public String getIscritto() {return iscritto;}
    public TipoAbbonamento getTipo() {return tipo;}
    public LocalDate getDataInizio() {return dataInizio;}
    public LocalDate getDataFine() {return dataFine;}

    // b) Scrivere int getMesi() che, con uno switch, restituisce 12 per ANNUALE,
    // 3 per TRIMESTRALE, 1 per MENSILE.
    public int getMesi() {
        switch (this.tipo) {
            case ANNUALE -> { return 12; }
            case TRIMESTRALE ->  { return 3; }
            case MENSILE ->  { return 1; }
            default -> { return 0; }
        }
    }

    // c) Scrivere LocalDate getDataScadenza(), che aggiunge alla data di inizio
    // il numero di mesi dell'abbonamento (plusMonths).
    public LocalDate getDataScadenza() {
        return this.dataInizio.plusMonths(this.getMesi());
    }

    // d) Scrivere boolean isScaduto(LocalDate oggi) (la scadenza è precedente a oggi)
    // e long giorniRimanenti(LocalDate oggi), che restituisce 0 se l'abbonamento è scaduto,
    // altrimenti i giorni fra oggi e la scadenza (suggerimento: ChronoUnit.DAYS.between(oggi, scadenza)).
    public boolean isScaduto(LocalDate oggi) {
        return this.giorniRimanenti(oggi) <= 0;
    }

    public long giorniRimanenti(LocalDate oggi) {
        long giorni = ChronoUnit.DAYS.between(oggi, this.dataFine);
        // if(giorni > 0) return giorni;
        // else return 0;
        return (giorni > 0) ? giorni : 0; // Operatore ternario
    }

    // e) Scrivere void rinnova(LocalDate oggi): se l'abbonamento è scaduto, la nuova data di inizio è oggi;
    // altrimenti è la data di scadenza attuale (il rinnovo parte senza interruzioni).
    public void rinnova(LocalDate oggi) {
        if(this.isScaduto(oggi)) {
            this.dataInizio = oggi;
            this.dataFine = this.getDataScadenza();
            System.out.println("La tua nuova scadenza è: " + getDataScadenza());
        } else {
            this.dataFine = this.dataFine.plusMonths(this.getMesi());
            System.out.println("La tua nuova scadenza è: " + getDataScadenza().plusMonths(this.getMesi()));
        }
    }
}
