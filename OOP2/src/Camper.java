public class Camper extends Veicolo {

    private int numLetti;

    public Camper(String marca, String modello, String colore, int numLetti) {
        super(marca, modello, colore);
        this.numLetti = numLetti;
    }

    public int getNumLetti() { return numLetti; }

    public String info() {
        return "Camper -> Marca: " + this.getMarca() +
                " Modello: " + this.getModello() +
                " Colore: " + this.getColore() +
                " Num.Letti: " + this.numLetti;
    }

    public String infoDettagli() {
        return "Camper -> " + super.infoDettagli() +
                " Num.Letti: " + this.numLetti;
    }
}
