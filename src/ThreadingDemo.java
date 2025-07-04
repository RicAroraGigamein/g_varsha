class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}

public class ThreadingDemo {
    public static void main(String[] args) {
        MyThread th = new MyThread();
        th.start();

    }
}

// https://d5jbouauxtwah.cloudfront.net/eyJidWNrZXQiOiJrbm93bGVkZ2VodXQtcHJlcG8tbGl2ZSIsImtleSI6InR1dG9yaWFsc1wvdG9waWNzXC9pbWFnZXNcLzE2OTg2NjQxMzgyNzYtMTY5ODY2NDEzODI3Ni5qcGciLCJlZGl0cyI6eyJyZXNpemUiOnsiZml0IjoiY292ZXIifX19
// https://media.geeksforgeeks.org/wp-content/uploads/20240318155846/Lifecycle-and-States-of-a-Thread-in-Java-1.png