package Esercizio3;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Abbonamento a = new Abbonamento("Mario Rossi", TipoAbbonamento.MENSILE, LocalDate.of(2026,11,10));

        System.out.println("Numero di mesi di abbonamento di Mario Rossi: " + a.getMesi());
        System.out.println("Data di scadenza abbonamento di Mario Rossi: " + a.getDataScadenza());
        System.out.println("Ad oggi " + LocalDate.now() + " restano al tuo abbonamento: " + a.giorniRimanenti(LocalDate.now()) + " giorni");
        System.out.println("Ad oggi " + LocalDate.now() + " il tuo abbonamento è scaduto: " + a.isScaduto(LocalDate.now()));
        a.rinnova(LocalDate.now());


        // f) Nel main, con oggi = 02/12/2026, creare quattro abbonamenti: Mario (ANNUALE, 15/01/2026),
        // Anna (TRIMESTRALE, 20/08/2026), Luca (MENSILE, 25/11/2026), Sara (MENSILE, 31/10/2026).
        // Con un ciclo stampare per ciascuno scadenza, stato (scaduto o no) e giorni rimanenti.
        LocalDate oggi = LocalDate.of(2026, 12, 2);
        Abbonamento mario = new Abbonamento("Mario Verdi", TipoAbbonamento.ANNUALE, LocalDate.of(2026,1,15));
        Abbonamento anna = new Abbonamento("Anna Gialli", TipoAbbonamento.TRIMESTRALE, LocalDate.of(2026,8,20));
        Abbonamento luca = new Abbonamento("Luca Neri", TipoAbbonamento.MENSILE, LocalDate.of(2026,11,25));
        Abbonamento sara = new Abbonamento("Sara Rossi", TipoAbbonamento.MENSILE, LocalDate.of(2026,10,31));

        Abbonamento[] abbonamenti = { mario, anna, luca, sara };
        for (Abbonamento abbonamento : abbonamenti) {
            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Abbonamento di " + abbonamento.getIscritto() + " Tipo Abbonamento: " + abbonamento.getTipo());
            System.out.println("Data iscrizione: " + abbonamento.getDataInizio() + " data di scadenza: " + abbonamento.getDataScadenza());
            System.out.println("Abbonamento scaduto: " +  abbonamento.isScaduto(LocalDate.now()));
            System.out.println("Giorni rimanenti: " + abbonamento.giorniRimanenti(LocalDate.now()));
        }

        // g) Rinnovare Anna e Luca e stampare le nuove scadenze, poi Abbonamento.getTotale().
        abbonamenti[1].rinnova(LocalDate.now());
        abbonamenti[2].rinnova(LocalDate.now());

        System.out.println("******************* Abbonamenti rinnovati ***************************");

        for (Abbonamento abbonamento : abbonamenti) {
            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Abbonamento di " + abbonamento.getIscritto() + " Tipo Abbonamento: " + abbonamento.getTipo());
            System.out.println("Data iscrizione: " + abbonamento.getDataInizio() + " data di scadenza: " + abbonamento.getDataFine());
            System.out.println("Abbonamento scaduto: " +  abbonamento.isScaduto(LocalDate.now()));
            System.out.println("Giorni rimanenti: " + abbonamento.giorniRimanenti(LocalDate.now()));
        }


        System.out.println("Numero di abbonamenti creati: " +  Abbonamento.getTotale());
    }
}