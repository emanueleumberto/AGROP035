package Esercizio1;

public class ContoCorrente {

    private String titolare;
    private double saldo;

    // d) Definire la costante di classe private static final double COMMISSIONE_PRELIEVO = 0.50;
    private static final double COMMISSIONE_PRELIEVO = 0.50;

    // e) Aggiungere un contatore private static int contiAperti, incrementato dai costruttori,
    // e il metodo statico static int getContiAperti().
    private static int contiAperti = 0;

    // a) Scrivere due costruttori: uno con il solo titolare (saldo iniziale 0)
    // e uno con titolare e saldoIniziale; se il saldo iniziale è negativo, impostare 0.
    public ContoCorrente(String titolare) {
        this.titolare = titolare;
        this.saldo = 0;
        contiAperti++;
    }

    public ContoCorrente(String titolare, double saldoIniziale) {
        this.titolare = titolare;
        if(saldoIniziale < 0) this.saldo = 0;
        else this.saldo = saldoIniziale;
        contiAperti++;
    }

    // b) Non prevedere alcun setter per saldo; aggiungere solo il getter double getSaldo().
    public double getSaldo() {
        return this.saldo;
    }

    // c) Aggiungere boolean deposita(double importo), che accetta solo importi maggiori di zero
    // e restituisce true se l'operazione è riuscita, false altrimenti.
    public boolean deposita(double importo) {
        if(importo < 0) {
            System.err.println("Importo negativo. Errore!");
            return false;
        } else {
            this.saldo += importo;
            System.out.println("Importo " + importo + " depositato nel conto corrente.");
            return true;
        }
    }

    // d) Definire la costante di classe private static final double COMMISSIONE_PRELIEVO = 0.50;
    // e scrivere boolean preleva(double importo): l'importo deve essere positivo
    // e il saldo deve coprire importo + COMMISSIONE_PRELIEVO;
    // in caso di successo si sottrae l'intero totale.
    public boolean preleva(double importo) {
        if(importo < 0) {
            System.err.println("Importo negativo. Errore!");
            return false;
        } else if (this.saldo < (importo + COMMISSIONE_PRELIEVO) ) {
            System.err.println("Saldo insufficiente. Errore!");
            return false;
        } else {
            this.saldo -= (importo + COMMISSIONE_PRELIEVO);
            System.out.println("Prelievo di " + importo + " + Commissione di " + COMMISSIONE_PRELIEVO + "!");
            return true;
        }
    }

    // e) Aggiungere un contatore private static int contiAperti, incrementato dai costruttori,
    // e il metodo statico static int getContiAperti().
    public static int getContiAperti() {
        return contiAperti;
    }

    // f) Scrivere boolean trasferisci(ContoCorrente destinazione, double importo),
    // che preleva dal conto corrente corrente (con commissione)
    // e deposita sul conto di destinazione, restituendo false se il prelievo non riesce.
    public boolean trasferisci(ContoCorrente destinazione, double importo) {
        System.out.println("Trasferimento in corso...");
        if(this.preleva(importo)) {
            destinazione.deposita(importo);
            return true;
        } else {
            return false;
        }
    }

}
