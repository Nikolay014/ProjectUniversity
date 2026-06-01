package strategy;

public class RunningWithJumpingStrategy implements ArrivalStrategy {
    @Override
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига в университета с тичане и подскачане.");
    }
}