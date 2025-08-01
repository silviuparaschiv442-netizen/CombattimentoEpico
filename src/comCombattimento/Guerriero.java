package comCombattimento;

public class Guerriero extends Personaggio implements Azioni, PoteriSpeciali {

    public Guerriero(String nome, int eta, int forza, int vita) {
        super(nome, eta, forza, vita);
    }

    @Override
    public void salta(int cm) {
        if (stamina >= 45) {
            System.out.println(nome + " salta poderosamente di " + cm + " cm.");
            riduciStamina(45);
        } else {
            System.out.println(nome + " sta stracco per saltare.");
        }
    }

    @Override
    public void corri(int km) {
        if (stamina >= 55) {
            System.out.println(nome + " scappa per " + km + " km.");
            riduciStamina(55);
        } else {
            System.out.println(nome + " sta stracco per correre.");
        }
    }

    @Override
    public void potereA(Potere potere) {
        listaPoteri.add(potere);
        System.out.println(nome + " ha acquisito il potere: " + potere.getNome());
    }

    @Override
    public void potereB(Potere potere) {
        listaPoteri.add(potere);
        System.out.println(nome + " ha acquisito il potere: " + potere.getNome());
    }
}









//package comCombattimento;
//
//class Guerriero extends Personaggio implements Azioni, PoteriSpeciali {
//
//    public Guerriero(String nome, int eta, int forza, int vita) {
//        super(nome, eta, forza, vita);
//    }
//
//    @Override
//    public void salta(int cm) {
//        System.out.println(nome + " salta di " + cm + " cm.");
//    }
//
//    @Override
//    public void corri(int km) {
//        System.out.println(nome + " corre per " + km + " km.");
//    }
//
//    @Override
//    public void potereA(Potere potere) {
//        listaPoteri.add(potere);
//        System.out.println(nome + " ha acquisito il potere: " + potere.getNome());
//    }
//
//    @Override
//    public void potereB(Potere potere) {
//        listaPoteri.add(potere);
//        System.out.println(nome + " ha acquisito il potere: " + potere.getNome());
//    }
//}
//
//class Mago extends Personaggio implements Azioni, PoteriSpeciali {
//
//    public Mago(String nome, int eta, int forza, int vita) {
//        super(nome, eta, forza, vita);
//    }
//
//    @Override
//    public void salta(int cm) {
//        System.out.println(nome + " salta poderosamente di " + cm + " cm.");
//    }
//
//    @Override
//    public void corri(int km) {
//        System.out.println(nome + " si teletrasporta per " + km + " km.");
//    }
//
//    @Override
//    public void potereA(Potere potere) {
//        listaPoteri.add(potere);
//        System.out.println(nome + " ha appreso il potere magico: " + potere.getNome());
//    }
//
//    @Override
//    public void potereB(Potere potere) {
//        listaPoteri.add(potere);
//        System.out.println(nome + " ha appreso il potere magico: " + potere.getNome());
//    }
//}
