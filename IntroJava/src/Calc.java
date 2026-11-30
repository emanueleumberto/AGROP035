public class Calc {

    public void somma(int a, int b) {
        System.out.println("int" + " | " + "int");
    }

    public void somma(int a, int b, int c) {
        System.out.println("int" + " | " + "int" + " | " + "int");
    }

    public void somma(double a, double b) {
        System.out.println("double" + " | " + "double");
    }

    public void stampa(String s, int n) {
        System.out.println("String" + " | " + "int");
    }

    public void stampa(int n, String s) {
        System.out.println("int" + " | " + "String");
    }

    public void provaScope() {
        String locale = "metodo";
        {
            String blocco = "blocco";
            System.out.println(locale + " " + blocco);
        }
        System.out.println(locale);
        // System.out.println(blocco);  ERRORE!!!
    }

}
