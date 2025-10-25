import controller.StudentController;
import repository.InMemoryStudentRepository;
import service.GradeService;
import view.ConsoleView;

public class GradeTrackerApp {
    public static void main(String[] args) {
        var repository = InMemoryStudentRepository.getInstance();
        var service = new GradeService();
        var view = new ConsoleView();

        var controller = new StudentController(repository, service, view);
        controller.run();
    }
}
