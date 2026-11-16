package leetcode.common;

/** 本地题解共用的单链表节点，保留节点身份，便于相交链表和环形链表题使用。 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** 用数组或可变参数创建链表；空输入返回 null。 */
    public static ListNode fromArray(int... values) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        if (values != null) {
            for (int value : values) {
                tail.next = new ListNode(value);
                tail = tail.next;
            }
        }
        return dummy.next;
    }

    /** 将无环链表转为数组；空链表返回空数组，有环时抛出异常。 */
    public static int[] toArray(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                throw new IllegalArgumentException("Cannot convert a cyclic list to an array");
            }
        }
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        int[] values = new int[length];
        int index = 0;
        for (ListNode node = head; node != null; node = node.next) {
            values[index++] = node.val;
        }
        return values;
    }
}
