package edu.mipt;

/**
 * Condition to check grades for correctness.
 * @param <T> Type of grade.
 */
public interface Condition<T> {
    boolean isCorrect(T grade);
}
