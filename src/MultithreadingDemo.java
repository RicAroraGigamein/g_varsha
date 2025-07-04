// // race condition

// class Counter{
// int count=0;
// public void increment(){
//     count++;
// }
// }

// public class MultithreadingDemo {
//     public static void main(String[] args )throws InterruptedException {
//         Counter counter= new Counter();
//         Thread t1= new Thread(()->{
//             for(int i=0;i<1000;i++) counter.increment();
//         });

//         Thread t2= new Thread(()->{
//             for(int i=0;i<1000;i++) counter.increment();
//         });
//         t1.start();
//         t2.start();
//         t1.join();
//         t2.join();
        
//     }
    
// }


// synchronized and lock
class BankAccount {
    private int balance = 0;

    // Synchronized method to ensure atomic deposit
    public synchronized void deposit(int amount) {
        int current = balance;
        System.out.println(Thread.currentThread().getName() + " sees balance: " + current);
        balance = current + amount;
        System.out.println(Thread.currentThread().getName() + " deposited: " + amount + ", new balance: " + balance);
    }

    public int getBalance() {
        return balance;
    }
}

class DepositTask implements Runnable {
    private BankAccount account;

    public DepositTask(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            account.deposit(100);
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(new DepositTask(account), "Thread-1");
        Thread t2 = new Thread(new DepositTask(account), "Thread-2");

        t1.start();
        t2.start();
    }
}

