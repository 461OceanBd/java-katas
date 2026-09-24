package fr.rmrtechs.kata.queue.implementqueueusingstacks;

import java.util.ArrayDeque;
import java.util.Deque;

class MyQueue {

    private final Deque<Integer> stackIn = new ArrayDeque<>();
    private final Deque<Integer> stackOut = new ArrayDeque<>();

    public MyQueue() {}

    public void push(int x) {
        stackIn.push(x);
    }

    public int pop() {
        if (stackOut.isEmpty()) {
            while (!stackIn.isEmpty()) {
                stackOut.push(stackIn.pop());
            }
        }

        return stackOut.pop();
    }

    public int peek() {
        if (!stackOut.isEmpty()) {
            return stackOut.peek();
        } else {
            while (!stackIn.isEmpty()) {
                stackOut.push(stackIn.pop());
            }
        }
        return stackOut.peek();
    }

    public boolean empty() {
        return stackIn.isEmpty() && stackOut.isEmpty();
    }
}
