class Facture {
 private final int prix,quantite;
 Facture(int p,int q){prix=p;quantite=q;}
 int total(){return prix*quantite;}
 void imprimer(){System.out.println("Total : "+total());}
 void sauvegarder(){System.out.println("Sauvegarde : "+total());}
}

public class Main {
    public static void main(String[] args) {
        Facture f=new Facture(2500,3);
        f.imprimer();
        f.sauvegarder();
    }
}
