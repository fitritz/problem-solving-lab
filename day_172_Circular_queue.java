public class day_172_Circular_queue {

    static class CircularQueue {
        private final int[] data;
        private int front = -1;
        private int rear = -1;

        CircularQueue(int size) {
            data = new int[size];
        }

        boolean enqueue(int value) {
            if ((rear + 1) % data.length == front) {
                return false;
            }
            if (front == -1) {
                front = 0;
            }
            rear = (rear + 1) % data.length;
            data[rear] = value;
            return true;
        }

        Integer dequeue() {
            if (front == -1) {
                return null;
            }
            int value = data[front];
            if (front == rear) {
                front = rear = -1;
            } else {
                front = (front + 1) % data.length;
            }
            return value;
        }
    }

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(3);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println(queue.dequeue());
        queue.enqueue(40);
        System.out.println(queue.dequeue());
    }
}
