package comCombattimento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Poteri
        Potere attaccoFrontale = new Potere("Pisellata Frontale", "Colpo dritto in faccia", 3000);
        Potere calcioRotante = new Potere("Cagata Silurante", "Te buca", 4500);
        Potere fuocoDistruttivo = new Potere("Pisciata Acida", "Arde tutto", 5000);
        Potere ghiaccioFondente = new Potere("Scorreggia Atomica", "Altro che camera a gas", 1750);

        // Personaggi
        Guerriero g = new Guerriero("Turbato Thomas", 35, 35000, 25000);
        Mago m = new Mago("Nando Bocchi", 250, 20000, 30000);

        g.potereA(attaccoFrontale);
        g.potereB(calcioRotante);
        m.potereA(fuocoDistruttivo);
        m.potereB(ghiaccioFondente);

        Personaggio giocatore = null;
        Personaggio nemico = null;

        System.out.println("Scegli il tuo personaggio potentissimo: ");
        System.out.println("1. Guerriero (" + g.getNome() + ")");
        System.out.println("2. Mago (" + m.getNome() + ")");
        int scelta = scanner.nextInt();
        if (scelta == 1) {
            giocatore = g;
            nemico = m;
        } else {
            giocatore = m;
            nemico = g;
        }

        System.out.println("Hai scelto il mitico: " + giocatore.getNome() + "\n");

        // Battaglia
        boolean combattimento = true;
        while (combattimento) {
            // Turno del giocatore
            System.out.println("\n--- Turno di " + giocatore.getNome() + " ---");
            System.out.println("1. Attacca");
            System.out.println("2. Salta");
            System.out.println("3. Scappa");
            System.out.print("Scegli azione: ");
            int azione = scanner.nextInt();

            switch (azione) {
                case 1 -> {
                    System.out.println("CON COSA ATTACCHI:");
                    for (int i = 0; i < giocatore.getListaPoteri().size(); i++) {
                        System.out.println((i + 1) + ". " + giocatore.getListaPoteri().get(i));
                    }
                    int att = scanner.nextInt();
                    if (att > 0 && att <= giocatore.getListaPoteri().size()) {
                        giocatore.attacca(nemico, giocatore.getListaPoteri().get(att - 1));
                    }
                }
                case 2 -> ((Azioni) giocatore).salta(100);
                case 3 -> ((Azioni) giocatore).corri(2);
                default -> System.out.println("Che minghie fai OOOOO.");
            }

            if (nemico.getVita() <= 0) {
                System.out.println(nemico.getNome() + " HAI DEVASTATO CON SUCCESSO IL TUO PERSONAGGIO!");
                break;
            }

            // Turno nemico (bot semplice)
            System.out.println("\n--- Turno di " + nemico.getNome() + " ---");
            Potere potereBot = nemico.getListaPoteri().get(0); // semplice AI
            nemico.attacca(giocatore, potereBot);

            if (giocatore.getVita() <= 0) {
                System.out.println(giocatore.getNome() + " TE SI FATTO BATTE, BRAVO BAMBACIONE!");
                break;
            }

            // Stato attuale
            System.out.println("\n[STATO ATTUALE]");
            System.out.println(giocatore.getNome() + " - Vita: " + giocatore.getVita() + " | Durevolezza: " + giocatore.getStamina());
            System.out.println(nemico.getNome() + " - Vita: " + nemico.getVita() + " | Durevolezza: " + nemico.getStamina());
        }

        scanner.close();
    }
}




//package comCombattimento;
//
//public class Main {
//    public static void main(String[] args) {
//        // Creazione poteri
//        Potere attaccoFrontale = new Potere("Attacco Frontale", "Colpo diretto con forza", 3000);
//        Potere calcioRotante = new Potere("Calcio Rotante", "Colpo acrobatico", 4500);
//        Potere fuocoDistruttivo = new Potere("Fuoco Distruttivo", "Fiamme magiche", 5000);
//        Potere ghiaccioFondente = new Potere("Ghiaccio Fondente", "Gelo che congela", 1750);
//
//        // Creazione personaggi
//        Guerriero g = new Guerriero("Turbato Thomas", 35, 35000, 2000000);
//        Mago m = new Mago("Nando Bocchi", 250, 20000, 3000000);
//
//        // Aggiunta poteri
//        g.potereA(attaccoFrontale);
//        g.potereB(calcioRotante);
//
//        m.potereA(fuocoDistruttivo);
//        m.potereB(ghiaccioFondente);
//
//        // Azioni
//        g.corri(4);
//        m.salta(150);
//
//        // Combattimento
//        g.attacca(m, attaccoFrontale);
//        m.attacca(g, fuocoDistruttivo);
//
//        // Stato finale
//        System.out.println("\n-- Stato Finale --");
//        System.out.println(g.nome + " - Vita: " + g.livelloVita);
//        System.out.println(m.nome + " - Vita: " + m.livelloVita);
//    }
//}
