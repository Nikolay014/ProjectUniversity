import decorator.FastWritingPower;
import decorator.HyperConcentrationPower;
import decorator.TelepathyPower;
import model.BaseStudent;
import model.Student;
import model.StudentType;
import strategy.RunningWithJumpingStrategy;
import strategy.SleepingInBusStrategy;
import strategy.TeleportationStrategy;
import university.University;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student firstStudent = new HyperConcentrationPower(
                new BaseStudent(
                        "Петър",
                        StudentType.WUNDERKIND,
                        new RunningWithJumpingStrategy()
                )
        );

        Student secondStudent = new FastWritingPower(
                new BaseStudent(
                        "Георги",
                        StudentType.FITNESS_MANIAC,
                        new TeleportationStrategy()
                )
        );

        Student thirdStudent = new TelepathyPower(
                new BaseStudent(
                        "Иван",
                        StudentType.LUCKY,
                        new SleepingInBusStrategy()
                )
        );

        Student fourthStudent = new TelepathyPower(
                new FastWritingPower(
                        new BaseStudent(
                                "Мария",
                                StudentType.WUNDERKIND,
                                new TeleportationStrategy()
                        )
                )
        );

        List<Student> students = new ArrayList<>();
        students.add(firstStudent);
        students.add(secondStudent);
        students.add(thirdStudent);
        students.add(fourthStudent);

        University university = University.getInstance();
        university.conductExam(students);
    }
}