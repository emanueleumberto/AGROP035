public class Esercizi {

//    Esercizio 1 – Conto corrente: incapsulamento e membri static
//    Creare la classe ContoCorrente con attributi private String titolare e private double saldo.
//            • a) Scrivere due costruttori: uno con il solo titolare (saldo iniziale 0)
//                  e uno con titolare e saldoIniziale; se il saldo iniziale è negativo, impostare 0.
//            • b) Non prevedere alcun setter per saldo; aggiungere solo il getter double getSaldo().
//            • c) Aggiungere boolean deposita(double importo), che accetta solo importi maggiori di zero
//                  e restituisce true se l'operazione è riuscita, false altrimenti.
//            • d) Definire la costante di classe private static final double COMMISSIONE_PRELIEVO = 0.50;
//                  e scrivere boolean preleva(double importo): l'importo deve essere positivo
//                  e il saldo deve coprire importo + COMMISSIONE_PRELIEVO;
//                  in caso di successo si sottrae l'intero totale.
//            • e) Aggiungere un contatore private static int contiAperti, incrementato dai costruttori,
//                  e il metodo statico static int getContiAperti().
//            • f) Scrivere boolean trasferisci(ContoCorrente destinazione, double importo),
//                  che preleva dal conto corrente corrente (con commissione)
//                  e deposita sul conto di destinazione, restituendo false se il prelievo non riesce.
//            • g) Nel main creare un conto Rossi con saldo 100 e un conto Bianchi senza saldo iniziale.
//                  Eseguire su Rossi, in ordine: deposita(50), preleva(30), preleva(200), deposita(-5),
//                  poi trasferisci(Bianchi, 50), stampando ogni esito e i saldi finali.
//            • h) Domanda di comprensione: perché saldo è private e non esiste un setter?
//                  Quali problemi si potrebbero verificare se fosse public?

//    Esercizio 2 – Gestione ticket: enum, switch e array
//    Definire in file separati gli enum Priorita (BASSA, MEDIA, ALTA, CRITICA) e Stato (APERTO, IN_LAVORAZIONE, CHIUSO).
//            • a) Creare la classe Ticket con attributi private int id, String titolo, Priorita priorita e Stato stato.
//                  Lo stato iniziale è APERTO.
//            • b) L'id non viene passato al costruttore: si assegna in automatico con un contatore
//                  private static int prossimoId = 1;, incrementato a ogni creazione (this.id = prossimoId++;).
//                  Aggiungere il metodo statico static int getTicketCreati().
//            • c) Scrivere boolean avanzaStato(), che con uno switch fa passare lo stato da APERTO a IN_LAVORAZIONE
//                  e da IN_LAVORAZIONE a CHIUSO, restituendo true; se il ticket è già CHIUSO restituisce false.
//            • d) Scrivere int getTempoRispostaOre() che, con uno switch sulla priorità, restituisce 2 ore per CRITICA,
//                  8 per ALTA, 24 per MEDIA, 72 per BASSA.
//            • e) Aggiungere i getter necessari (getId, getTitolo, getPriorita, getStato).
//            • f) Nel main creare un array di cinque ticket: Stampante ferma (BASSA), Server down (CRITICA),
//                  Email lente (MEDIA), VPN non funziona (ALTA), Password dimenticata (BASSA).
//                  Far avanzare di un passo il ticket Server down e di tre passi VPN non funziona,
//                  stampando l'esito dell'ultima chiamata.
//            • g) Con un ciclo for-each contare quanti ticket sono in ciascuno stato e individuare,
//                  tra quelli non CHIUSO, il ticket con la priorità più alta
//                  (suggerimento: confrontare i valori restituiti da ordinal()).
//                  Stampare il suo titolo e il tempo di risposta previsto.

//    Esercizio 3 – Abbonamenti palestra: LocalDate e static
//    Definire l'enum TipoAbbonamento (MENSILE, TRIMESTRALE, ANNUALE).
//            • a) Creare la classe Abbonamento con attributi private String iscritto, TipoAbbonamento tipo
//                  e LocalDate dataInizio, un costruttore a tre parametri e il contatore private static int totale
//                  con il getter statico getTotale().
//            • b) Scrivere int getMesi() che, con uno switch, restituisce 12 per ANNUALE, 3 per TRIMESTRALE, 1 per MENSILE.
//            • c) Scrivere LocalDate getDataScadenza(), che aggiunge alla data di inizio il numero di mesi dell'abbonamento (plusMonths).
//            • d) Scrivere boolean isScaduto(LocalDate oggi) (la scadenza è precedente a oggi)
//                  e long giorniRimanenti(LocalDate oggi), che restituisce 0 se l'abbonamento è scaduto,
//                  altrimenti i giorni fra oggi e la scadenza (suggerimento: ChronoUnit.DAYS.between(oggi, scadenza)).
//            • e) Scrivere void rinnova(LocalDate oggi): se l'abbonamento è scaduto, la nuova data di inizio è oggi;
//                  altrimenti è la data di scadenza attuale (il rinnovo parte senza interruzioni).
//            • f) Nel main, con oggi = 02/12/2026, creare quattro abbonamenti: Mario (ANNUALE, 15/01/2026),
//                  Anna (TRIMESTRALE, 20/08/2026), Luca (MENSILE, 25/11/2026), Sara (MENSILE, 31/10/2026).
//                  Con un ciclo stampare per ciascuno scadenza, stato (scaduto o no) e giorni rimanenti.
//            • g) Rinnovare Anna e Luca e stampare le nuove scadenze, poi Abbonamento.getTotale().
//            • h) Domanda di comprensione: perché getDataScadenza() calcola la data ogni volta invece di memorizzarla in un attributo?
//                  Quale vantaggio e quale rischio comporta memorizzarla?

}
