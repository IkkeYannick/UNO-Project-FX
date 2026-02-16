package be.kdg.uno.view.start;


import be.kdg.uno.view.newgame.NewGamePresenter;
import be.kdg.uno.view.newgame.NewGameView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;

import java.io.FileNotFoundException;

public class StartPresenter {
    private StartScreenView startScreenView;


    public StartPresenter(StartScreenView startScreenView) throws FileNotFoundException {
        this.startScreenView = startScreenView;
        addEventHandlers();
    }

    public void addEventHandlers() {
        startScreenView.getRuleBtn().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Rules");
                alert.setWidth(500);
                alert.setHeight(500);
                alert.setContentText("Setup: The game is for 2-4 players. Every player starts with seven cards. The rest of the cards are placed in a Draw Pile. Next to the pile is a Discard Pile. The top card is placed in the Discard Pile, and the game begins!\n" +
                        "\n" +
                        "Game Play: The first player is  the player that put in the name first, than gameplay usually follows a clockwise direction. Every player views his/her cards and tries to match the card in the Discard Pile.\n" +
                        "\n" +
                        "You have to match either by the number, color, or the symbol/Action. For instance, if the Discard Pile has a red card that is an 8 you have to place either a red card or a card with an 8 on it. You can also play a Joker card (which can alter current color in play).\n" +
                        "\n" +
                        "If the player has no matches or they choose not to play any of their cards even though they might have a match, they must draw a card from the Draw pile.  Than it is the next persons turn. You can also play a Joker card, or a Joker Draw Four card on your turn.");

                alert.setHeaderText("");
                alert.showAndWait();
            }
        });
        startScreenView.getnewGameBtn().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    NewGameView newGameView = new NewGameView();
                    new NewGamePresenter(newGameView);
                    Scene scene = startScreenView.getScene();
                    scene.setRoot(newGameView);
                } catch (FileNotFoundException fnfe) {
                    System.out.println("File not found.");
                }
            }
        });
        startScreenView.getQuitBtn().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                System.exit(0);
            }
        });
    }
}
