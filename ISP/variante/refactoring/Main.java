interface Imprimable { void imprimer();
    }
interface Scannable { void scanner();
    }
class ImprimanteSimple implements Imprimable {
    public void imprimer(){System.out.println("Impression");} }
class Multifonction implements Imprimable,Scannable {
    public void imprimer(){System.out.println("Impression");} public void scanner(){System.out.println("Numérisation");} }

public class Main {
    public static void main(String[] args) {
        Imprimable i=new ImprimanteSimple();
        i.imprimer();
        Multifonction m=new Multifonction();
        m.imprimer();
        m.scanner();
    }
}
