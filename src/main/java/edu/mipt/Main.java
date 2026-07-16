package edu.mipt;

import java.util.ArrayList;
import java.util.List;

/**
 * Typical application scenarios for the implemented classes.
 */
public class Main {
    public static void main() {
        testCreateStudentByName();
        testCreateStudentByNameAndGrades();
        testStudentNameGetterSetter();
        testStudentGradesGetterSetter();
        testStudentGradeAddRemove();
        testStudentToString();
        testStudentEquals();
        testStudentProtection();
    }

    private static void testCreateStudentByName() {
        Student student = new Student("Alex");
        System.out.println(student);
    }

    private static void testCreateStudentByNameAndGrades() {
        Student student = new Student("Alex", List.of(1, 2, 3, 4, 5));
        System.out.println(student);
    }

    private static void testStudentNameGetterSetter() {
        Student student = new Student("Alex");
        System.out.println(student.getName());
        student.setName("Ivan");
        System.out.println(student.getName());
    }

    private static void testStudentGradesGetterSetter() {
        Student student = new Student("Alex", List.of(1, 2, 3, 4, 5));
        System.out.println(student.getGrades());
        student.setGrades(List.of(5, 3, 1));
        System.out.println(student.getGrades());
    }

    private static void testStudentGradeAddRemove() {
        Student student = new Student("Alex", List.of(1, 2, 3, 4, 5));
        System.out.println(student.getGrades());
        student.addGrade(10);
        System.out.println(student.getGrades());
        student.removeGrade(1);
        System.out.println(student.getGrades());
    }

    private static void testStudentToString() {
        Student student = new Student("Alex");
        student.addGrade(1);
        student.addGrade(5);
        student.addGrade(10);
        System.out.println(student);
    }

    private static void testStudentEquals() {
        Student student1 = new Student("Alex", List.of(1, 2, 3, 4, 5));
        Student student2 = new Student("Alex", List.of(1, 2, 3, 4, 5));
        Student student3 = new Student("Ivan", List.of(1, 5, 10));
        System.out.println(student1.equals(student2));
        System.out.println(student1.equals(student3));
    }

    private static void testStudentProtection() {
        List<Integer> grades = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        Student student = new Student("Alex", grades);
        System.out.println(student);
        System.out.println(grades);
        grades.add(10);
        System.out.println(student);
        System.out.println(grades);
        student.removeGrade(1);
        System.out.println(student);
        System.out.println(grades);
    }
}
