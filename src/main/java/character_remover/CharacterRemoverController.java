package character_remover;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;

import java.lang.classfile.Label;

public class CharacterRemoverController {
    public javafx.scene.control.Label textLabel;
    public CheckBox vowelCheckbox;
    public CheckBox consonantCheckbox;
    public CheckBox numberCheckbox;
    public Button removeButton;
    public Button restoreButton;

    public void onRemoveButtonClick(ActionEvent actionEvent) {
        String str = textLabel.getText();
        String res = "";
        int len = str.length();

        for(int i = 0; i < len; i++){
            char ch = str.charAt(i);
            if(Character.isAlphabetic(ch)){
                if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                    if(!vowelCheckbox.isSelected()) res = res + ch;
                } else {
                    if(!consonantCheckbox.isSelected()) res = res + ch;
                }
            } else if(Character.isDigit(ch)) {
                if(!numberCheckbox.isSelected()) res = res + ch;
            }
        }

        textLabel.setText(res);
    }

    public void onRestoreButtonClick(ActionEvent actionEvent) {
        textLabel.setText("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
    }
}
