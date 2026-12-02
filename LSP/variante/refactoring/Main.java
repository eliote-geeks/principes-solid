interface Compte { int getSolde();
    }
interface CompteRetirable extends Compte { void retirer(int montant);
    }
class CompteCourant implements CompteRetirable { private int solde=10000;
    public int getSolde(){return solde;} public void retirer(int m){if(m<=0||m>solde)throw new IllegalArgumentException();solde-=m;} }
class CompteBloque implements Compte {
    public int getSolde(){return 10000;} }

public class Main {
    public static void main(String[] args) {
        Compte[] comptes={new CompteCourant(),new CompteBloque()};
        for(Compte c:comptes)System.out.println(c.getSolde());
        CompteRetirable c=new CompteCourant();
        c.retirer(1000);
        if(c.getSolde()!=9000)throw new AssertionError();
        System.out.println(c.getSolde());
    }
}
