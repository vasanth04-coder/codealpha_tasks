package studentgradetracker;

import java.util.ArrayList;
import java.util.Scanner;

public class Teacher
{
    public static void enterData(ArrayList<Student>students, Scanner scan)
    {
        while(true)
        {
            System.out.println();
        System.out.println("1. Enter the student name and marks");
        System.out.println("2 .View status - Highest mark , Lowest mark");
        System.out.println("3. View all students and Marks ");
        System.out.println("4. View Class Average");
        System.out.println("5. Generate Grade Report");
        System.out.println("0 . Exit");

        System.out.println("Enter the choice :");
        int choice = scan.nextInt();
        scan.nextLine();

        switch (choice)
        {
            case 1:
                enterMarks(scan,students);
            break;
            case 2:
                viewStatus(students);
                break;
            case 3:
                viewAllStudents(students);
                break;
            case 4:
                avg(students);
                break;
            case 5:
                grade(students);
            break;
            case 0:
                System.out.println("Returning main menu...");
                return;
        }

        }

    }
    private static void enterMarks(Scanner scan , ArrayList<Student>students)
    {
        System.out.println("Enter the Student name :");
        String name = scan.nextLine();
        System.out.println("Enter the marks :");
        int mark = scan.nextInt();
        scan.nextLine();

        Student s = new Student(name,mark);
        students.add(s);

    }

    private static void viewStatus(ArrayList<Student>students)
    {
        int max = 0,min = Integer.MAX_VALUE;
        String hName = "";
        String lName = "";

        if(students.isEmpty())
        {
            System.out.println("Student records not added ");
            return;
        }

       for(Student s :students)
       {
           if(max<s.getMarks())
           {
               max = s.getMarks();
               hName = s.getName();
           }
           if(s.getMarks()<min)
           {
               min = s.getMarks();
               lName = s.getName();
           }
       }
       System.out.println("Highest Mark :" + hName +"-"+max);
       System.out.println("Lowest Mark  :" + lName +"-"+min);
    }

    private static void viewAllStudents(ArrayList<Student>students)
    {
        if(students.isEmpty())
        {
            System.out.println("Students not added");
            return;
        }
        for(Student s:students)
        {
            System.out.println(" Name - " +s.getName()+ "  Marks - "+s.getMarks());
        }
    }

    private static void avg(ArrayList<Student>students)
    {
        if(students.isEmpty())
        {
            System.out.println("Students not added");
            return;
        }

        int sCount = 0,total = 0;
        double average;

       for(Student s:students)
       {
         sCount++;
         total+=s.getMarks();
       }

        average =  (double) total /sCount;

       System.out.println("Students Average:"+average);
    }

    private static void grade(ArrayList<Student>students)
    {
        if(students.isEmpty())
        {
            System.out.println("Student records not added");
            return;
        }
        for(Student s:students)
        {
            if(s.getMarks()>=85)
            {
                System.out.println(s.getName()+ " GRADE - A ");
            }
            else if(s.getMarks()>=65)
            {
                System.out.println(s.getName()+ "  GRADE - B ");
            }
            else
            {
                System.out.println(s.getName()+ " GRADE - C ");
            }
        }
    }

}
