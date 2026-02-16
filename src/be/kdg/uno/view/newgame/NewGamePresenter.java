package be.kdg.uno.view.newgame;

import be.kdg.uno.view.gamescreen.GameScreenPresenter;
import be.kdg.uno.view.gamescreen.GameScreenView;
import be.kdg.uno.view.start.StartPresenter;
import be.kdg.uno.view.start.StartScreenView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Objects;

public class NewGamePresenter {
    private NewGameView newGameView;

    private String[] pIDs;
    private ArrayList<String> temp = new ArrayList<>();


    public NewGamePresenter(NewGameView newGameView) {
        this.newGameView = newGameView;
        addEventHandlers();
    }

    private void addEventHandlers() {
        //start gameScreePresenter
        newGameView.getStartGamebtn().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    //naam kan niet nul zijn
                    if (Objects.requireNonNull(temp).size()<2) {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setHeaderText("");
                        alert.setTitle("Atleast two players required!");
                        alert.setContentText("Type in a player's name and press Save name.");
                        alert.showAndWait();
                    } else {
                        //overschakelen naar GameScreen
                        GameScreenView gameScreenView = new GameScreenView(pIDs);
                        GameScreenPresenter gameScreenPresenter = new GameScreenPresenter(gameScreenView.getUnoGame(), gameScreenView);
                        newGameView.getScene().setRoot(gameScreenView);
                    }
                } catch (FileNotFoundException fne) {
                    System.out.println("File not found");
                }
            }
        });
        //Gaat terug naar de "main menu"
        newGameView.getGoBackbtn().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    StartScreenView startScreenView = new StartScreenView();
                    StartPresenter startPresenter = new StartPresenter(startScreenView);
                    newGameView.getScene().setRoot(startScreenView);
                } catch (FileNotFoundException fnfe) {
                    System.out.println("File Not Found");
                }
            }
        });
        //SaveName knop induwen probeert textarea in een String[] te zetten zodat de game kan starten
        newGameView.getSaveNamebtn().setOnAction(new EventHandler<ActionEvent>() {
            int i = 0;
            @Override
            public void handle(ActionEvent actionEvent) {
                if (newGameView.getFillName().getText().isEmpty()){
                    //Alert voor als de TextArea leeg is
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setHeaderText("");
                    alert.setTitle("Must type player name.");
                    alert.setContentText("You need to write a player name.");
                    alert.showAndWait();
                }
                if (i == 4) {
                    //Alert omdat er max 4 spelers mogen zijn
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setHeaderText("");
                    alert.setTitle("Max four players allowed.");
                    alert.setContentText("You can only add four people!");
                    alert.showAndWait();
                }
                if (!newGameView.getFillName().getText().isEmpty()){
                    //adds players names to pids
                    String textField = newGameView.getNaam().trim();
                    temp.add(textField);
                    pIDs = temp.toArray(new String[temp.size()]);
                    i++;
                    newGameView.getFillName().clear();
                }
            }
        });
    }
}