package comCombattimento;

public class Potere {
    private String nome;
    private String descrizione;
    private int danno;

    public Potere(String nome, String descrizione, int danno) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.danno = danno;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public int getDanno() {
        return danno;
    }

    @Override
    public String toString() {
        return nome + " (" + descrizione + ", Danno: " + danno + ")";
    }
}




//package comCombattimento;
//
//class Potere {
//    private String nome;
//    private String descrizione;
//    private int danno;
//
//    public Potere(String nome, String descrizione, int danno) {
//        this.nome = nome;
//        this.descrizione = descrizione;
//        this.danno = danno;
//    }
//
//    public String getNome() {
//        return nome;
//    }
//
//    public String getDescrizione() {
//        return descrizione;
//    }
//
//    public int getDanno() {
//        return danno;
//    }
//}
