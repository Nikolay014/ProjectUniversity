package decorator;

import model.Student;
import tasks.ExamTask;

public class TelepathyPower extends SuperPowerDecorator {
    public TelepathyPower(Student student) {
        super(student);
    }

    @Override
    public String solveTask(ExamTask task) {
        return student.solveTask(task)
                + "\n" + getName() + " използва телепатия и усеща какво очаква преподавателят.";
    }
}