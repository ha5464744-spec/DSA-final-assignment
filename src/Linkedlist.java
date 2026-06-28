import java.util.*;

public class Linkedlist {


    // Node Definition

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }


    // 1.remove duplicate


    // Brute force
    public static ListNode removeDuplicatesBrute(ListNode head) {
        if (head == null) return null;

        HashSet<Integer> set = new HashSet<>();
        ListNode curr = head;
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (curr != null) {
            if (!set.contains(curr.val)) {
                set.add(curr.val);
                tail.next = new ListNode(curr.val);
                tail = tail.next;
            }
            curr = curr.next;
        }
        return dummy.next;
    }

    // Optimal
    public static ListNode removeDuplicatesOptimal(ListNode head) {
        ListNode curr = head;

        while (curr != null && curr.next != null) {
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
        return head;
    }


    // 2.Cycle detection


    //Brute force
    public static boolean hasCycleBrute(ListNode head) {
        HashSet<ListNode> set = new HashSet<>();
        ListNode curr = head;

        while (curr != null) {
            if (set.contains(curr)) return true;
            set.add(curr);
            curr = curr.next;
        }
        return false;
    }

    // optimal
    public static boolean hasCycleOptimal(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) return true;
        }
        return false;
    }
    // 3. merge two list

    // Brute force
    public static ListNode mergeTwoListsBrute(ListNode l1, ListNode l2) {
        ArrayList<Integer> list = new ArrayList<>();

        while (l1 != null) {
            list.add(l1.val);
            l1 = l1.next;
        }
        while (l2 != null) {
            list.add(l2.val);
            l2 = l2.next;
        }

        Collections.sort(list);

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        for (int val : list) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }

        return dummy.next;
    }

    //optimal
    public static ListNode mergeTwoListsOptimal(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }

        if (l1 != null) curr.next = l1;
        if (l2 != null) curr.next = l2;

        return dummy.next;
    }
}