package Lab23;

public class Number2 {
    public static void main(String[] args) {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        queue.show();
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        queue.enQueue(4);
        System.out.println(queue.size());
        queue.show();
        queue.enQueue(5);
        System.out.println(queue.size());
        queue.show();
        queue.deQueue();
        System.out.println(queue.size());
        queue.show();
        queue.clear();
        queue.show();
    }
}
