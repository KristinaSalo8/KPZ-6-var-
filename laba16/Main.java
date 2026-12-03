import task1.Situation1;
import task2.Situation2;
import task3.Situation3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Ситуація 1: Memento (збереження прогресу): ");
        Situation1.run();
        System.out.println("\nIterator (обхід інвентарю)");
        Situation2.run();
        System.out.println("\nVisitor (операції над ігровими об'єктами)");
        Situation3.run();
    }
}
