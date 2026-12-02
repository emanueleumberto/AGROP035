public class Automobile {

    // Membri di una classe

    // Attributi o proprietà di istanza
    // Modificatori di accesso | public | private | Protected | Package o Default
    private String marca;
    private String modello;
    private int cilindrata;
    private String colore;
    private String targa;
    private boolean motoreAcceso;
    private Alimentazione tipoalimentazione; // Enum DIESEL, BENZINA, GPL, METANO, ELETTRICO
    private static int count = 0; // Attributi o proprietà di classe

    // Metodi costruttori
    public Automobile(String marca, String modello, int cilindrata, String colore, Alimentazione tipoalimentazione) {
        this.marca = marca;
        this.modello = modello;
        this.cilindrata = cilindrata;
        this.colore = colore;
        this.tipoalimentazione = tipoalimentazione;
        count++;
    }

    public Automobile(String marca, String modello, int cilindrata, String colore, Alimentazione tipoalimentazione, String targa) {
        this.marca = marca;
        this.modello = modello;
        this.cilindrata = cilindrata;
        this.colore = colore;
        this.tipoalimentazione = tipoalimentazione;
        this.targa = targa;
        count++;
    }

    // Metodi di istanza
    public void info() {
        System.out.println("***** Automobile " +  this.marca + " " + this.modello + " *****");
        System.out.println("Cilindrata: " + this.cilindrata);
        System.out.println("Colore: " + this.colore);
        System.out.println("Targa: " + this.targa);
        System.out.println("Alimentazione: " + this.tipoalimentazione);
        // System.out.println("MotoreAcceso: " + this.motoreAcceso); // Motore Acceso || Motore Spento
        if(this.motoreAcceso ) { System.out.println("Motore Acceso"); }
        else { System.out.println("Motore Spento"); }
        System.out.println("**************________**************");
    }

    public void start() {
        this.motoreAcceso = true;
        System.out.println("Automobile " +  this.marca + " " + this.modello + " start!");
    }

    public void stop() {
        this.motoreAcceso = false;
        System.out.println("Automobile " +  this.marca + " " + this.modello + " stop!");
    }

    public void targaAuto(String targa) {
        this.targa = targa;
    }

    // Metodi di classe
    public static void conteggioAutomobiliProdotte() {
        System.out.println("Numero di auto prodotte: " + count);
    }

}
