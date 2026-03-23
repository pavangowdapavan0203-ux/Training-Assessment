package Day11;
import java.util.Stack;
public class stackdemo {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println("stack:"+st);
        System.out.println("top most element :"+st.peek());
        System.out.println("popped element:"+st.pop());
        System.out.println(st);
        System.out.println("position of :"+st.search(10));
        System.out.println("chech full/empty :"+st.isEmpty());
        System.out.println("size :"+st.size());
    }
}