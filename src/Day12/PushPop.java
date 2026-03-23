package Day12;
import java.util.Queue;
import java.util.LinkedList;
public class PushPop {
    public void pushPop(int[] pop) {

        class MyStack {
            Queue<Integer> q;

            public MyStack() {
                q = new LinkedList<>();
            }

            public void push(int x) {
                q.offer(x);
                for (int i = 0; i < q.size() - 1; i++) {
                    q.offer(q.poll());
                }
            }

            public int pop() {
                return q.poll();
            }

            public int top() {
                return q.peek();
            }

            public boolean empty() {
                return q.isEmpty();
            }
        }
    }
}

