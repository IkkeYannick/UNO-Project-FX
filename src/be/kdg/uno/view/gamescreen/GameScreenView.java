package be.kdg.uno.view.gamescreen;

import be.kdg.uno.model.UnoGame;
import be.kdg.uno.model.exceptions.ColorException;
import be.kdg.uno.model.exceptions.PlayerException;
import be.kdg.uno.model.exceptions.ValueException;
import be.kdg.uno.view.ButtonLayout;
import be.kdg.uno.view.start.StartPresenter;
import be.kdg.uno.view.start.StartScreenView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GameScreenView extends BorderPane {
    //UnoGame
    private final UnoGame unoGame;
    //ImageView
    private ImageView deckImage;
    private ImageView stockPile;
    //MenuItems
    private MenuItem miQuitToTitle;
    private MenuItem miRules;
    private MenuItem miFAQ;
    //List
    List<ImageView> kaarten;
    List<ImageView> oppKaarten;
    //label aanmaken
    private Label playerName;
    private Label previousPlayerName;
    //UnoCard
    //Button
    private Button unoButton;

    public GameScreenView(String[] pids) throws FileNotFoundException {
        this.unoGame = new UnoGame(pids);
        initializeNodes();
        layoutNodes();
        initializeMenu();
    }


    private void initializeMenu() throws FileNotFoundException {
        //initializeer menu knoppen
        Menu mnuMenu = new Menu("Menu");
        Menu mnuHelp = new Menu("Help");
        //MenuItem
        miQuitToTitle = new MenuItem("QuitToTitle");
        miRules = new MenuItem("rules");
        miFAQ = new MenuItem("FAQ'S");
        mnuMenu.getItems().addAll(miQuitToTitle);
        mnuHelp.getItems().addAll(miRules, miFAQ);
        MenuBar menuBar = new MenuBar(mnuMenu, mnuHelp);
        super.setTop(menuBar);
    }

    public void initializeNodes() throws FileNotFoundException {
        //initializeer de rest van de objecten
        playerName = new Label(unoGame.getCurrentPlayer() + "'s cards");
        unoButton = new Button("UNO!");
        previousPlayerName = new Label(unoGame.getPreviousPLayer(1) + "'s cards");
        //initializeer arrayList
        kaarten = new ArrayList<>();
        oppKaarten = new ArrayList<>();
        //initialize imageView
        deckImage = new ImageView(new Image(new FileInputStream(unoGame.getBackCard())));
        stockPile = new ImageView(new Image(new FileInputStream(unoGame.getTopStockCardImage())));
        for (int i = 1; i < unoGame.getPlayerHandSize(unoGame.getCurrentPlayer()) + 1; i++) {
            kaarten.add(new ImageView(new Image(new FileInputStream(unoGame.getCardImage(unoGame.getPlayerCard(unoGame.getCurrentPlayer(), i).getColor(), unoGame.getPlayerCard(unoGame.getCurrentPlayer(), i).getValue())))));
        }
        for (int i = 0; i < unoGame.getPlayerHandSize(unoGame.getPreviousPLayer(1)); i++) {
            oppKaarten.add(new ImageView(new Image(new FileInputStream(unoGame.getBackCard()))));
        }
    }

    public void layoutNodes() throws FileNotFoundException {
        //borderpanes en Hboxen voor layout van de Game
        BorderPane cardPane = new BorderPane();
        BorderPane playerPane = new BorderPane();
        HBox playerHBox = new HBox();
        HBox opponentHbox = new HBox();
        HBox stockHbox = new HBox(deckImage, stockPile);
        //layout van stockpile en playercards
        previousPlayerName.setPadding(new Insets(0, 0, 0, 20));
        super.setBottom(cardPane);
        super.setLeft(previousPlayerName);
        previousPlayerName.setFont(Font.font("Helvetica", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 20));
        playerName.setFont(Font.font("Helvetica", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 40));
        super.setBackground(Background.EMPTY);
        cardPane.setBackground(Background.EMPTY);
        cardPane.setBottom(playerPane);
        cardPane.setTop(opponentHbox);
        cardPane.setCenter(stockHbox);
        cardPane.setRight(unoButton);
        stockHbox.setSpacing(15);
        BorderPane.setMargin(stockHbox, new Insets(40, 0, 0, 604));
        //Button layout
        ButtonLayout unoButtonl = new ButtonLayout(unoButton);
        unoButton = unoButtonl.getButton();
        unoButton.setFont(Font.font("Helvetica", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 30));
        //layout voor player kaarten
        playerPane.setRight(unoButton);
        playerPane.setBottom(playerHBox);
        playerPane.setTop(playerName);
        playerName.setFont(Font.font("Helvetica", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 17));
        playerPane.setPadding(new Insets(20));

        //Maakt de kaartview aan en zorgt ervoor dat ze "klikbaar" zijn.
        for (int i = 1; i < unoGame.getPlayerHandSize(unoGame.getCurrentPlayer()) + 1; i++) {
            ImageView imageView = kaarten.get(i - 1);
            playerHBox.getChildren().addAll(imageView);
            imageView.setFitHeight(219);
            imageView.setFitWidth(153);
            imageView.setSmooth(true);
            int finalI = i;
            imageView.addEventHandler(MouseEvent.MOUSE_RELEASED, new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent mouseEvent) {
                    try {
                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setHeaderText("");
                        alert.setTitle("Wil je deze kaart spelen?");
                        alert.setContentText("Are u sure u want to play" + unoGame.getPlayerCard(unoGame.getCurrentPlayer(), finalI));
                        Optional<ButtonType> result = alert.showAndWait();
                        if (result.get() == ButtonType.OK) {
                            unoGame.playCard(unoGame.getCurrentPlayer(), unoGame.getPlayerCard(unoGame.getCurrentPlayer(), finalI), unoGame.getValidColor());
                            updateView();
                        }
                    } catch (ColorException | ValueException | PlayerException | InterruptedException | FileNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        playerHBox.setSpacing(-60);

        //layout voor opponent kaarten
        for (ImageView imageView : oppKaarten) {
            opponentHbox.getChildren().addAll(imageView);
            imageView.setFitHeight(136);
            imageView.setFitWidth(95);
            imageView.setSmooth(true);
        }
        opponentHbox.setSpacing(-45);
        opponentHbox.setPadding(new Insets(20));
        //layout voor deck en stockpile
        deckImage.setFitHeight(219);
        deckImage.setFitWidth(153);
        stockPile.setFitHeight(219);
        stockPile.setFitWidth(153);
        //EventHandlers
        //eventhandler voor kaart te trekken
        deckImage.addEventHandler(MouseEvent.MOUSE_RELEASED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                try {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setHeaderText("");
                    alert.setTitle("Draw card?");
                    alert.setContentText("Do you want to draw a card?");
                    Optional<ButtonType> result = alert.showAndWait();
                    if (result.get() == ButtonType.OK) {
                        unoGame.submitDraws(unoGame.getCurrentPlayer());
                        updateView();
                    }
                } catch (PlayerException | InterruptedException | FileNotFoundException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
        //event handler voor uno te roepen
        unoButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if (unoGame.getPlayerHandSize(unoGame.getCurrentPlayer()) != 1) {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setHeaderText("");
                    alert.setTitle("No time for UNO!");
                    alert.setContentText("U have to many card to use UNO!");
                    alert.showAndWait();
                    unoGame.getPlayerHand(unoGame.getCurrentPlayer()).add(unoGame.getDeck().drawCard());
                    unoGame.getPlayerHand(unoGame.getCurrentPlayer()).add(unoGame.getDeck().drawCard());
                    try {
                        updateView();
                    } catch (FileNotFoundException | InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setHeaderText("");
                    alert.setTitle("UNO!");
                    alert.setContentText("One card left!");
                    alert.showAndWait();
                }
            }
        });
        //als spel gewonnen is ga je terug naar menu
        if (unoGame.gameOver()) {
            StartScreenView startScreenView = new StartScreenView();
            StartPresenter startPresenter = new StartPresenter(startScreenView);
            getScene().setRoot(startScreenView);
        }
    }

    public void updateView() throws FileNotFoundException, InterruptedException {
        initializeNodes();
        layoutNodes();
    }

    public UnoGame getUnoGame() {
        return unoGame;
    }

    public Button getUnoButton() {
        return unoButton;
    }

    public MenuItem getMiQuitToTitle() {
        return miQuitToTitle;
    }

    public MenuItem getMiRules() {
        return miRules;
    }

    public MenuItem getMiFAQ() {
        return miFAQ;
    }
}
