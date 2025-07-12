
public class ComponentA implements Runnable{
    @override
    public void run(){
        SingletonDemo logger= SingletonDemo.getInstance();
        logger.log("Component A initialized");
    }
    
}
