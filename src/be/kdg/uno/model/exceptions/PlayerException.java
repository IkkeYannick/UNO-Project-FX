package be.kdg.uno.model.exceptions;

public class PlayerException extends Exception{
    String playerId;

    public PlayerException(String message, String pid){
        super(message);
        playerId = pid;
    }

    public String getPlayerId() {
        return playerId;
    }
}

