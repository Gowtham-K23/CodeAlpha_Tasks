package view;
import model.Student;
import java.util.*;

public class ConsoleView
{
    private final Scanner scanner = new Scanner(System.in);

    public String promptStudentName()
    {
        System.out.print("Enter student name (or 'done' to finish): ");
        return scanner.nextLine();
    }

    public double promptStudentGrade(String name)
    {
        System.out.print("Enter grade for " + name + ": ");
        double grade = scanner.nextDouble();
        scanner.nextLine();
        return grade;
    }

    public void displaySummary(List<Student> students, double avg, Student top, Student low)
    {
        System.out.println("\n=== Grade Summary Report ===");
        System.out.println("Total Students: " + students.size());
        System.out.printf("Average Grade: %.2f%n", avg);

        if(top != null)
            System.out.printf("Top Student: %s (%.2f)%n", top.getName(), top.getGrade());
        if(low != null)
            System.out.printf("Lowest Student: %s (%.2f)%n", low.getName(), low.getGrade());
    }

    public void displayAllStudents(List<Student> students)
    {
        System.out.println("\n--- All Students ---");
        for(Student s : students)
        {
            System.out.printf("%s: %.2f%n", s.getName(), s.getGrade());
        }
    }
}
