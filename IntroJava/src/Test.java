public class Test {

    // Membri di una classe

    // Attributi o proprietà di istanza
    // Scope Globale -> Ambito di visibilità globale
    String nome;
    String tipo;
    int numero;
    boolean stato = false;

    // Metodo costruttore
    public Test(String nome, String tipo, int numero) {
        this.nome = nome;
        this.tipo = tipo;
        this.numero = numero;
    }
    public Test(String nome, int numero) {
        this.nome = nome;
        this.tipo = "Test di controllo";
        this.numero = numero;
    }

    // Metodo di istanza
    public void printInfo() {
        // Blocco di istruzione che svolgerà il metodo info()
        System.out.println(this.nome + " | " + this.tipo + " | num." + this.numero + " Test: " + this.stato);
    }

    public String getInfo() {
        String info = this.nome + " | " + this.tipo + " | num." + this.numero + " Test: " + this.stato;
        return info;
    }

    public void avviaTest() {
        this.stato = true;
        System.out.println("Test: " + this.nome + " avviato correttamente!");
    }

    public void stopTest() {
        this.stato = false;
        System.out.println("Test: " + this.nome + " fermato!!!");

    }

    public void testScope() {
        // Scope di metodo -> Ambito di visibilità locale al metodo
        String locale = "Sono una varibile locale al metodo";

        {
            // Scope di blocco -> Ambito di visibilità locale al blocco
            String blocco = "Sono una varibile di blocco";

            System.out.println(nome);
            System.out.println(locale);
            System.out.println(blocco);
        }

        System.out.println(locale);
        System.out.println(nome);
        // System.out.println(blocco); // Errore non posso leggere variabili di blocco da fuori il blocco in cui sono state definite
    }

    // Posso creare più metodi con lo stesso nome ma con firma differente.
    // La firma di un metodo può differire in:
    // Numero di parametri
    // Tipo di parametri
    // Posizione dei parametri
    public void poliInfo() {
        System.out.println("Sono il metodo poliInfo()");
    }

    public void poliInfo(String nome) {
        System.out.println("Sono il metodo poliInfo(String nome)");
    }

    public void poliInfo(int numero) {
        System.out.println("Sono il metodo poliInfo(int numero)");
    }

    public void poliInfo(String nome, int numero) {
        System.out.println("Sono il metodo poliInfo(String nome, int numero)");
    }

    public void poliInfo(int numero, String nome) {
        System.out.println("Sono il metodo poliInfo(int numero, String nome)");
    }

}
