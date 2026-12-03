package Esercizio1;

public class Main {
    public static void main(String[] args) {

        // g) Nel main creare un conto Rossi con saldo 100 e un conto Bianchi senza saldo iniziale.
        // Eseguire su Rossi, in ordine: deposita(50), preleva(30), preleva(200), deposita(-5),
        // poi trasferisci(Bianchi, 50), stampando ogni esito e i saldi finali.
        ContoCorrente ccRossi = new ContoCorrente("Mario Rossi", 100);
        System.out.println("Il Conto Corrente di Mario Rossi ha un saldo di: " + ccRossi.getSaldo());

        ContoCorrente ccBianchi = new ContoCorrente("Antonio Bianchi");
        System.out.println("Il Conto Corrente di Antonio Bianchi ha un saldo di: " + ccBianchi.getSaldo());

        ccRossi.deposita(50);
        ccRossi.preleva(30);
        ccRossi.preleva(200);
        ccRossi.deposita(-5);
        ccRossi.trasferisci(ccBianchi, 50);

        System.out.println("Il Conto Corrente di Mario Rossi ha un saldo di: " + ccRossi.getSaldo());
        System.out.println("Il Conto Corrente di Antonio Bianchi ha un saldo di: " + ccBianchi.getSaldo());

        // h) Domanda di comprensione: perché saldo è private e non esiste un setter?
        // Quali problemi si potrebbero verificare se fosse public?


    }
}