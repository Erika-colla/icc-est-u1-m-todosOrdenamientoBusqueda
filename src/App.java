import controllers.Controller;
import views.View;

public class App {
    public static void main(String[] args) throws Exception {
        View view = new View();
        Controller controller = new Controller(view);
        controller.start();

    }
}
