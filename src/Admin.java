public class Admin extends User{
    
    public Admin(String name, String email) {
        super(name, email);
        
    }
    public Course creatCourse(String title, String instructor){
        System.out.println(this.name+"is creatinga course");
        return new Course(title, instructor);

    }

    @Override
    public void viewCourse(){
        System.out.println("Admin "+this.name+" is managing courses");
    }
}
