interface Remise { double prixFinal(double prix);
    }
class RemiseStandard implements Remise {
    public double prixFinal(double p){return p*0.95;} }
class RemisePremium implements Remise {
    public double prixFinal(double p){return p*0.90;} }
class RemiseEtudiant implements Remise {
    public double prixFinal(double p){return p*0.85;} }
class RemiseCalculator { double prixFinal(Remise r,double p){return r.prixFinal(p);} }

public class Main {
    public static void main(String[] args) {
        RemiseCalculator c=new RemiseCalculator();
        System.out.println(c.prixFinal(new RemiseStandard(),10000));
        System.out.println(c.prixFinal(new RemisePremium(),10000));
        System.out.println(c.prixFinal(new RemiseEtudiant(),10000));
    }
}
