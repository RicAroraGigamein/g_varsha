
// // Thread predefined class
// class MyThread extends Thread {
//     public void run() {
//         System.out.println("Thread running: " + Thread.currentThread().getName());
//     }
// }

// public class MultiThreadingDemo {
//     public static void main(String[] args) {
//         MyThread t1 = new MyThread();
//         t1.start(); // Not run(), must use start()
//     }
// }



// Runnable interface
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Thread running: " + Thread.currentThread().getName());
    }
}

public class MultiThreadingDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();
    }
}
