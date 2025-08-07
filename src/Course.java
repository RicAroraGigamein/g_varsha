public class Course {
    private String title;
    private String instructor;
    private static int totalCourses;

    // static block
    static{
        totalCourses=0;
        System.out.println("Course system initialized");
    }
    public Course(String title, String instructor){
        this.title=title;
        this.instructor=instructor;
        totalCourses++;
    }
    public void courseDetails(){
        System.out.println("VCourse: "+title+" by "+instructor);
    }

    public static int getTotalCourses(){
        return totalCourses;
    }

}
