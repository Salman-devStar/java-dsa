# Stacks

### basics operations of stacks:

```java
import java.util.Stack;

public class StackBasics {
    public static void main(String[] args) {
        // Create an empty Stack for integers
        Stack<Integer> stack = new Stack<>();

        // 1. PUSH: Add items to the top of the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack after pushes: " + stack); // Output: [10, 20, 30]

        // 2. PEEK: Look at the top item without removing it
        System.out.println("Top item (Peek): " + stack.peek()); // Output: 30

        // 3. POP: Remove and return the top item
        int removedItem = stack.pop();
        System.out.println("Popped item: " + removedItem); // Output: 30
        System.out.println("Stack after pop: " + stack);    // Output: [10, 20]

        // 4. IS EMPTY: Check if the stack has any elements
        System.out.println("Is stack empty? " + stack.isEmpty()); // Output: false

        // 5. SIZE: Find out how many items are currently in the stack
        System.out.println("Stack size: " + stack.size()); // Output: 2
    }
}
```

## Question 1: traversal on stack.

1. print element from top to bottom

```java
    while(st.size()>0){
        System.out.print(st.pop()+" ");
    }
    // but stack is empty now.
```

2. print element from bottom to top.

### slide no 1

![alt text](slides/image.png)

### get element at idx

```java
    int idx = 2;
    while (st.size()>idx+1) {
        st2.push(st.pop());
    }
    System.out.println(st.peek());
    while (st2.size()>0) {
        st.push(st2.pop());
    }
```

### slide no 2

![alt text](slides/image-1.png)

### slide 3

![alt text](slides/image-2.png)

### slide 4

![alt text](image.png)

```java
public static void  pushRec(Stack<Integer> st,int n){
    if(st.size()==0) {
        st.push(n);
        return;
    }
    int ele = st.pop();
    pushRec(st, n);
    st.push(ele);
}
```

## Question : reverse the stack recursively

![alt text](image-1.png)

```java
public static void reverse(Stack<Integer> st) {
    if(st.size()==1) return;
    int top = st.pop();
    reverse(st);
    pushAtBottom(st, top);
}

```

## Implementation of stack via linked list

- peak() -> head.val
- pop() -> delete at head
- push() -> add at head
- size() -> size variable maintain during add and delting values![alt text](image-2.png)

# Question on Stack

## (1) Parenthesis Checker

![alt text](image-3.png)

```java
class Solution {
    public boolean isBalanced(String s) {
       Stack<Character> st = new Stack<>();

        for(int i=0;i<s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '('||ch =='['||ch=='{') st.push(ch);
            else{
                if(st.size() == 0) return false;
                char top = st.peek();
                if(sameStyle(top,ch)) st.pop();
                else return false;
            }

        }
        return (st.size() == 0);
    }
    public boolean sameStyle(char a, char b){
        if(a=='(' && b == ')') return true;
        if(a=='[' && b == ']') return true;
        if(a=='{' && b == '}') return true;

        return false;
    }
}

```

## (2) Remove consective Character

homework
![alt text](image-4.png)

## (3) remove all adjacent duplicate in a string leetcode 1047 pointless using stack

## (4) BaseBall Game goog question leetcode 682

![alt text](image-5.png)

```java
class Solution {
    public int calPoints(String[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i <n; i++){
            String s = arr[i];
            if(s.equals("C")) st.pop();
            else if(s.equals("D")) st.push(2*st.peek());
            else if(s.equals("+")){
                int top = st.pop();
                int sTop = st.peek();
                int sum = top+sTop;
                st.push(top);
                st.push(sum);
            }
            else st.push(Integer.parseInt(s));
        }
        int sum = 0;
        while(st.size()>0){
            sum += st.pop();
        }
        return sum;
    }
}
```

## (5) Remove nodes from linked list leetcode 2487

## (9) one more question on linked list

homework

- Reverse
- nodes gayeb
- reverse

## (6) Next greater element gfg practice

![alt text](image-6.png)

### Pseudocode: Next Greater Element

1. Create an array `nge` of size `n`.
2. Set `nge[n-1] = -1`.
3. Create an empty stack `st`.
4. Push the last element `arr[n-1]` into the stack.
5. Traverse the array from right to left, starting at `n-2`.
6. While the stack is not empty and `arr[i] >= st.peek()`, pop the stack.
7. If the stack is empty, set `nge[i] = -1`.
8. Otherwise, set `nge[i] = st.peek()`.
9. Push `arr[i]` into the stack.
10. Convert the `nge` array into an `ArrayList`.
11. Return the `ArrayList`.

```java
class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
       int n = arr.length;
       int[] nge = new int[n];
       nge[n-1] = -1; // last ka koi next greater nahi hai


       Stack<Integer> st = new Stack<>();
       st.push(arr[n-1]);
       for(int i=n-2; i>=0; i--){
           while(st.size() > 0 && arr[i]>=st.peek()) st.pop();
           if(st.size() == 0) nge[i] = -1;
           else nge[i] = st.peek();
           st.push(arr[i]);
       }
       ArrayList<Integer> ans = new ArrayList<>();
       for(int i=0; i<n; i++){
           ans.add(nge[i]);
       }
       return ans;
    }
}
```

## (7) stock span problem

## (8) Celebrity problem

## (10) Home Work

![alt text](image-7.png)

## (11) Next greater element II leetcode 503 homework good question

first array ka max nikal and os index mai -1 put karo

## (12) Number of visible people in a Queue

## (12)
