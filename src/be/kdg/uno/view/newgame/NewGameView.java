package be.kdg.uno.view.newgame;

import be.kdg.uno.view.VBoxView;
import be.kdg.uno.view.ButtonLayout;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Background;

import java.io.FileNotFoundException;

public class NewGameView extends VBoxView {
    private TextArea fillName;
    private Button saveNameBtn;
    private Button startGameBtn;
    private VBoxView vBoxView;
    private Button goBackbtn;
    private Label writeName;

    public NewGameView() throws FileNotFoundException {
        initializeNodes();
        layoutNodes();
    }

    public void initializeNodes() throws FileNotFoundException {
        //initializeer Objecten
        writeName = new Label("Write ur name");
        fillName = new TextArea();
        //button initialiseren
        saveNameBtn = new Button("Save name!");
        startGameBtn = new Button("Start Game!");
        goBackbtn = new Button("Go Back.");
        //initialiseren vboxview
        vBoxView = new VBoxView();
    }

    public void layoutNodes() {
        //layout van de Vbox
        super.setSpacing(20);
        super.setPadding(new Insets(20));
        super.getChildren().addAll(vBoxView.getImgView(), writeName, fillName, saveNameBtn, startGameBtn, goBackbtn);
        super.setAlignment(Pos.CENTER);
        super.setBackground(Background.EMPTY);
        vBoxView.getImgView().setFitHeight(300);
        vBoxView.getImgView().setFitWidth(400);
        //layout van TextArea
        fillName.setMinSize(150, 25);
        fillName.setMaxSize(150, 25);
        fillName.setPrefSize(150, 50);
        //layout van SaveName knop
        ButtonLayout saveNameButton = new ButtonLayout(saveNameBtn);
        saveNameBtn = saveNameButton.getButton();
        //layout van StartGame knop
        ButtonLayout startButton = new ButtonLayout(startGameBtn);
        startGameBtn = startButton.getButton();
        //layout van Back knop
        ButtonLayout backButton = new ButtonLayout(goBackbtn);
        goBackbtn = backButton.getButton();
    }

    public TextArea getFillName() {
        return fillName;
    }

    public String getNaam() {
        String naam = getFillName().getText();
        return naam;
    }

    public Button getSaveNamebtn() {
        return saveNameBtn;
    }

    public Button getStartGamebtn() {
        return startGameBtn;
    }

    public Button getGoBackbtn() {
        return goBackbtn;
    }

}

