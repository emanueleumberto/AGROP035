import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Commenti a riga singola
        // ctrl + / -> Commenti a riga singola

        /*
        Commento
        multi
        riga
        */
        // ctrl + shift + / -> Commenti multi riga

        /**
         * Commento con notazione JavaDOC
         */

        // sout -> System.out.println();
        // serr -> System.err.println();

        // System.out.println("Hello World!");
        // System.err.println("Error!");

        // Linguaggi debolmente tipizzati
        // Java è un linguaggio FORTEMENTE tipizzato

        // Una variabile in Java è una locazione di memoria in grado di memorizzare un dato
        //        // tipo nome = valore

        // Tipi di dato primitivi in JAVA
        // boolean      -> 1  bit
        // char         -> 16 bit
        // byte         -> 8  bit
        // short        -> 16 bit
        // int          -> 32 bit (default)
        // long         -> 64 bit
        // float        -> 32 bit
        // double       -> 64 bit (default)

        int x = 25; // Dichiarazione e Inizializzazione di una variabile
        int v; // Dichiarazione di una variabile
        v = 10; // Inizializzazione di una variabile

        // Dichiarazioni multiple di variabili
        int num1, num2, num3;

        // Definire una costante in java
        final int NOME_COSTANTE = 10;

        boolean b = true;
        char c = 'C';
        short sh = 25;
        int i = 25;
        long l = 25;
        double d = 25.5;
        float f = 25.5f;

        // Variabile di tipo Stringa
        String str = new String("Ciao a tutti");
        String s = "Sono una Stringa";
        String numStr = "35";

        // Cast (Conversione) di una variabile
        int n1Int = sh;         // Conversione (cast) implicita | piccolo -> grande
        int n2Int = (int) l;    // Conversione (cast) esplicita | grande -> piccolo
        int n3Int = (int) d;    // Conversione (cast) esplicita | grande double -> piccolo int
        // int n4Int = b;          // ERRORE | boolean -> int
        int n5Int = Integer.parseInt(numStr);           // Conversione (parse) esplicita tra dati di tipo String e Int
        double nDouble = Double.parseDouble(numStr);    // Conversione (parse) esplicita tra dati di tipo String e Double
        long nLong = Long.parseLong(numStr);            // Conversione (parse) esplicita tra dati di tipo String e Long

        // Variabile di tipo Stringa
        String st = " Sono una stringa!!! ";

        System.out.println("Stringa: " + st);
        System.out.println("Length: " + st.length());
        System.out.println("Empty: " + st.isEmpty());
        System.out.println("UpperCase: " + st.toUpperCase());
        System.out.println("LowerCase: " + st.toLowerCase());
        System.out.println("Trim: " + st.trim());
        System.out.println("Repeat: " + st.repeat(3));
        System.out.println("Replace: " + st.replace('a', 'x'));
        System.out.println("Equals: " + st.equals("Sono una stringa!!!"));
        System.out.println("IndexOf: " + st.indexOf("!"));
        System.out.println("CharAt: " + st.charAt(7));

        // Operatori
        // Operatore di assegnamento
        //  =

        // Operatori aritmetici
        //  + - * / %

        int n1 = 10;
        int n2 = 3;

        int r = n1/n2;
        int resto = n1%n2;
        System.out.println("Divisione intero: " + r + " con resto di: " + resto);

        double db = (double) n1/n2;
        System.out.println("Divisione double: " + db);

        // Operatori aritmetici di assegnamento
        //  += -= *= /= %=
        int nn = 10;
        // nn = nn + 3;
        nn += 3;
        System.out.println(nn);

        // Operatori unari di pre o post incremento e pre o post decremento
        // nn = nn + 1;
        // nn += 1;
        nn++;
        ++nn;
        nn--;
        --nn;
        System.out.println(nn);

        int x1 = 25;
        // int x2 = x1 + 1;
        // int x2 = x1++;
        int x2 = ++x1;
        System.out.println(x1 + " | " + x2);

        // Operatori Relazionali
        // Restituiscono sempre un valore booleano (true | false)
        //  == != > < >= <=
        int g = 25;
        int n = 20;
        System.out.println("25 è uguale a 20: " + (g == n));
        System.out.println("25 è diverso da 20: " + (g != n));
        System.out.println("25 è maggiore di 20: " + (g > n));
        System.out.println("25 è minore di 20: " + (g < n));

        // Operatori Logici
        // And  -> &&
        // OR   -> ||
        // NOT  -> !
        // XOR  -> ^

        // condizione1 && condizione2 --> true && true --> true
        // condizione1 && condizione2 --> true && false --> false
        // condizione1 && condizione2 --> false && true --> false
        // condizione1 && condizione2 --> false && false --> false

        // condizione1 || condizione2 --> true || true --> true
        // condizione1 || condizione2 --> true || false --> true
        // condizione1 || condizione2 --> false || true --> true
        // condizione1 || condizione2 --> false || false --> false

        // condizione1 ^ condizione2 --> true ^ true --> false
        // condizione1 ^ condizione2 --> true ^ false --> true
        // condizione1 ^ condizione2 --> false ^ true --> true
        // condizione1 ^ condizione2 --> false ^ false --> false

        // !true --> false
        // !false --> true

        // Scanner -> per interagire con l'utente nel terminale
        // Creo un oggetto capace di leggere da terminale valori inseriti da un utente
        Scanner sc = new Scanner(System.in);
        // System.out.println("Digita un valore: ");
        // int val = sc.nextInt(); // Chiede di inserire un numero intero
        // double val = sc.nextDouble(); // Chiede di inserire un numero decimale
        // boolean val =  sc.nextBoolean(); // Chiede di inserire un valore booleano
        // String val =  sc.nextLine(); // Chiede di inserire un valore Stringa
        // System.out.println("Il numero inserito è: " + val);

        // leggendo prima nextInt() e poi nextLine(), quest'ultimo restituisce una stringa vuota
        // perché consuma il carattere di a capo rimasto nel buffer.
        // Soluzione: aggiungere una chiamata a nextLine() a vuoto dopo nextInt() oppure utilizzare nextLine().
        // num1 =  Integer.parseInt(sc.nextLine());
        // num2 = Integer.parseInt(sc.nextLine());
        // System.out.println(num1 + num2);


        System.out.println("Lezione 2 ----------------------------------------------");

        // Variabili -> Camel-case -> Prima lettera minuscola e poi ogni ulteriore parola con l'iniziale maiuscola (variabileIntroJava)
        // Costanti -> Snake-case -> Tutto maiuscolo e ogni ulteriore parola è collegata da un underscore (INTRO_JAVA)

        // Classi -> Pascal-case -> Prima lettera maiuscola e poi ogni ulteriore parola con l'iniziale maiuscola (IntroJava)
        // Interfacce -> Pascal-case -> Prima lettera maiuscola e poi ogni ulteriore parola con l'iniziale maiuscola (IntroJava)
        // Metodi -> Camel-case -> Prima lettera minuscola e poi ogni ulteriore parola con l'iniziale maiuscola (metodoIntroJava)
        // Package -> Snake-case -> Prima lettera minuscola e poi ogni ulteriore parola è collegata da un underscore (intro_java)


        // Classi in Java
        // Una classe è un raggruppamento concettuale
        // che definisce le caratteristiche condivise tra tutti gli oggetti della classe
        // Una classe può contenere attributi o proprietà, metodi e costruttori

        // Attributo    -> [modificatore] tipo nome
        // Costruttore  -> [modificatore] nomeClasse(...tipoParamentro nomeparametro)
        // Metodo       -> [modificatore] void|tipoDiRitorno nomeMetodo(...tipoParamentro nomeparametro)


        String testo = new String("Sono una stringa");
