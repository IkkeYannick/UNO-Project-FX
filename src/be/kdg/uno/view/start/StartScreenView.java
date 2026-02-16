package be.kdg.uno.view.start;

import be.kdg.uno.view.VBoxView;
import be.kdg.uno.view.ButtonLayout;
import javafx.geometry.Insets;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

import java.io.FileNotFoundException;


public class StartScreenView extends VBoxView {
    private Button newGameBtn;
    private Button ruleBtn;
    private Button quitBtn;
    private VBoxView vBox = new VBoxView();

    public StartScreenView() throws FileNotFoundException {
        initializeNodes();
        layoutNodes();
    }

    public void initializeNodes() {
        newGameBtn = new Button("New Game!");
        ruleBtn = new Button("Uno Rules!");
        quitBtn = new Button("Quit Game!");
    }

    public void layoutNodes() {
        //layout van de Vbox
        this.setSpacing(20);
        this.setPadding(new Insets(20));
        this.getChildren().addAll(vBox.getImgView(), newGameBtn, ruleBtn, quitBtn);
        this.setAlignment(Pos.CENTER);
        this.setBackground(Background.EMPTY);
        //groote van de vbox
        vBox.getImgView().setFitHeight(300);
        vBox.getImgView().setFitWidth(400);
        // layout van NewGame button
        ButtonLayout newGameButton = new ButtonLayout(newGameBtn);
        newGameBtn = newGameButton.getButton();
        //layout van LoadGame button
        ButtonLayout loadGameButton = new ButtonLayout(ruleBtn);
        ruleBtn = loadGameButton.getButton();
        //layout van QuitGame button
        ButtonLayout quitButton = new ButtonLayout(quitBtn);
        quitBtn = quitButton.getButton();
    }

    public Button getnewGameBtn() {
        return newGameBtn;
    }

    public Button getRuleBtn() {
        return ruleBtn;
    }

    public Button getQuitBtn() {
        return quitBtn;
    }
}