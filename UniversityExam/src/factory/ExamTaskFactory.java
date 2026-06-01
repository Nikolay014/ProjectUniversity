package factory;

import model.StudentType;
import tasks.EasyTask;
import tasks.ExamTask;
import tasks.FunnyTask;
import tasks.UnclearTask;

public class ExamTaskFactory {
    public ExamTask createTask(StudentType studentType) {
        switch (studentType) {
            case WUNDERKIND:
                return new FunnyTask();
            case FITNESS_MANIAC:
                return new UnclearTask();
            case LUCKY:
                return new EasyTask();
            default:
                throw new IllegalArgumentException("Непознат тип студент.");
        }
    }
}