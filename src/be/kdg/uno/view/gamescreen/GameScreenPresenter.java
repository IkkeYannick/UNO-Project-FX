package be.kdg.uno.view.gamescreen;


import be.kdg.uno.model.UnoGame;
import be.kdg.uno.view.start.StartPresenter;
import be.kdg.uno.view.start.StartScreenView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;

import java.io.FileNotFoundException;

public class GameScreenPresenter {
    private UnoGame model;
    private GameScreenView view;


    public GameScreenPresenter(UnoGame model, GameScreenView view) throws FileNotFoundException {
        this.model = model;
        this.view = view;
        try {
            addEventHandlers();
            updateView();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void addEventHandlers() throws FileNotFoundException {
        //eventhandler//
        view.getMiFAQ().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("FAQ'S");
                alert.setContentText(" How do i win the game? \n You Play all your cards. \n \n How do i play a card? \n You click a card and confirm it." +
                        "\n \n How do i draw a new card? \n You press the turned around card in the middle. ");
                alert.setHeaderText("");
                alert.showAndWait();
            }
        });
        view.getMiRules().setOnAction(new EventHandler<ActionEvent>() {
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
        view.getMiQuitToTitle().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                StartScreenView startScreenView = null;
                try {
                    startScreenView = new StartScreenView();
                    StartPresenter startPresenter = new StartPresenter(startScreenView);
                    view.getScene().setRoot(startScreenView);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        });

        view.getUnoButton().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if (model.getPlayerHandSize(model.getCurrentPlayer()) != 1) {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("No time for UNO!");
                    alert.setContentText("U have to many card to use UNO!");
                    alert.showAndWait();
                    model.getPlayerHand(model.getCurrentPlayer()).add(model.getDeck().drawCard());
                    model.getPlayerHand(model.getCurrentPlayer()).add(model.getDeck().drawCard());
                    try {
                        updateView();
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                } else {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("UNO!");
                    alert.setContentText("One card left!");
                    alert.showAndWait();
                }
            }
        });
        //als spel gewonnen is ga je terug naar menu
        if (model.gameOver()) {
            StartScreenView startScreenView = new StartScreenView();
            StartPresenter startPresenter = new StartPresenter(startScreenView);
            view.getScene().setRoot(startScreenView);
        }
    }

    private void updateView() throws FileNotFoundException {
        try {
            view.initializeNodes();
            view.layoutNodes();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public GameScreenView getView() {
        return view;
    }
}
