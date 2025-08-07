public class Platform {
    public static void main(String[] args) {
        Admin admin= new Admin("Peter","peter@email.com");
        Course c1= admin.creatCourse("Core Java", "John");
        Course c2= admin.creatCourse("DSA", "Richa");

        c1.courseDetails();
        c2.courseDetails();
        System.out.println("Total courses: "+Course.getTotalCourses());

        User student=new User("Sarah","sarah@example.com");
        student.viewCourse();

        
    }
}
