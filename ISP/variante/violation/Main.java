interface Imprimante { void imprimer();
    void scanner();
    }
class ImprimanteSimple implements Imprimante {
    public void imprimer(){System.out.println("Impression");} public void scanner(){throw new UnsupportedOperationException("Pas de scanner");} }
class Multifonction implements Imprimante {
    public void imprimer(){System.out.println("Impression");} public void scanner(){System.out.println("Numérisation");} }

public class Main {
    public static void main(String[] args) {
        Imprimante i=new ImprimanteSimple();
        i.imprimer();
        try{i.scanner();}catch(UnsupportedOperationException e){System.out.println(e.getMessage());} Imprimante m=new Multifonction();
        m.imprimer();
        m.scanner();
    }
}
