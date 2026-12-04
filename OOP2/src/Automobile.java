public class Automobile extends Veicolo {

    private int numPorte;

    public Automobile(String marca, String modello, String colore, int numPorte) {
        super(marca, modello, colore);
        this.numPorte = numPorte;
    }

    public int getNumPorte() { return numPorte; }

    public String info() {
        return "Automobile -> Marca: " + this.getMarca() +
                " Modello: " + this.getModello() +
                " Colore: " + this.getColore() +
                " Num.Porte: " + this.numPorte;
    }

    public String infoDettagli() {
        return "Automobile -> " + super.infoDettagli() +
                " Num.Porte: " + this.numPorte;
    }
}
