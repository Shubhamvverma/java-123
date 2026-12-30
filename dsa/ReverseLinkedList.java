// Reverse a Linked List (LeetCode 206)
// Approach: three pointers — prev, curr, next.
// Har step par curr ka next pointer ulta karke prev ki taraf kar do,
// phir teeno pointers ek step aage badha do.
// Time: O(n), Space: O(1)

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class ReverseLinkedList {

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; // aage ka node bacha lo
            curr.next = prev;          // pointer ulta kar do
            prev = curr;               // prev aage badhao
            curr = next;               // curr aage badhao
        }
        return prev; // prev hi naya head hai
    }

    public static void main(String[] args) {
        // 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode reversed = new ReverseLinkedList().reverseList(head);
        while (reversed != null) {
            System.out.print(reversed.val + " ");
            reversed = reversed.next;
        }
        // Output: 5 4 3 2 1
    }
}
