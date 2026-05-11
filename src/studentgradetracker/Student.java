package studentgradetracker;

import java.util.ArrayList;
import java.util.Scanner;

public class Student
{
    private  String name ;
    private  int marks;

    Student(String name,int marks)
    {
        this.name = name;
        this.marks = marks;
    }

    public String getName()
    {
        return name;
    }
    public int getMarks()
    {
        return marks;
    }

    public static void viewData(ArrayList<Student>students, Scanner scan)
    {
       System.out.println("Enter your name : ");
       String name = scan.nextLine();

       boolean found = false;

       for(Student s:students)
       {
           if(s.getName().equalsIgnoreCase(name))
           {
               found = true;
               System.out.println("Your Mark :"+s.getMarks());

               if(s.getMarks()>=85)
               {
                   System.out.println(s.getName()+ " GRADE - A ");
               }
               else if( s.getMarks()>=65)
               {
                   System.out.println(s.getName()+ "  GRADE - B ");
               }
               else
               {
                   System.out.println(s.getName()+ " GRADE - C ");
               }
               break;
           }
       }
           if(!found)
           {
               System.out.println("Student not found");
           }
    }



}
