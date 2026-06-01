package strategy;

public class TeleportationStrategy implements ArrivalStrategy {
    @Override
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига в университета чрез телепортация.");
    }
}