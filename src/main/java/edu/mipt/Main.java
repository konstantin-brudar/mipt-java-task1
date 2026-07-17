package edu.mipt;

import java.util.ArrayList;
import java.util.List;

/**
 * Typical application scenarios for the implemented classes.
 */
public class Main {
    public static void main() {
        testPart1();
        testPart2();
        testPart3();
    }

    private static void testPart1() {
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
        Student<Integer> student = new Student<>("Alex");
        System.out.println(student);
    }

    private static void testCreateStudentByNameAndGrades() {
        Student<Integer> student = new Student<>("Alex", List.of(1, 2, 3, 4, 5));
        System.out.println(student);
    }

    private static void testStudentNameGetterSetter() {
        Student<Integer> student = new Student<>("Alex");
        System.out.println(student.getName());
        student.setName("Ivan");
        System.out.println(student.getName());
    }

    private static void testStudentGradesGetterSetter() {
        Student<Integer> student = new Student<>("Alex", List.of(1, 2, 3, 4, 5));
        System.out.println(student.getGrades());
        student.setGrades(List.of(5, 3, 1));
        System.out.println(student.getGrades());
    }

    private static void testStudentGradeAddRemove() {
        Student<Integer> student = new Student<>("Alex", List.of(1, 2, 3, 4, 5));
        System.out.println(student.getGrades());
        student.addGrade(10);
        System.out.println(student.getGrades());
        student.removeGrade(1);
        System.out.println(student.getGrades());
    }

    private static void testStudentToString() {
        Student<Integer> student = new Student<>("Alex");
        student.addGrade(1);
        student.addGrade(5);
        student.addGrade(10);
        System.out.println(student);
    }

    private static void testStudentEquals() {
        Student<Integer> student1 = new Student<>("Alex", List.of(1, 2, 3, 4, 5));
        Student<Integer> student2 = new Student<>("Alex", List.of(1, 2, 3, 4, 5));
        Student<Integer> student3 = new Student<>("Ivan", List.of(1, 5, 10));
        System.out.println(student1.equals(student2));
        System.out.println(student1.equals(student3));
    }

    private static void testStudentProtection() {
        List<Integer> grades = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        Student<Integer> student = new Student<>("Alex", grades);
        System.out.println(student);
        System.out.println(grades);
        grades.add(10);
        System.out.println(student);
        System.out.println(grades);
        student.removeGrade(1);
        System.out.println(student);
        System.out.println(grades);
    }

    private static void testPart2() {
        testStudentInteger();
        testStudentString();
        testStudentIntegerCondition();
        testStudentStringCondition();
    }

    private static void testStudentInteger() {
        Student<Integer> student = new Student<>("Alex", List.of(1, 2, 3, 4, 5));
        student.addGrade(10);
        System.out.println(student);
    }

    private static void testStudentString() {
        Student<String> student = new Student<>("Alex", List.of("A", "B", "C", "D"));
        student.addGrade("Good");
        System.out.println(student);
    }

    private static void testStudentIntegerCondition() {
        Condition<Integer> condition = grade -> grade >= 1 && grade <= 10;
        Student<Integer> student = new Student<>("Alex", List.of(1, 2, 3, 4, 5), condition);
        student.addGrade(10);
        System.out.println(student);
        try {
            student.addGrade(100);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testStudentStringCondition() {
        Condition<String> condition = grade -> grade.equals("passed") || grade.equals("failed");
        Student<String> student = new Student<>("Alex", List.of("passed", "failed"), condition);
        student.addGrade("passed");
        System.out.println(student);
        try {
            student.addGrade("not passed");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testPart3() {
        testStudentCommandSetName();
        testStudentCommandAddGrade();
        testStudentCommandRemoveGrade();
        testStudentMultipleUndo();
    }

    private static void testStudentCommandSetName() {
        Student<Integer> student = new Student<>("Alex");
        System.out.println(student);

        student.setName("Ivan");
        student.setName("Petr");
        System.out.println(student);

        student.undo();
        System.out.println(student);

        student.undo();
        System.out.println(student);
    }

    private static void testStudentCommandAddGrade() {
        Student<Integer> student = new Student<>("Alex");

        student.addGrade(1);
        student.addGrade(2);
        student.addGrade(1);
        System.out.println(student);

        student.undo();
        System.out.println(student);

        student.addGrade(3);
        System.out.println(student);
    }

    private static void testStudentCommandRemoveGrade() {
        Student<Integer> student = new Student<>("Alex");

        student.addGrade(1);
        student.addGrade(2);
        student.addGrade(1);
        System.out.println(student);

        student.removeGrade(1);
        System.out.println(student);

        student.undo();
        System.out.println(student);
    }

    private static void testStudentMultipleUndo() {
        Student<Integer> student = new Student<>("Alex");

        student.addGrade(1);
        student.addGrade(2);
        student.addGrade(3);
        student.addGrade(4);
        System.out.println(student);

        student.undo();
        student.undo();
        student.undo();
        System.out.println(student);

        student.undo();
        student.undo();
        student.undo();
        System.out.println(student);
    }
}
