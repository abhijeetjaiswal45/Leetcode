import java.util.ArrayDeque;
import java.util.Deque;

class MinStack {
    private Deque<Long> st;
    private long min;

    public MinStack() {
        st = new ArrayDeque<>();
    }

    public void push(int val) {
        long x = val;
        if (st.isEmpty()) {
            st.push(x);
            min = x;
        } else if (x < min) {
            st.push(2L * x - min);
            min = x;
        } else {
            st.push(x);
        }
    }

    public void pop() {
        if (st.isEmpty()) return;
        long top = st.pop();
        if (top < min) {
            min = 2L * min - top;
        }
    }

    public int top() {
        long top = st.peek();
        if (top < min) {
            return (int) min;
        }
        return (int) top;
    }

    public int getMin() {
        return (int) min;
    }
}