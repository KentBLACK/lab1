public class Main {
    public static void main(String[] args) throws InterruptedException {
        var thread1 = new MyThread(1);
        var thread2 = new MyThread(2);

        thread1.start();
        System.out.println("First");
        thread1.join();
        System.out.println("Second");

        thread2.start();
    }
}