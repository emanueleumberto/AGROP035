import TestModificatori.Test;

public class Main {
    public static void main(String[] args) {

        // In linguaggio OOP si poggia su 4 concetti fondamentali
        // - Incapsulamento
        // - Ereditarietà
        // - Astrazione
        // - Polimorfismo

        // Incapsulamento
        // Modificatori di accesso
        // public | private | protected | package o default

        // Test Modificatori di accesso
        Test t = new Test("public", "Package", "Protected", "Private");
        System.out.println("Public: " + t.var1);
        System.out.println("Package: " );
        System.out.println("Protected: ");
        System.out.println("Private: ");


        // - Ereditarietà
        // Veicolo vt = new Veicolo("Fiat", "Panda", "Bianco");
        // vt.info();

        Automobile a1  = new Automobile("Fiat", "Panda", "Bianco", 3);
        Automobile a2  = new Automobile("Renalult", "Captur", "Nero", 5);

        Moto m1 = new Moto("Honda", "Hornet", "Rosso", 1);
        Moto m2 = new Moto("Ducati", "Monster", "Nero", 2);

        Camper c1 = new Camper("Laika", "Camping", "Bianco",5);

        Smartphone s1 = new Smartphone();

        Veicolo[] veicoli = new Veicolo[5];
        veicoli[0] = a1;
        veicoli[1] = m2;
        veicoli[2] = c1;
        veicoli[3] = m1;
        veicoli[4] = a2;
        // veicoli[5] = s1;

        Veicolo va = a1;
        System.out.println(va.getClass().getSimpleName());

        for (Veicolo v : veicoli) {
            // System.out.println(v.info());
            System.out.println(v.infoDettagli());


//            if(v instanceof Automobile){
//                Automobile a = (Automobile) v;
//                System.out.println(a.info());
//            } else if(v instanceof Moto){
//                Moto m = (Moto) v;
//                System.out.println(m.info());
//            } else if(v instanceof Camper){
//                Camper c = (Camper) v;
//                System.out.println(c.info());
//            } else {
//                System.out.println("????");
//            }
        }




    }
}