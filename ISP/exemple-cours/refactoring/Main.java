interface Workable { void work();
    }
interface Eatable extends Workable { void eat();
    }
class HumanWorker implements Eatable {
    public void work(){System.out.println("Les humains travaillent");} public void eat(){System.out.println("Les humains mangent");} }
class RobotWorker implements Workable {
    public void work(){System.out.println("Les Robots travaillent sans fatigue");} }

public class Main {
    public static void main(String[] args) {
        HumanWorker h=new HumanWorker();
        h.work();
        h.eat();
        RobotWorker r=new RobotWorker();
        r.work();
    }
}
