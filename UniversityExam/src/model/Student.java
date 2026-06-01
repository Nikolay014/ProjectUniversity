package model;

import tasks.ExamTask;

public interface Student {
    String getName();

    StudentType getType();

    void arrive();

    String solveTask(ExamTask task);
}