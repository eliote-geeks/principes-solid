class Compte { protected int solde=10000;
    int getSolde(){return solde;} void retirer(int m){if(m<=0||m>solde)throw new IllegalArgumentException();
    solde-=m;} }
class CompteBloque extends Compte { @Override void retirer(int m){throw new UnsupportedOperationException("Retrait interdit");} }

public class Main {
    public static void main(String[] args) {
        Compte c=new CompteBloque();
        try{c.retirer(1000);}catch(UnsupportedOperationException e){System.out.println("Violation : "+e.getMessage());}
    }
}
