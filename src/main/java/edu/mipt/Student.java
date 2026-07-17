package edu.mipt;

import java.util.*;

/**
 * Student info.
 */
public class Student<T> {
    private String name;
    private List<T> grades;
    private final Condition<T> condition;
    private final History history;

    /**
     * Constructs a Student object.
     * @param name Student's name.
     * @param grades Student's grades.
     * @param condition Condition to check grades for correctness.
     */
    public Student(String name, List<T> grades, Condition<T> condition) {
        this.name = name;
        this.condition = condition;
        this.history = new History();

        for (T grade: grades) {
            checkGrade(grade);
        }

        this.grades = new ArrayList<>(grades);
    }

    public Student(String name) {
        this(name, List.of(), grade -> true);
    }

    public Student(String name, List<T> grades) {
        this(name, grades, grade -> true);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        String oldName = this.name;
        this.name = name;

        history.add(()->this.name = oldName);
    }

    public void addGrade(T grade) {
        checkGrade(grade);
        grades.add(grade);

        int index = grades.size() - 1;
        history.add(()->grades.remove(index));
    }

    public void removeGrade(T grade) {
        int index = grades.indexOf(grade);
        if (index < 0) {
            return;
        }

        grades.remove(index);

        history.add(()->grades.add(index, grade));
    }

    public List<T> getGrades() {
        return new ArrayList<>(grades);
    }

    public void setGrades(List<T> grades) {
        for (T grade: grades) {
            checkGrade(grade);
        }

        this.grades = new ArrayList<>(grades);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student<?> student = (Student<?>) o;
        return Objects.equals(name, student.name) && Objects.equals(grades, student.grades);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, grades);
    }

    @Override
    public String toString() {
        return name + ": " + grades;
    }

    private void checkGrade(T grade) {
        if (!condition.isCorrect(grade)) {
            throw new IllegalArgumentException("Grade " + grade + " is incorrect");
        }
    }

    public void undo() {
        history.undo();
    }
}
