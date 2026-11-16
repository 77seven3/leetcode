package leetcode.common;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 使用两个栈实现的整数队列，可直接引入使用。
 * push、pop、peek 的均摊时间复杂度为 O(1)，empty 为 O(1)。
 * 对空队列调用 pop 或 peek 时抛出 java.util.NoSuchElementException。
 */
public class MyQueue {
    private final Deque<Integer> inStack = new ArrayDeque<>();
    private final Deque<Integer> outStack = new ArrayDeque<>();

    public void push(int x) {
        inStack.push(x);
    }

    public int pop() {
        moveIfNeeded();
        return outStack.pop();
    }

    public int peek() {
        moveIfNeeded();
        return outStack.element();
    }

    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    public int size() {
        return inStack.size() + outStack.size();
    }

    private void moveIfNeeded() {
        // 仅在输出栈为空时搬运，每个元素最多经过一次搬运。
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }
}
