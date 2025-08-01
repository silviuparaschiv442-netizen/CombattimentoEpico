package comCombattimento;

public class Mago extends Personaggio implements Azioni, PoteriSpeciali {

    public Mago(String nome, int eta, int forza, int vita) {
        super(nome, eta, forza, vita);
    }

    @Override
    public void salta(int cm) {
        if (stamina >= 45) {
            System.out.println(nome + " salta magicamente di " + cm + " cm.");
            riduciStamina(45);
        } else {
            System.out.println(nome + " è troppo stanco per saltare.");
        }
    }

    @Override
    public void corri(int km) {
        if (stamina >= 55) {
            System.out.println(nome + " si teletrasporta per " + km + " km.");
            riduciStamina(55);
        } else {
            System.out.println(nome + " è troppo stanco per correre.");
        }
    }

    @Override
    public void potereA(Potere potere) {
        listaPoteri.add(potere);
        System.out.println(nome + " ha appreso il potere: " + potere.getNome());
    }

    @Override
    public void potereB(Potere potere) {
        listaPoteri.add(potere);
        System.out.println(nome + " ha appreso il potere: " + potere.getNome());
    }
}
