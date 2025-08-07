// public class Demo{
//     public static void main(String[] args) {
//         System.out.println("Hello World");
//     }
// }


// // javac-----bytecode

// // Demo.java
// // Demo.class
// // jvm convert inti mahcine code

// // https://smartprogramming.in/tutorials/java/jdk-jre-jvm-in-java

// // classes basic
// public class Demo{

//     // attributes (state)   or class instance  or instance variables
//    static String car_color="Black";
//     String car_brand="Porsche";
//     int car_speed;

//     // method (behaviour)
//     void car_test_drive(){
//         System.out.println("This is car driving and its testing");
//     }

//     public static void main(String[] args) {
//         Demo d= new Demo();
//         System.out.println(Demo.car_color);
//         System.out.println(d.car_brand);
//         System.out.println("Hello World");
//     }
// }



// differenet classes

// classes basic
class Employee{
    int emp_id=1023;
    String emp_name="Sarah";
    String emp_dept="HR";

    void display(){
        System.out.println("The employee "+emp_name+"has id number "+emp_id+" and the department name is "+emp_dept);
    }
}
public class Demo{
    public static void main(String[] args) {
        Employee emp= new Employee();
        System.out.println(emp.emp_dept);
        emp.display();
    }
}
