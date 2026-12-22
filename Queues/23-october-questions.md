## (1) implement stack using Queue

```java
class MyStack {
    Queue<Integer> q = new LinkedList<>();
    public MyStack() {

    }

    public void push(int x) {
        q.add(x);
        int n = q.size();
        for(int i=1; i<=n-1; i++){
            q.add(q.remove());
        }
    }

    public int pop() {
        return q.remove();
    }

    public int top() {
        return q.peek();
    }

    public boolean empty() {
        return (q.size() == 0);
    }
}
```

## (2) interleave the first half with the second gfg practice

```java
class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        // code here
        Stack<Integer> st = new Stack<>();
        int n = q.size();

        for(int i=1; i<=n/2; i++){
            st.push(q.remove());
        }

        while(st.size()>0){
            q.add(st.pop());
        }

        for(int i=1; i<=n/2; i++){
            st.push(q.remove());
        }

        while(st.size()>0){
            q.add(st.pop());
            q.add(q.remove());
        }

        for(int i=1; i<=n; i++){
            st.push(q.remove());
        }

        while(st.size()>0){
            q.add(st.pop());
        }

    }
}

```

## (3) First Negative in Windows of Size K

```java
class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // Queue<Integer> q = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            if(arr[i]<0) q.add(i);
        }
        int n = arr.length;

        for(int i=0; i<n-k+1; i++){
            while(q.size()>0 && q.peek() < i) q.remove();
            if(q.size()>0 && q.peek()<=i+k-1) ans.add(arr[q.peek()]);
            else ans.add(0);
        }

        return ans;
    }
}
```
