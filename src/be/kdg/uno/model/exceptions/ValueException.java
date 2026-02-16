package be.kdg.uno.model.exceptions;

import be.kdg.uno.model.UnoCard;

public class ValueException extends Exception{
    private UnoCard.Value expected;
    private UnoCard.Value actual;

    public ValueException(String message, UnoCard.Value actual, UnoCard.Value expected){
        this.actual = actual;
        this.expected = expected;
    }

}