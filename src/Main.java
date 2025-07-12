public class Main {
    public static void main(String[] args) {
        Thread t1= new Thread(new ComponentA());
        Thread t2= new Thread(new ComponentB());
        Thread t3= new Thread(()->{
            SingletonDemo logger=SingletonDemo.getInstance();
            logger.log("something is running");
        });
        t1.start();;
        t2.start();
        t3.start();
    }
}
