package repository;
import model.Student;
import java.util.*;

public interface StudentRepository
{
    void addStudent(Student student);
    List<Student> getAllStudents();
}
