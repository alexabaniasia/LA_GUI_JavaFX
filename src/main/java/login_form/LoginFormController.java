package login_form;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class LoginFormController {
    public TextField userNameTextField;
    public TextField passwordTextField;

    public void onLoginButtonClick(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Status");
        if(userNameTextField.getText().equals("admin") && passwordTextField.getText().equals("admin")){
            alert.setHeaderText("Login Successful!");
        } else {
            alert.setHeaderText("Login Failed!");
        }
        alert.showAndWait();
    }
}
