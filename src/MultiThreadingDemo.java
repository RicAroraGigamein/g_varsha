class MyThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" - "+i);
            try{
                Thread.sleep(500);

            }
            catch(InterruptedException e){
                System.out.println(e);

            }
        }
    }
}
public class MultiThreadingDemo{
    public static void main(String[] args) {

MyThread t1= new MyThread();
MyThread t2=new MyThread();
        t1.start();
        t2.start();
        
    }
}



// start 
// run()
// sleep(ms)
// join()
// yield() 
// setName() 
// getName() 
// isAlive() 

