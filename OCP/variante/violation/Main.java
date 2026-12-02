class RemiseCalculator {
 double prixFinal(String type,double prix){
  if(type.equals("standard"))return prix*0.95;
  if(type.equals("premium"))return prix*0.90;
  throw new IllegalArgumentException("Type inconnu");
 }
}

public class Main {
    public static void main(String[] args) {
        RemiseCalculator c=new RemiseCalculator();
        System.out.println(c.prixFinal("standard",10000));
        System.out.println(c.prixFinal("premium",10000));
    }
}
