package decorator;

import model.Student;
import tasks.ExamTask;

public class HyperConcentrationPower extends SuperPowerDecorator {
    public HyperConcentrationPower(Student student) {
        super(student);
    }

    @Override
    public String solveTask(ExamTask task) {
        return student.solveTask(task)
                + "\n" + getName() + " активира свръхконцентрация и игнорира всички разсейвания.";
    }
}
