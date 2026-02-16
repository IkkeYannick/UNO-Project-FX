package be.kdg.uno.model;


import java.util.*;

public class UnoDeck {
    private UnoCard[] cards;
    private int cardsInDeck;

    public UnoDeck() {
        cards = new UnoCard[108];
        fillDeck();
    }

    public void fillDeck() {
        UnoCard.Color[] colors = UnoCard.Color.values();
        cardsInDeck = 0;
        for (int i = 0; i < colors.length - 1; i++) {
            UnoCard.Color color = colors[i];
            cards[cardsInDeck++] = new UnoCard(color, UnoCard.Value.getValue(0));
            for (int j = 1; j < 13; j++) {
                for (int k = 0; k < 2; k++) {
                    cards[cardsInDeck++] = new UnoCard(color, UnoCard.Value.getValue(j));
                }
            }
        }
        for (int j = 13; j < 15; j++) {
            for (int i = 0; i < 4; i++) {
                cards[cardsInDeck++] = new UnoCard(UnoCard.Color.getColor(4), UnoCard.Value.getValue(j));
            }
        }
    }


    public boolean isEmpty() {
        return cardsInDeck == 0;
    }

    //geeft de 1ste kaart van cards.lengt een andere "value" tussen
    // cards.lenght en i(gaat van 0 naar cards.lenght)
    public void shuffleDeck() {
        Random rand = new Random();
        int m = cards.length;
        for (int i = 0; i < cards.length; i++) {
            int randomvalue = i + rand.nextInt(m - i);
            UnoCard randomcard = cards[randomvalue];
            cards[randomvalue] = cards[i];
            cards[i] = randomcard;
        }
    }

    public UnoCard drawCard() throws IllegalArgumentException {
        if (isEmpty()) {
            throw new IllegalArgumentException("Cannot draw card deck is empty");
        }

        return cards[--cardsInDeck];
    }

    public UnoCard[] drawCard(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Must draw positive cards cannot draw " + n + " cards.");
        }

        if (n > cardsInDeck) {
            throw new IllegalArgumentException("cannot draw " + n + " cards only " + cardsInDeck + " left in the deck.");
        }

        UnoCard[] ret = new UnoCard[n];

        for (int i = 0; i < n; i++) {
            ret[i] = cards[--cardsInDeck];
        }
        return ret;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
