class Libro {

    String titolo;
    String autore;
    int pagine;
    boolean inPrestito = false;

    public Libro(String titolo, String autore, int pagine) {
        this.titolo = titolo;
        this.autore = autore;
        this.pagine = pagine;
    }

    public Libro(String titolo, String autore) {
        this.titolo = titolo;
        this.autore = autore;
        this.pagine = 100;
    }

    public void printInfo() {
        System.out.println(this.titolo + " | " + this.autore + " | " +  this.pagine);
    }

    public String getInfo() {
        return this.titolo + " autore: " + this.autore +  " pagine: " + this.pagine + " in Prestito: " + this.inPrestito;
    }

    public void presta() {
        this.inPrestito = true;
        System.out.println("Libro " + this.titolo + " preso in prestito!");
    }

    public void restituisci() {
        this.inPrestito = false;
        System.out.println("Libro " + this.titolo + " restituito!");
    }
}