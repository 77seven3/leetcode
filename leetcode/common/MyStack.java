package leetcode.common;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * 使用单个队列实现的整数栈，可直接引入使用。
 * push 的时间复杂度为 O(n)，pop、top、empty 为 O(1)。
 * 对空栈调用 pop 或 top 时抛出 java.util.NoSuchElementException。
 */
public class MyStack {
    private final Queue<Integer> queue = new ArrayDeque<>();

    public void push(int x) {
        // 新元素入队后，把所有旧元素移到队尾，让最新元素留在队头。
        int size = queue.size();
        queue.offer(x);
        for (int i = 0; i < size; i++) {
            queue.offer(queue.remove());
        }
    }

    public int pop() {
        return queue.remove();
    }

    public int top() {
        return queue.element();
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }
}
