package Esercizio2;

public class Main {
    public static void main(String[] args) {

        // f) Nel main creare un array di cinque ticket: Stampante ferma (BASSA), Server down (CRITICA),
        // Email lente (MEDIA), VPN non funziona (ALTA), Password dimenticata (BASSA).
        // Far avanzare di un passo il ticket Server down e di tre passi VPN non funziona,
        // stampando l'esito dell'ultima chiamata.

        Ticket[] tickets = new Ticket[5];
        tickets[0] = new Ticket("Stampante ferma", Priorita.BASSA);
        tickets[1] = new Ticket("Server down", Priorita.CRITICA);
        tickets[2] = new Ticket("Email lente", Priorita.MEDIA);
        tickets[3] = new Ticket("VPN non funziona", Priorita.ALTA);
        tickets[4] = new Ticket("Password dimenticata", Priorita.BASSA);

        Ticket ticket = tickets[1];
        System.out.println(ticket.getTitolo());
        ticket.avanzaStato();

        System.out.println(tickets[3].getTitolo());
        tickets[3].avanzaStato();
        tickets[3].avanzaStato();
        tickets[3].avanzaStato();

        // Con un ciclo for-each contare quanti ticket sono in ciascuno stato e individuare,
        // tra quelli non CHIUSO, il ticket con la priorità più alta
        // (suggerimento: confrontare i valori restituiti da ordinal()).
        // Stampare il suo titolo e il tempo di risposta previsto.

        int statoAPERTO = 0;
        int statoIN_LAVORAZIONE = 0;
        int statoCHIUSO = 0;
        Ticket ticketPiuUrgente = null;

        for (Ticket t : tickets) {
            if(t.getStato().equals(Stato.APERTO)) {
                statoAPERTO++;
            } else if(t.getStato().equals(Stato.IN_LAVORAZIONE)) {
                statoIN_LAVORAZIONE++;
            } else if (t.getStato().equals(Stato.CHIUSO)) {
                statoCHIUSO++;
            }

            // System.out.println(t.getTitolo() + " Stato: " + t.getStato() + " Priorità: " + t.getPriorita() + " Ordinal -> " + t.getPriorita().ordinal());

            if (t.getStato() != Stato.CHIUSO) {
                if(ticketPiuUrgente == null) { ticketPiuUrgente = t; }
                else {
                    if(t.getPriorita().ordinal() > ticketPiuUrgente.getPriorita().ordinal()) {
                        ticketPiuUrgente = t;
                    }
                }
            }
        }

        System.out.println("Gestione Ticket: ");
        System.out.println("Stato Aperto: " +  statoAPERTO + " ticket");
        System.out.println("Stato In lavorazione: " +  statoIN_LAVORAZIONE + " ticket");
        System.out.println("Stato Chiuso: " +  statoCHIUSO + " ticket");
        System.out.println("Ticket piu urgente: " +  ticketPiuUrgente.getTitolo() + " Stato: " + ticketPiuUrgente.getStato() + " Priorità: " + ticketPiuUrgente.getPriorita() + " tempo di risposta previsto: " + ticketPiuUrgente.getTempoRispostaOre() + " ore");

    }
}