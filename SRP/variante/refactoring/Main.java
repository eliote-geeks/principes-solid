class Facture {
 private final int prix,quantite;
 Facture(int p,int q){prix=p;quantite=q;}
 int total(){return prix*quantite;}
}
class FacturePrinter { void imprimer(Facture f){System.out.println("Total : "+f.total());} }
class FactureRepository { void sauvegarder(Facture f){System.out.println("Sauvegarde : "+f.total());} }

public class Main {
    public static void main(String[] args) {
        Facture f=new Facture(2500,3);
        new FacturePrinter().imprimer(f);
        new FactureRepository().sauvegarder(f);
    }
}
