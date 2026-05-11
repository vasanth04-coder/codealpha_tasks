package studentgradetracker;
import java.util.Scanner;
import java.util.ArrayList;


public class StudentGradeTracker
{
    public static void main(String[]args)
    {
         Scanner scan = new Scanner(System.in);
         ArrayList<Student>students = new ArrayList<>();

         while(true)
         {

         System.out.println(" STUDENT GRADE TRACKER ");
         System.out.println();

         System.out.println("Enter your role:");
         System.out.println("1.Teacher");
         System.out.println("2.Student");
         System.out.println("0.Exit");

         int choice = scan.nextInt();
         scan.nextLine();

        switch (choice)
        {
            case 1:
                Teacher.enterData(students,scan);
                break;
            case 2:
                Student.viewData(students,scan);
            break;
            case 0:
                System.exit(0);
                return;
            default:
                System.out.println("Invalid option");
                break;
        }

         }
    }
}
