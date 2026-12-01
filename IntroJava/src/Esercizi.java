public class Esercizi {
//    Livello 1 – Variabili, tipi primitivi e costanti
//    Obiettivo: dichiarare, inizializzare e stampare variabili di ogni tipo primitivo.
//            1.  Un valore per ogni tipo: dichiarare e inizializzare una variabile per ciascun tipo primitivo (boolean, char, byte, short, int, long, float, double) e stamparle con un'etichetta, ad esempio "int: " + i.
//            2.  Dichiarazione e inizializzazione separate: dichiarare int a;, assegnarle il valore 7 in un'istruzione successiva e stamparla.
//            3.  Dichiarazioni multiple: dichiarare int p, q, r;, assegnare a ciascuna un valore e stampare la loro somma.
//            4.  Costante: dichiarare final double IVA = 22.0;, stamparla, poi tentare di riassegnarle un valore e leggere il messaggio d'errore del compilatore.
//            5.  Scheda anagrafica: dichiarare String nome, int eta, double altezza, char iniziale, boolean maggiorenne e stamparli in una sola riga con la concatenazione +.
//            6.  Commenti: nel programma dell'esercizio 5 inserire un commento a riga singola, uno multi riga e uno in notazione JavaDoc.
//            7.  Domanda di comprensione: perché float f = 25.5; non compila? Correggere l'istruzione in due modi diversi (suggerimento: tipo predefinito dei letterali decimali).

//    Livello 2 – Cast e parse
//    Obiettivo: distinguere conversioni implicite, esplicite e conversioni da String.
//              1.  Cast implicito: assegnare uno short a un int e stampare il risultato; spiegare perché non serve alcun operatore di cast.
//              2.  Troncamento: dato double d = 9.99;, ottenere int i = (int) d; e stampare i. Ripetere con -9.99. Il cast arrotonda o tronca?
//              3.  Overflow: dato long l = 3000000000L;, eseguire int i = (int) l; e stampare i. Prevedere il valore prima di eseguire e spiegare il risultato.
//              4.  Conversione non ammessa: scrivere int n = true; (oppure int n = b; con boolean b), osservare l'errore e commentare l'istruzione.
//              5.  Parse da String: date le stringhe "42", "3.14" e "9000000000", convertirle con Integer.parseInt, Double.parseDouble e Long.parseLong (scegliendo il metodo corretto per ciascuna) e stampare la loro somma.
//              6.  Parse errato: eseguire Integer.parseInt("3.14") e Integer.parseInt("abc"); leggere il messaggio di NumberFormatException senza gestirlo e dire quale parte del messaggio indica il valore che ha causato l'errore.
//              7.  Estensione (facoltativa): assegnare char c = 'A'; a un int e stampare il valore ottenuto; poi eseguire il cast (char) 66 e stamparlo.

//    Livello 3 – Stringhe
//    Obiettivo: utilizzare i metodi di String visti in aula e combinarli tra loro.
//            1.  Lunghezza e trim: data String s = "  Java  ";, stampare length() prima e dopo trim() e verificare con isEmpty() se la stringa è vuota.
//            2.  Maiuscolo e minuscolo: stampare "Programmazione" interamente in maiuscolo e in minuscolo.
//            3.  Primo e ultimo carattere: con charAt stampare il primo e l'ultimo carattere di "Programmazione" (suggerimento: l'ultimo indice vale length() - 1).
//            4.  Ricerca: con indexOf stampare la posizione della prima 'g' in "Programmazione" e quella della sottostringa "xyz"; commentare il valore restituito quando il testo non è presente.
//            5.  Sostituzione: sostituire tutte le 'a' di "Banana" con '*' e stampare il risultato; verificare poi che la stringa originale non è stata modificata.
//            6.  Ripetizione: stampare una linea di 20 trattini con repeat, poi il titolo "MENU", poi di nuovo la linea.
//            7.  Equals: nel programma di esempio, st.equals("Sono una stringa!!!") restituisce false. Individuarne il motivo e modificare l'istruzione in modo che restituisca true, senza cambiare la stringa di confronto.
//            8.  Sfida: data String codice = "  ab-123  ";, ottenere "AB-123" combinando i metodi necessari in un'unica istruzione, e stampare la lunghezza del risultato.

//    Livello 4 – Operatori, resto e incrementi
//    Obiettivo: padroneggiare divisione intera, modulo, operatori di assegnamento e incremento.
//            1.  Le quattro operazioni: con int a = 17; e int b = 5; stampare somma, differenza, prodotto, quoziente intero e resto.
//            2.  Divisione intera o decimale: prevedere a mano l'output di 7 / 2, 7.0 / 2, (double) 7 / 2 e (double) (7 / 2); poi eseguire e confrontare.
//            3.  Pari o dispari: stampare il valore di n % 2 per n = 10 e per n = 7 e dedurne la regola.
//            4.  Conversione di secondi: dato int tot = 3725;, calcolare e stampare ore, minuti e secondi residui nel formato 1 h 2 min 5 s, usando solo / e %.
//            5.  Assegnamento composto: partendo da int n = 20;, applicare in sequenza += 5, -= 3, *= 2, /= 4, %= 5, stampando n dopo ogni passaggio.
//            6.  Pre e post incremento: dato int a = 5;, eseguire int b = a++; e poi int c = ++a;; prevedere e verificare i valori finali di a, b e c.
//            7.  Previsione difficile: dato int i = 5;, quale valore assume j in int j = i++ + ++i; e quale valore ha i al termine? Motivare passo per passo.
//            8.  Scambio: date int a = 3; e int b = 8;, scambiarne i valori usando una variabile temporanea e stampare il risultato.

//    Livello 5 – Esercizi di sintesi e Bonus Scanner
//    Obiettivo: combinare tipi, cast, parse, stringhe e operatori in problemi completi; individuare e correggere errori.
//            1.  Prezzo con IVA: dichiarare la costante final double IVA = 22.0; e double prezzo = 80.0;; calcolare e stampare il totale con IVA inclusa.
//            2.  Media dei voti: dati int v1 = 8, v2 = 7, v3 = 10;, calcolare la media in due modi: prima con sola divisione tra interi, poi con il cast corretto a double. Spiegare la differenza.
//            3.  Celsius in Fahrenheit: con int celsius = 37; applicare F = C * 9 / 5 + 32 usando solo interi e poi usando double. Quale risultato è corretto e perché?
//            4.  Numeri in formato testo: date String a = "  120  "; e String b = "  35  ";, ottenere e stampare 120 + 35 = 155 combinando trim, Integer.parseInt e concatenazione.
//            5.  Resto del cambio: dato un importo int importo = 87;, calcolare quante banconote o monete da 50, 20, 10, 5, 2 e 1 euro servono, usando / e % in cascata.
//            6.  Cifre di un numero: dato int n = 4729;, stampare migliaia, centinaia, decine e unità, poi la somma delle cifre.
//            7.  Debug: il seguente programma contiene 6 errori (di sintassi, di tipo o di logica). Individuarli, correggerli e spiegare ciascun errore.
//    public class Main {
//        public static void main(String[] args) {
//            int eta = "25";
//            float prezzo = 19.99;
//            final int SCONTO = 10;
//            SCONTO = 15;
//            String nome = 'Mario';
//            int totale = prezzo * 2;
//            System.out.println("Totale: " + totale)
//        }
//    }
//    Bonus – Scanner (dopo aver mostrato nextInt, nextDouble, nextLine)
//            • B1 – Saluto: chiedere il nome all'utente con nextLine() e stampare Ciao, <nome>!.
//            • B2 – Calcolatrice: leggere due interi e stampare somma, differenza, prodotto, quoziente intero e resto.
//            • B3 – Area del cerchio: leggere il raggio come double e stampare l'area usando una costante final double PI = 3.14;.
//            • B4 – Secondi in ore, minuti, secondi: riprendere l'esercizio 4.4 leggendo il totale da tastiera.
//            • B5 – Anagrafica: leggere nome (nextLine) ed età (nextInt) e stampare una frase completa; osservare che cosa accade invertendo l'ordine delle due letture.
//

    // Lezione 2

//    Prima classe (base): creare la classe Libro con gli attributi String titolo, String autore, int pagine,
//                          un costruttore con tre parametri (usando this) e il metodo void printInfo()
//                          che stampa i tre valori separati da " | ".
//                          Nel main creare due istanze e chiamare printInfo() su entrambe.


//
//    Stato e metodi con ritorno (intermedio): aggiungere a Libro l'attributo boolean inPrestito = false,
//                          i metodi presta() e restituisci() che ne modificano il valore e String getInfo()
//                          che restituisce la descrizione del libro, incluso lo stato.
//                          Nel main prestare un libro e stampare getInfo() di entrambi, poi restituire il libro e ristampare.
//


//    Costruttori sovraccarichi (intermedio): aggiungere a Libro un secondo costruttore con soli titolo e autore,
//                          che imposta pagine a 100. Creare un libro con ciascun costruttore
//                          e stampare le informazioni di entrambi.
//
//    Overloading e scope (intermedio-avanzato): creare la classe Calc con i metodi somma(int a, int b),
//                          somma(int a, int b, int c) e somma(double a, double b), più stampa(String s, int n)
//                          e stampa(int n, String s), ognuno dei quali stampa i tipi dei propri parametri.
//                          Prevedere a mano, prima di eseguire, quale metodo viene invocato da somma(2, 3),
//                          somma(2.5, 3.5), somma(1, 2, 3), somma(2, 3.5), stampa("x", 1) e stampa(1, "x").
//                          Poi indicare quale riga del seguente metodo non compila e perché:
//                            public void provaScope() {
//                                String locale = "metodo";
//                                {
//                                    String blocco = "blocco";
//                                    System.out.println(locale + " " + blocco);
//                                }
//                                System.out.println(locale);
//                                System.out.println(blocco);
//                            }
//
//    Array (intermedio-avanzato): dato int[] voti = {7, 8, 6, 9, 10}; stampare la lunghezza,
//                          il primo e l'ultimo elemento (senza scrivere i numeri 0 e 4 a mano per l'ultimo)
//                          e la media dei cinque voti come double.
//                          Poi: prevedere l'output di Arrays.toString(new String[3]) e di Arrays.toString(new int[3]);
//                          infine provare ad accedere a voti[5] e leggere il messaggio dell'errore.
//
//    Sintesi – array di oggetti (sfida): creare Libro[] scaffale = new Libro[2];, assegnare le due istanze
//                          dell'esercizio precedente sui libri alle posizioni 0 e 1 e, accedendo solo tramite scaffale[...],
//                          prestare il secondo libro, stamparne le informazioni, restituirlo e stampare
//                          la lunghezza del titolo del primo libro.

    // Lezione 3

//    Blocco 1 – if-else e switch
//            1.  Segno e parità: leggere un intero e stampare se è positivo, negativo o zero; se diverso da zero,
//                  indicare anche se è pari o dispari (if-else annidati). Provare con 8, -3 e 0.
//            2.  Giudizio: leggere un voto da 0 a 30 e stampare Insufficiente (sotto 18), Sufficiente (18-23),
//                  Buono (24-27), Ottimo (28-30); per valori fuori intervallo stampare Voto non valido.
//            3.  Calcolatrice con switch: leggere due numeri double e un operatore come String (+, -, *, /);
//                  ricavare il carattere con charAt(0) e usare uno switch per eseguire l'operazione.
//                  Nel caso / controllare con un if che il divisore non sia zero;
//                  nel default stampare Operatore non valido.
//
//    Blocco 2 – for
//            4.  Tabellina: leggere un numero e stamparne la tabellina da 1 a 10 nel formato 7 x 1 = 7.
//                      Variante: stampare solo le righe con risultato pari, usando continue.
//            5.  Somma e fattoriale: leggere n e calcolare con un for la somma dei numeri da 1 a n e
//                      il fattoriale di n in una variabile long. Provare con n = 20 e con n = 21 e spiegare il risultato.
//            6.  (Facoltativo) Triangolo di asterischi: dato n, stampare un triangolo di altezza n (alla riga i compaiono i asterischi)
//                      prima con due for annidati e poi con repeat.
//            7.  Prevedere l'output: senza eseguire, dire cosa stampa il ciclo seguente e se l'istruzione break viene mai eseguita.
//                      Poi modificare una sola condizione in modo che stampi 1 3 5 e termini per effetto del break.
//                      Infine spiegare perché il ciclo for(int j=0; j<0; j++) del listato di lezione non stampa nulla.
//                for (int j = 0; j < 10; j++) {
//                    if (j % 2 == 0) { continue; }
//                    if (j == 6) { break; }
//                    System.out.println(j);
//                }
//
//    Blocco 3 – while e do-while
//            8.  Indovina il numero: dichiarare la costante final int SEGRETO = 42; e, con un while, chiedere numeri all'utente
//                      finché non indovina; dopo ogni tentativo stampare Troppo alto o Troppo basso;
//                      alla fine stampare il numero di tentativi.
//            9.  Validazione dell'input: con un do-while chiedere un'età ripetendo la domanda finché il valore
//                      non è compreso tra 0 e 120. Poi, con un while e un contatore, chiedere una password (java2026)
//                      concedendo al massimo 3 tentativi, e stampare Accesso consentito oppure Accesso bloccato.
//            10.  Menu a console: con un ciclo while mostrare il menu 1) Saluta  2) Data odierna  3) Data tra 30 giorni  0) Esci.
//                      L'opzione 1 chiede il nome e lo stampa in maiuscolo; la 2 stampa LocalDate.now();
//                      la 3 stampa LocalDate.now().plusDays(30); la 0 termina il programma;
//                      ogni altro valore stampa un messaggio d'errore.
//                      Usare uno switch per le opzioni e prestare attenzione a come terminare il ciclo
//                      (suggerimento: un break dentro lo switch esce dallo switch, non dal ciclo).
//
//    Blocco 4 – Array e stringhe
//            11.  Statistiche: dato int[] voti = {28, 18, 30, 25, 22, 27}; calcolare somma, media (come double),
//                      massimo e minimo, usando un ciclo for-each.
//            12.  Ricerca: dato int[] dati = {5, 9, 3, 5, 7, 5};, leggere un valore e stampare l'indice della prima occorrenza
//                      (-1 se assente) e quante volte compare. Provare con 5, 9 e 4.
//            13.  (Facoltativo) Inversione: stampare dati in ordine inverso con un for decrescente; poi creare un nuovo array
//                      con gli stessi elementi in ordine inverso e stamparlo con Arrays.toString.
//            14.  Stringhe e cicli: leggere una frase e contare le vocali (usare toLowerCase, charAt e un for);
//                      poi leggere una parola e stabilire se è palindroma confrontando charAt(i)
//                      con charAt(length() - 1 - i) solo per la prima metà della parola.
//                      Provare con Corso di Java, anna, radar e java.
//
//    Blocco 5 – Sintesi: classi, array e cicli
//            15.  Classe Studente: creare la classe con gli attributi String nome e int[] voti, un costruttore a due parametri,
//                      il metodo double calcolaMedia() (con for-each) e il metodo String getGiudizio()
//                      che restituisce Insufficiente (media sotto 6), Sufficiente (sotto 7), Buono (sotto 9), Ottimo altrimenti.
//                      Nel main creare un array di tre studenti (Anna: 8, 7, 9; Luca: 5, 6, 5; Sara: 10, 9, 9),
//                      stampare per ciascuno nome, media e giudizio, e individuare lo studente con la media più alta.
//            16.  (Facoltativo, sfida) Voti da tastiera: dichiarare int[] voti = new int[10]; e un contatore.
//                      Con un while, leggere voti da 0 a 10 finché l'utente inserisce -1 oppure l'array è pieno;
//                      ignorare i valori non validi. Alla fine stampare quanti voti sono stati inseriti e la loro media,
//                      calcolata solo sulle posizioni effettivamente riempite.

}
