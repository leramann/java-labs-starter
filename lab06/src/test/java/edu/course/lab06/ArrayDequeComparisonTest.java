package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayDequeComparisonTest {

    @Test
    void shouldWorkLikeStack() {
        Stack<Integer> ourStack = new Stack<>();
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();

        ourStack.push(10);
        ourStack.push(20);

        arrayDeque.push(10);
        arrayDeque.push(20);

        assertEquals(ourStack.peek(), arrayDeque.peek());

        assertEquals(ourStack.pop(), arrayDeque.pop());
        assertEquals(ourStack.pop(), arrayDeque.pop());

        assertTrue(ourStack.isEmpty());
        assertTrue(arrayDeque.isEmpty());
    }
}