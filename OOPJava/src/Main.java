import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Automobile a1 = new Automobile("Fiat", "Panda", 1000, "Bianca", Alimentazione.BENZINA);
//        a1.marca = "Fiat";
//        a1.modello = "Panda";
//        a1.colore = "Bianca";
//        a1.cilindrata = 1000;
//        a1.tipoalimentazione = "Benzina";
//        a1.targa = ;

        a1.targaAuto("AB123CD");



        a1.start();
        a1.info();

        Automobile a2 = new Automobile("Renault", "Captur", 1200, "Nero", Alimentazione.GPL, "EF456GH");
        a2.info();

        Automobile a3 = new Automobile("Renault", "Twingo", 1000, "Verde", Alimentazione.BENZINA, "BG789LK");
        a3.info();

        Automobile.conteggioAutomobiliProdotte();

    }
}