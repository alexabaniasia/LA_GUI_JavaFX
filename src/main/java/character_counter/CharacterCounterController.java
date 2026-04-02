package character_counter;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class CharacterCounterController {
    @FXML
    private TextArea messageTextArea;

    @FXML
    private TextField characterTextField;

    @FXML
    private Label countLabel;

    int ctr;
    
    public void onCountButtonClick(ActionEvent actionEvent) {
        try{
            String message = messageTextArea.getText();
            char ch = characterTextField.getText().trim().charAt(0);
            ctr = 0;
            for(int i = 0; i < message.length(); i++){
                if(message.charAt(i) == ch){
                    ctr++;
                }
            }
        } catch (RuntimeException e){
        }

        countLabel.setText(String.valueOf(ctr));
    }
}
