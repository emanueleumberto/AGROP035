public class Moto extends Veicolo {

    private int numPosti;

    public Moto(String marca, String modello, String colore, int numPosti) {
        super(marca, modello, colore);
        this.numPosti = numPosti;
    }

    public int getNumPosti() { return numPosti; }

    public String info() {
        return "Moto -> Marca: " + this.getMarca() +
                " Modello: " + this.getModello() +
                " Colore: " + this.getColore() +
                " Num.Posti: " + this.numPosti;
    }

    public String infoDettagli() {
        return "Moto -> " + super.infoDettagli() +
                " Num.Posti: " + this.numPosti;
    }
}
