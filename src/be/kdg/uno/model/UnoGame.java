package be.kdg.uno.model;


import be.kdg.uno.model.exceptions.ColorException;
import be.kdg.uno.model.exceptions.PlayerException;
import be.kdg.uno.model.exceptions.ValueException;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.*;

public class UnoGame {

    private int currentPlayer;
    public String[] playerIDs;

    private UnoDeck deck;
    private ArrayList<ArrayList<UnoCard>> playerHand;
    private ArrayList<UnoCard> stockPile;

    private UnoCard.Color validColor;
    private UnoCard.Value validValue;

    boolean gameDirection;

    public UnoGame(String[] pIDs) {
        this.playerIDs = new String[pIDs.length];
        this.playerIDs = pIDs;
        deck = new UnoDeck();
        deck.shuffleDeck();
        stockPile = new ArrayList<UnoCard>();

        currentPlayer = 0;
        gameDirection = false;

        playerHand = new ArrayList<ArrayList<UnoCard>>();

        for (int i = 0; i < playerIDs.length; i++) {
            ArrayList<UnoCard> hand = new ArrayList<>(Arrays.asList(deck.drawCard(7)));
            playerHand.add(hand);
        }
        start();
    }

    public UnoGame() {

    }

    public void start() {
        UnoCard card = deck.drawCard();
        deck.shuffleDeck();
        this.validColor = card.getColor();
        this.validValue = card.getValue();

        if (card.getValue() == UnoCard.Value.CHOOSE_COLOR ||
                card.getValue() == UnoCard.Value.CHOOSE_COLOR_DRAW_FOUR || card.getValue() == UnoCard.Value.DRAW_TWO) {
            deck.fillDeck();
            start();
        }
        if (card.getValue() == UnoCard.Value.SKIP) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("");
            alert.setTitle("Player has been skipped");
            alert.setContentText(playerIDs[currentPlayer] + " has been skipped.");
            System.out.println("SKIPPED");
            alert.showAndWait();
            if (!gameDirection) {
                currentPlayer = (currentPlayer + 1) % playerIDs.length;
            } else {
                currentPlayer = (currentPlayer - 1) % playerIDs.length;
                if (currentPlayer == -1) {
                    currentPlayer = playerIDs.length - 1;
                }
            }
        }
        if (card.getValue() == UnoCard.Value.REVERSE) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("");
            alert.setTitle("Game changed direction");
            alert.setContentText("The first drawn card was a reverse card, the game changed directions.");
            alert.showAndWait();
            gameDirection ^= true; //^= zorgt ervoor dat het true / false "flipt"
            currentPlayer = playerIDs.length - 1;
        }
        stockPile.add(card);
    }

    public boolean gameOver() {
        for (String player : this.playerIDs) {
            if (hasEmptyHand(player)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasEmptyHand(String pid) {
        return getPlayerHand(pid).isEmpty();
    }

    public boolean validCardPlay(UnoCard card) {
        return card.getColor() == validColor || card.getValue() == validValue;
    }

    public void checkPlayerTurn(String pid) throws PlayerException {
        if (!Objects.equals(this.playerIDs[this.currentPlayer], pid)) {
            throw new PlayerException("it is not " + pid + "'s turn", pid);
        }
    }

    public void submitDraws(String pid) throws PlayerException {
        checkPlayerTurn(pid);
        if (deck.isEmpty()) {
            deck.fillDeck();
            deck.shuffleDeck();
        }
        getPlayerHand(pid).add(deck.drawCard());
        if (!gameDirection) {
            currentPlayer = (currentPlayer + 1) % playerIDs.length;
        } else {
            currentPlayer = (currentPlayer - 1) % playerIDs.length;
            if (currentPlayer == -1) {
                currentPlayer = playerIDs.length - 1;
            }
        }

    }


    public void playCard(String pID, UnoCard card, UnoCard.Color declaredColor)
            throws ColorException, ValueException, PlayerException, InterruptedException {
        checkPlayerTurn(pID);
        ArrayList<UnoCard> pHand = getPlayerHand(pID);

        if (!validCardPlay(card)) {
            if (card.getColor() == UnoCard.Color.JOKER) {
                validColor = card.getColor();
                validValue = card.getValue();
            }
            if (card.getColor() != validColor) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("");
                alert.setTitle("Invalid player move!");
                alert.setContentText("Expected color: " + validColor + " but got color " + card.getColor());
                alert.showAndWait();
                throw new ColorException("Invalid color", card.getColor(), validColor);
            } else if (card.getValue() != validValue) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("");
                alert.setTitle("Invalid player move!");
                alert.setContentText("Expected value: " + validValue + " but got value " + card.getValue());
                alert.showAndWait();
                throw new ValueException("Invalid Value", card.getValue(), validValue);
            }
        }
        if (validCardPlay(card)) {
            pHand.remove(card);
        }
        if (hasEmptyHand(this.playerIDs[currentPlayer])) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("");
            alert.setTitle("Congratulations");
            alert.setContentText(this.playerIDs[currentPlayer] + " won the game");
            alert.showAndWait();
        }
        validColor = card.getColor();
        validValue = card.getValue();
        stockPile.add(card);

        if (!gameDirection) {
            currentPlayer = (currentPlayer + 1) % playerIDs.length;
        } else {
            currentPlayer = (currentPlayer - 1) % playerIDs.length;
            if (currentPlayer == -1) {
                currentPlayer = playerIDs.length - 1;
            }
        }
        if (card.getColor() == UnoCard.Color.JOKER) {
            validColor = declaredColor;
            ButtonType greenButton = new ButtonType("Green");
            ButtonType blueButton = new ButtonType("Blue");
            ButtonType yellowButton = new ButtonType("Yellow");
            ButtonType redButton = new ButtonType("Red");
            Alert chooseColorAlert = new Alert(Alert.AlertType.CONFIRMATION, "Choose a color!", greenButton, blueButton, redButton, yellowButton);
            chooseColorAlert.setHeaderText("");
            Optional<ButtonType> result = chooseColorAlert.showAndWait();
            if (result.get() == greenButton) {
                this.validColor = UnoCard.Color.GREEN;
            } else if (result.get() == blueButton) {
                this.validColor = UnoCard.Color.BLUE;
            } else if (result.get() == yellowButton) {
                this.validColor = UnoCard.Color.YELLOW;
            } else if (result.get() == redButton) {
                this.validColor = UnoCard.Color.RED;
            }
        }
        if (card.getValue() == UnoCard.Value.DRAW_TWO) {
            pID = playerIDs[currentPlayer];
            getPlayerHand(pID).add(deck.drawCard());
            getPlayerHand(pID).add(deck.drawCard());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("");
            alert.setTitle("Player drew 2 cards!");
            alert.setContentText(pID + " drew 2 cards");
            alert.showAndWait();
        }
        if (card.getValue() == UnoCard.Value.CHOOSE_COLOR_DRAW_FOUR) {
            pID = playerIDs[currentPlayer];
            getPlayerHand(pID).add(deck.drawCard());
            getPlayerHand(pID).add(deck.drawCard());
            getPlayerHand(pID).add(deck.drawCard());
            getPlayerHand(pID).add(deck.drawCard());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("");
            alert.setTitle("Player drew 4 cards!");
            alert.setContentText(pID + " drew 4 cards");
            alert.showAndWait();
        }
        if (card.getValue() == UnoCard.Value.SKIP) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("");
            alert.setTitle("Player got skipped!");
            alert.setContentText(playerIDs[currentPlayer] + " got skipped");
            alert.showAndWait();

            if (!gameDirection) {
                currentPlayer = (currentPlayer + 1) % playerIDs.length;
            } else {
                currentPlayer = (currentPlayer - 1) % playerIDs.length;
                if (currentPlayer == -1) {
                    currentPlayer = playerIDs.length - 1;
                }
            }
        }
        if (card.getValue() == UnoCard.Value.REVERSE) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("");
            alert.setTitle("Player changed the direction of the game");
            alert.setContentText(playerIDs[currentPlayer] + " changed the direction of the game");
            alert.showAndWait();

            gameDirection ^= true;

            if (gameDirection) {
                currentPlayer = (currentPlayer - 2) % playerIDs.length;
                if (currentPlayer == -1) {
                    currentPlayer = playerIDs.length - 1;
                }
                if (currentPlayer == -2) {
                    currentPlayer = playerIDs.length - 2;
                }
            } else {
                currentPlayer = (currentPlayer + 2) % playerIDs.length;
            }
        }
        Thread.sleep(250);
    }

    public String getCurrentPlayer() {
        //geeft de huidige speler
        return playerIDs[currentPlayer];
    }

    public String getPreviousPLayer(int i) {
        int index = this.currentPlayer - i;
        if (index == -1 || index == -2) {
            index = playerIDs.length - 1;
        }
        return this.playerIDs[index];
    }

    public int getPlayerHandSize(String pid) {
        //geeft grote van list mee
        return getPlayerHand(pid).size();
    }

    public UnoCard getPlayerCard(String pid, int choice) {
        //geeft kaart die je vraagt
        choice = choice - 1;
        if (choice == -1) {
            choice = 0;
        }
        ArrayList<UnoCard> hand = getPlayerHand(pid);
        return hand.get(choice);
    }

    public String getTopStockCardImage() {
        //geeft de bovenste kaart van de stapel
        return new String("C:\\Users\\Gebruiker\\OneDrive - Karel de Grote Hogeschool\\Desktop\\Kdg Jaar 1\\JavaFX\\UNoprojectFX_Done\\UNOprojectFX V15\\Resources\\uno_card-" + getTopStockPile().getColor().toString() + getTopStockPile().getValue().toString() + ".png");
    }

    public String getCardImage(UnoCard.Color validColor, UnoCard.Value validValue) {
        //geeft de nodige kaart afbeelding
        return new String("C:\\Users\\Gebruiker\\OneDrive - Karel de Grote Hogeschool\\Desktop\\Kdg Jaar 1\\JavaFX\\UNoprojectFX_Done\\UNOprojectFX V15\\Resources\\uno_card-"
                + validColor.toString().toUpperCase()
                + validValue.toString().toUpperCase() + ".png");
    }

    public String getBackCard() {
        //geeft de achterkant van een uno kaart
        return new String("C:\\Users\\Gebruiker\\OneDrive - Karel de Grote Hogeschool\\Desktop\\Kdg Jaar 1\\JavaFX\\UNoprojectFX_Done\\UNOprojectFX V15\\Resources\\uno_card-BACK.png");
    }

    public UnoDeck getDeck() {
        return deck;
    }

    public UnoCard getTopStockPile() {
        return stockPile.get(stockPile.size() - 1);
    }

    public UnoCard.Color getValidColor() {
        return validColor;
    }

    public ArrayList<UnoCard> getPlayerHand(String pid) {
        int index = Arrays.asList(playerIDs).indexOf(pid);
        return playerHand.get(index);
    }

}