//        Test t1 = new Test(); // Istanza o Oggetto
//        t1.nome = "Test numero 1";
//        t1.tipo = "Test di sistema";
//        t1.numero = 255615;
        Test t1 = new Test("Test numero 1", "Test di sistema", 255615);

//        Test t2 = new Test();
//        t2.nome = "Test numero 2";
//        t2.tipo = "Test di logica";
//        t2.numero = 347963;
        Test t2 = new Test("Test numero 2", "Test di logica", 347963);

        Test t3 = new Test("Test numero 3", 153694);

//        System.out.println(t1.nome + " | " + t1.tipo + " | " + t1.numero);
//        System.out.println(t2.nome + " | " + t2.tipo + " | " + t2.numero);
//        t1.printInfo();
//        t2.printInfo();
//        t1.avviaTest();
//        t2.avviaTest();
//        t1.printInfo();
//        t2.printInfo();
//        t1.stopTest();
//        t1.printInfo();
//        t2.printInfo();
//        t3.printInfo();
//
//        String info = t1.getInfo();
//        System.out.println(info);
//
//        t1.poliInfo();
//        t1.poliInfo("");
//        t1.poliInfo(0);
//        t1.poliInfo("", 0);
//        t1.poliInfo(0, "");

        // Array in Java
        // Un array è un tipo di dato che aggrega più valori dello stesso tipo nella stessa locazione di memoria
        // Un array in Java ha una lunghezza fissa, da definire in fase di creazione.
        // in un array posso accedere a gli elementi interni utilizzando l'indice
        // in un array memorizziamo i valori dall'indice 0 a n-1
        // [  0      1      2        3         4    ]
        // ["uno", "due", "tre", "quattro", "cinque"]

        String nomeStringa = new String("valore stringa");
        String[] arr = new String[5];
        arr[0] = "Primo valore";
        arr[3] = "Secondo valore";

        // System.out.println(arr[3]);
        System.out.println(Arrays.toString(arr));

        //            0 1 2 3 4
        int[] nums = {1,2,3,4,5};
        System.out.println(nums.length);
        // System.out.println(nums[2]);
        System.out.println(Arrays.toString(nums));

        // Algoritmi, strutture di controllo e strutture iterative
        // IF-ELSE | SWITCH | FOR | WHILE | DO-WHILE

        // IF-ELSE
        // if(condizione) {blocco di istruzioni}
        // else if (consdizione) {blocco di istruzioni}
        // ...
        // else {blocco di istruzioni}

        int numx = 5;
        if(numx > 10) {
            System.out.println("Valore > di 10");
            if(numx % 2 == 0) {
                System.out.println("Numero pari");
            } else {
                System.out.println("Numero dispari");
            }
        } else if(numx == 10) {
            System.out.println("Valore = a 10");
        } else if(numx < 0) {
            System.out.println("Valore errato!!");
        } else {
            System.out.println("Valore compreso tra 0 e 9");
        }
        System.out.println("Fine controllo");

        // SWITCH
        // switch (espressione)
        // case n: blocco di istruzioni; break;
        // ....
        // case n: blocco di istruzioni; break;
        // default: blocco di istruzioni; break;

        System.out.print("Scegli un numero da 1-5: ");
        int o = 3; // Integer.parseInt(sc.nextLine());
        switch (o) {
            case 1: System.out.println("Valore seselzionato: UNO"); break;
            case 2: System.out.println("Valore seselzionato: DUE"); break;
            case 3: System.out.println("Valore seselzionato: TRE"); break;
            case 4: System.out.println("Valore seselzionato: QUATTRO"); break;
            case 5: System.out.println("Valore seselzionato: CINQUE"); break;
            default: System.out.println("Valore errato!!");
        }

        // FOR
        // Il FOR ripete un blocco di istruzioni fin quando una condizione è vera.
        // for(inizializzazione; condizione; incremento) { blocco di istruzioni }

        for(int j=0; j<0; j++) {
            if(j % 2 == 0) {continue;}
            if(j == 6) {break;}
            System.out.println(j);
        }

        // WHILE
        // Verifica una condizione e ripete un blocco di istruzioni finché quella
        // condizione risulta vera.
        // while(condizione) { blocco di istruzioni }
        int y = 0;
        while (y<=10) {
            if(y % 2 == 0) {y++; continue;}
            if(y == 7) {break;}
            System.out.println(y);
            y++;
        }

        while(true) {
            System.out.print("Scegli un numero da 1-5 oppure 0 per terminare: ");
            int scelta = Integer.parseInt(sc.nextLine());
            if(scelta == 0) {
                System.out.println("Fine esecuzione ciclo while");
                break;
            } else if(scelta > 0 && scelta <= 5) {
                System.out.println("Il valore inserito è: " + scelta);
            } else {
                System.out.println("Il valore " + scelta + " inserito è errato!!");
            }
        }

        // DO-WHILE
        // È una struttura iterativa simile al `while`, ma, a differenza del `while`,
        // dove la condizione viene inserita prima del blocco di istruzioni,
        // nel `do while` la condizione la inserisco dopo il blocco di istruzioni.
        // do { blocco di istruzioni } while (condizione)

        int contador = 0;
        do {
            System.out.println("Il valore è: " +  contador);
            contador++;
        } while (contador <= 10);


        String nome;
        do {
            System.out.print("Inserisci il tuo nome: ");
            nome = sc.nextLine();
        } while (!nome.equals("Mario"));

        // FOR
        // Il `for each` in Java mi serve per iterare un array.
        // for(tipo variabile : array) { blocco di istruzioni }

        int[] arrnum = {5,9,3,6,7,8,1,2};

        System.out.println(Arrays.toString(arrnum));

        for(int j=0; j<arrnum.length; j++) {
            int ele =  arrnum[j];
            System.out.println(ele);
        }

        System.out.println("---------------------");

        int j=0;
        while (j<arrnum.length) {
            System.out.println(arrnum[j]);
            j++;
        }

        System.out.println("---------------------");

        for (int ele : arrnum) {
            System.out.println(ele);
        }

        // Oggetto LocalDate
        // `LocalDate` è una classe che mi permette di gestire le date in Java.

        LocalDate oggi = LocalDate.now();
        LocalDate data = LocalDate.of(2026,11, 5);
        System.out.println(oggi);
        System.out.println(data);
        System.out.println(oggi.getYear());
        System.out.println(oggi.getMonth());
        System.out.println(oggi.getMonthValue());
        System.out.println(oggi.getDayOfMonth());
        System.out.println(oggi.getDayOfYear());
        System.out.println(oggi.getDayOfWeek());
        System.out.println(oggi.plusDays(7));
        System.out.println(oggi.minusDays(7));
        System.out.println(oggi.plusMonths(7));
        System.out.println(oggi.minusMonths(7));
        System.out.println(oggi.plusYears(1));
        System.out.println(oggi.minusYears(1));


        System.out.println("------------- Soluzione Esercizi -----------------");

        Libro l1 = new Libro("Book1", "Mario Rossi", 136 );
        Libro l2 = new Libro("Book2", "Giuseppe Verdi", 252 );
        Libro l3 = new Libro("Book3", "Francesca Neri");

        l1.printInfo();
        l2.printInfo();
        l3.printInfo();

        l1.presta();

        System.out.println(l1.getInfo());
        System.out.println(l2.getInfo());

        l1.restituisci();

        l1.getInfo();
        l2.getInfo();

        Calc c1 = new Calc();

        c1.somma(2, 3); // "int | int"
        c1.somma(2.5, 3.5); // "double | double"
        c1.somma(1, 2, 3); // "int | int | int"
        c1.somma(2, 3.5); // "double | double"
        c1.stampa("x", 1); // "String | int"
        c1.stampa(1, "x"); // "int | String"

        int[] voti = {7, 8, 6, 9, 10};
        System.out.println("Array voti, valori n: " + voti.length);
        System.out.println("Primo valore: " + voti[0]);
        System.out.println("Ultimo valore: " + voti[voti.length-1]);
        System.out.println("Media: " + (double) (voti[0] + voti[1] + voti[2] + voti[3]+ voti[4])/voti.length);

        System.out.println(Arrays.toString(new String[3]));
        System.out.println(Arrays.toString(new int[3]));

        // System.out.println("Indice errato: " + voti[5]);

        Libro[] scaffale = new Libro[2];
        scaffale[0] = l1;
        scaffale[1] = l2;

        scaffale[1].presta();
        System.out.println(scaffale[1].getInfo());
        scaffale[1].restituisci();
        System.out.println(scaffale[1].getInfo());

        System.out.println("La lunghezza del titolo del primo libro è: " + scaffale[0].titolo.length());


    }
}
