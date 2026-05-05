


import java.util.Scanner;
public class studentportal2025 {
    public static void main(String[] args) {
    
         Scanner input = new Scanner (System.in);
        System.out.println("enter your id");
        String id =  input.nextLine();
        System.out.println("enter your name");
        String name  =  input.nextLine();
        System.out.println("enter your age");
        String age =  input.nextLine();
        System.out.println("enter your email");
        String email =  input.nextLine();
        System.out.println("enter your course");
        String course =  input.nextLine();
    
        student1info(id , name , age , email , course); 


}


        public static void student1info(String id , String name ,String age , String email , String course ) {

             System.out.println("STUDENT MANAGEMENT APPLICATION");
        System.out.println("******************************");

        System.out.println("ID : " + id);
        System.out.println("NAME : " + name);
        System.out.println("AGE : " + age);
        System.out.println("EMAIL : " + email);
        System.out.println("COURSE : " + course);
    }
    
}

