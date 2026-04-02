module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens character_counter to javafx.fxml;
    exports character_counter;

    opens character_remover to javafx.fxml;
    exports character_remover;

    opens login_form to javafx.fxml;
    exports login_form;
}