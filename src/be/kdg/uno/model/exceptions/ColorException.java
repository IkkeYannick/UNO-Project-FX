package be.kdg.uno.model.exceptions;

import be.kdg.uno.model.UnoCard;

public class ColorException extends Exception{
    private UnoCard.Color expected;
    private UnoCard.Color actual;

    public ColorException(String message, UnoCard.Color actual, UnoCard.Color expected){
        this.actual = actual;
        this.expected = expected;
    }

}

