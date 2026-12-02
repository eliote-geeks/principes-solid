interface Worker { void work();
    void eat();
    }
class HumanWorker implements Worker {
    public void work(){System.out.println("Les humains travaillent");} public void eat(){System.out.println("Les humains mangent");} }
class RobotWorker implements Worker {
    public void work(){System.out.println("Les Robots travaillent sans fatigue");} public void eat(){throw new UnsupportedOperationException("Les Robots ne mangent pas");} }

public class Main {
    public static void main(String[] args) {
        Worker h=new HumanWorker();
        h.work();
        h.eat();
        Worker r=new RobotWorker();
        r.work();
        try{r.eat();}catch(UnsupportedOperationException e){System.out.println(e.getMessage());}
    }
}
