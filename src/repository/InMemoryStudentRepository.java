package repository;
import model.Student;
import java.util.*;

public class InMemoryStudentRepository implements StudentRepository
{
    private final List<Student> students = new ArrayList<>();

    private static InMemoryStudentRepository instance;

    private InMemoryStudentRepository() {}

    public static InMemoryStudentRepository getInstance()
    {
        if(instance == null)
        {
            instance = new InMemoryStudentRepository();
        }
        return instance;
    }

    @Override
    public void addStudent(Student student)
    {
        students.add(student);
    }

    @Override
    public List<Student> getAllStudents()
    {
        return students;
    }
}