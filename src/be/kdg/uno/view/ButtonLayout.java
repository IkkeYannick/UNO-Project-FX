package be.kdg.uno.view;

import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class ButtonLayout extends Button {
    Button button;


    public ButtonLayout(Button button) {
        this.button = button;
    }

    public Button getButton() {
        button.setText(this.button.getText());
        button.setPrefSize(150, 50);
        button.setStyle("-fx-background-color: rgba(248,219,34,255); ");
        button.setStyle("-fx-border-color: black");
        button.setBackground(Background.EMPTY);
        button.setFont(Font.font("Helvetica", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 17));
        button.setPrefSize(150, 50);
        return button;
    }
}
