# Home work for linked list part 2

### (1) leetcode 2130. Maximum Twin Sum of a Linked List

### (2) swap nodes - tried but not solve

### (3) odd even linked list gfg+leetcode

### (4) ReOrder List gfg practice

### (5) merge k sorted linked Lists

```java
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        ArrayList<Integer> values = new ArrayList<>();

        // 1. Saari linked lists ki values ko ArrayList me daal lo
        for (ListNode head : lists) {
            ListNode current = head;
            while (current != null) {
                values.add(current.val);
                current = current.next;
            }
        }

        // 2. Values ko sort karlo
        Collections.sort(values);

        // Agar koi values nahi miliin toh null return karo
        if (values.isEmpty()) {
            return null;
        }

        // 3. Sorted values se nayi linked list bana lo
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int val : values) {
            current.next = new ListNode(val);
            current = current.next;
        }

        return dummy.next;
    }
}


```

## (6)reverse sublist of linked list gfg practice

### method 1 basic approach

```java
public static Node reverseBetween(int a, int b, Node head){
        ArrayList<Node> arr = new ArrayList<>();
        Node temp = head;
        while (temp!=null) {
            arr.add(temp);
            temp = temp.next;
        }
        int i=0, j = b-1;
        while(i<j){
            Node t1 = arr.get(i);
            Node t2 = arr.get(j);
            arr.set(i,t2);
            arr.set(j,t1);
            i++;
            j--;
        }

        for(i=0; i<arr.size(); i++){
            arr.get(i).next = (i==arr.size()-1) ? null : arr.get(i+1);
        }

        return arr.get(0);
    }
}

```

### method-2

break the linked list in to 3 parts maintain the

```java
Node dummy , tail1 , head2,tail2, head3
```

```java
public static Node reverseBetween(int a, int b, Node head){
        Node dummy = new Node(-1);
        Node temp = dummy;
        dummy.next = head;
        for(int i=1; i<=l-1; i++){
            temp = temp.next;
        }

        Node tial1 = temp;
        Node head2 = tial1.next;

        for(int i=1; i<=r-l+1; i++){
            temp = temp.next;
        }

        Node tail2 = temp;
        Node head3 = temp.next;

        tail2.next= null;
        tial1.next= null;

        tail2 =  reverse(head2);

        tial1.next = tail2;
        head2.next = head3;
        return dummy.next;
    }

    public static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        Node next = null;

        while (curr!=null) {
            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
        }

        return prev;
    }
}
```

## (7) add number liked lists gfg practice

## (8) gfg patition list

## (9) partition list leetcode

## (10) maximum twin sum of linked list

# Circular Linked List

```
10 -> 20 -> 30 -> 40 -> 50  =>  50.next = 10
```

## (11) circular ll traversal gfg practice

```java
public static void printLL(Node head) {
        Node temp = head.next;
        System.out.println(temp.data);
        while(temp != head){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
```

## (12) convert singly linked list into circular linked list Homework

## (13) split a linked list into two halves gfg pracitce HW gfg practice

```steps
study pair<Node,Node> ans = new Pair<>() study on google and study
i) convert into singly linked list
ii) while(temp.next != head); then temp.next = nullS
iii) left middle

return new Pair<>(h,b)

for left middle => fast.next.next == null

```

## (14) Deletion and Reverse in Circular linked list gfg practice

```java
class Solution{
    void reverseList(Node head){
        Node prev = null;
        Node curr = head;
        Node next = null;
        while(curr != null){
            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
        }
    }
    Node reverse(Node head){
        Node tail = head;
        while(tail.next != head){
            tail = tail.next;
        }

        tail.next = null;
        reverseList(head);
        head.next = tail;
        return tail;
    }

    Node  deleteNode(Node head, int key){
        Node tail = head;
        while(tail.next != head){
            tail = tail.next;
        }
        tail.next = null;

        if(head.data == key){
            head = head.next;
            tail.next = head;
            return head;
        }

        Node temp = head;
        node temp2 = head.next;
        while(temp2!=null){
            if(temp2.data == key){
                temp.next = temp2.next;
                break;
            }
            temp = temp.next;
            temp2 = temp2.next;
        }
        tail.next = head;
        return head;
    }
}
```

# Doubly Linked List \*\*

```java
class DLL{
    Node head;
    Node tail;
    int size;
    adddAtHead();
    addAtTail();
    deleteAtHead();
    deleteAtTail();
    display();
    displayReverse();
    insert();
    delete();

}
```

class DLL

## (15) reverse a doubly linked list gfg practice

```java
class Solution{

}
```

## (16) Rotate doubly linked list homework gfg practice

## (17) remove duplicates from a sorted doubly linked list gfg practice

## (18) Flatten a multievel doubly linked list leetcode 430 -> recursion not understand

## (19) 2058. Find the Minimum and Maximum Number of Nodes Between Critical Points -> not understand

## (20) 138. Copy List with Random Pointer leetcode
