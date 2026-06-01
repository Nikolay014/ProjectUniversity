package university;

import factory.ExamTaskFactory;
import model.Student;
import tasks.ExamTask;

import java.util.List;

public class University {
    private static final University INSTANCE = new University();

    private final ExamTaskFactory examTaskFactory;

    private University() {
        examTaskFactory = new ExamTaskFactory();
    }

    public static University getInstance() {
        return INSTANCE;
    }

    public void conductExam(List<Student> students) {
        System.out.println("Университетът отваря специалната система за контролното.");

        for (Student student : students) {
            System.out.println();
            System.out.println("Пристига студент: " + student.getName() + " - " + student.getType().getDisplayName());

            student.arrive();

            ExamTask task = examTaskFactory.createTask(student.getType());

            System.out.println("Системата разпознава типа студент и създава подходяща задача.");
            System.out.println(student.solveTask(task));
        }

        System.out.println();
        System.out.println("Контролното приключи успешно.");
    }
}