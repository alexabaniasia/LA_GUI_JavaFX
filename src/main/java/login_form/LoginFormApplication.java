package login_form;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginFormApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginFormApplication.class.getResource("login_form-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 250, 250);
        stage.setTitle("Login Form");
        stage.setScene(scene);
        stage.show();
    }
}
