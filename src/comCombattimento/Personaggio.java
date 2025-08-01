package comCombattimento;

import java.util.ArrayList;
import java.util.List;

public abstract class Personaggio {
    protected String nome;
    protected int eta;
    protected int livelloForza;
    protected int livelloVita;
    protected int stamina = 100;
    protected List<Potere> listaPoteri;

    public Personaggio(String nome, int eta, int livelloForza, int livelloVita) {
        this.nome = nome;
        this.eta = eta;
        this.livelloForza = livelloForza;
        this.livelloVita = livelloVita;
        this.listaPoteri = new ArrayList<>();
    }

    public void aumentaLivelloVita(int valore) {
        livelloVita += valore;
    }

    public void diminuisciLivelloVita(int valore) {
        livelloVita = Math.max(0, livelloVita - valore);
    }

    public void aumentaLivelloForza(int valore) {
        livelloForza += valore;
    }

    public void diminuisciLivelloForza(int valore) {
        livelloForza = Math.max(0, livelloForza - valore);
    }

    public void attacca(Personaggio bersaglio, Potere tipoAttacco) {
        System.out.println(nome + " attacca " + bersaglio.nome + " con " + tipoAttacco.getNome());
        bersaglio.diminuisciLivelloVita(tipoAttacco.getDanno());
    }

    public String getNome() {
        return nome;
    }

    public int getVita() {
        return livelloVita;
    }

    public int getStamina() {
        return stamina;
    }

    public void riduciStamina(int valore) {
        stamina = Math.max(0, stamina - valore);
    }

    public List<Potere> getListaPoteri() {
        return listaPoteri;
    }
}




//package comCombattimento;
//
//import java.util.ArrayList;
//import java.util.List;
//
//abstract class Personaggio {
//    protected String nome;
//    protected int eta;
//    protected int livelloForza;
//    protected int livelloVita;
//    protected List<Potere> listaPoteri;
//
//    public Personaggio(String nome, int eta, int livelloForza, int livelloVita) {
//        this.nome = nome;
//        this.eta = eta;
//        this.livelloForza = livelloForza;
//        this.livelloVita = livelloVita;
//        this.listaPoteri = new ArrayList<>();
//    }
//
//    public void aumentaLivelloVita(int valore) {
//        livelloVita += valore;
//    }
//
//    public void diminuisciLivelloVita(int valore) {
//        livelloVita = Math.max(0, livelloVita - valore);
//    }
//
//    public void aumentaLivelloForza(int valore) {
//        livelloForza += valore;
//    }
//
//    public void diminuisciLivelloForza(int valore) {
//        livelloForza = Math.max(0, livelloForza - valore);
//    }
//
//    public void attacca(Personaggio bersaglio, Potere tipoAttacco) {
//        System.out.println(nome + " attacca " + bersaglio.nome + " con " + tipoAttacco.getNome());
//        bersaglio.diminuisciLivelloVita(tipoAttacco.getDanno());
//    }
//}
//
//
