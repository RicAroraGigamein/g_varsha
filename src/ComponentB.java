
public class ComponentB implements Runnable{
    @override
    public void run(){
        SingletonDemo logger= SingletonDemo.getInstance();
        logger.log("Component B initialized");
    }
    
}
