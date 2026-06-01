package decorator;

import model.Student;
import model.StudentType;
import tasks.ExamTask;

public abstract class SuperPowerDecorator implements Student {
    protected final Student student;

    public SuperPowerDecorator(Student student) {
        this.student = student;
    }

    @Override
    public String getName() {
        return student.getName();
    }

    @Override
    public StudentType getType() {
        return student.getType();
    }

    @Override
    public void arrive() {
        student.arrive();
    }

    @Override
    public abstract String solveTask(ExamTask task);
}