package strategy;

public class SleepingInBusStrategy implements ArrivalStrategy {
    @Override
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига в университета след спане в автобус.");
    }
}