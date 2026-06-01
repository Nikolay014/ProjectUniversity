package decorator;

import model.Student;
import tasks.ExamTask;

public class FastWritingPower extends SuperPowerDecorator {
    public FastWritingPower(Student student) {
        super(student);
    }

    @Override
    public String solveTask(ExamTask task) {
        return student.solveTask(task)
                + "\n" + getName() + " използва бързопис и попълва решението с невероятна скорост.";
    }
}