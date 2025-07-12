import java.text.SimpleDateFormat;
import java.util.Date;

public class SingletonDemo {
    private static volatile SingletonDemo instance;
    private static final Object lock=new Object();

    private SingletonDemo(){
        System.out.println("Logger initialized");
    }

    public static SingletonDemo getInstance(){
        if(instance==null){
            synchronized(lock){
                if(instance==null){
                    instance=new SingletonDemo();
                }
            }
        }
        return instance;
    } 
    public void log(String message){
        String timeSTamp= new SimpleDateFormat("HH:mm:ss:SSS").format(new Date());
        System.out.println("["+timeSTamp+"]"+message);
    }
    public static void main(String[] args) {
        
    }
}
