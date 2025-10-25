package service;
import model.Student;
import java.util.*;

public class GradeService
{
    public double calculateAverage(List<Student> students)
    {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    public Student findTopStudent(List<Student> students)
    {
        return students.stream()
                .max((a, b) -> Double.compare(a.getGrade(), b.getGrade()))
                .orElse(null);
    }

    public Student findLowestStudent(List<Student> students)
    {
        return students.stream()
                .min((a, b) -> Double.compare(a.getGrade(), b.getGrade()))
                .orElse(null);
    }
}