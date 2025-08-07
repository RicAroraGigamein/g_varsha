public class User {
    protected String name;
    protected final String email;
    public User(String name, String email){
        this.name=name;
        this.email=email;
    }
    public void viewCourse(){
        System.out.println(name+" is viewing course");
    }
    
}
