package controller;
import model.Student;
import repository.StudentRepository;
import service.GradeService;
import view.ConsoleView;
import java.util.*;

public class StudentController
{
    private final StudentRepository repository;
    private final GradeService gradeService;
    private final ConsoleView view;

    public StudentController(StudentRepository repository, GradeService gradeService, ConsoleView view)
    {
        this.repository = repository;
        this.gradeService = gradeService;
        this.view = view;
    }

    public void run()
    {
        while(true)
        {
            String name = view.promptStudentName();
            if(name.equalsIgnoreCase("done")) break;

            double grade = view.promptStudentGrade(name);
            repository.addStudent(new Student(name, grade));
        }

        List<Student> students = repository.getAllStudents();
        if(students.isEmpty())
        {
            System.out.println("No students found!");
            return;
        }

        double avg = gradeService.calculateAverage(students);
        Student top = gradeService.findTopStudent(students);
        Student low = gradeService.findLowestStudent(students);

        view.displaySummary(students, avg, top, low);
        view.displayAllStudents(students);
    }
}
