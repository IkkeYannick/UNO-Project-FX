package be.kdg.uno.model;

public class UnoCard {
    public enum Color {
        RED, BLUE, GREEN, YELLOW, JOKER;

        private static final Color[] color = Color.values();

        public static Color getColor(int i) {
            return Color.color[i];
        }
    }

    public enum Value {
        ZERO, ONE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, DRAW_TWO, SKIP,REVERSE, CHOOSE_COLOR,CHOOSE_COLOR_DRAW_FOUR;

        private static final Value[] values = Value.values();

        public static Value getValue(int i) {
            return Value.values[i];
        }
    }
    private final Color color;
    private final Value value;

    public UnoCard(Color color, Value value) {
        this.color = color;
        this.value = value;
    }

    public Color getColor() {
        return color;
    }

    public Value getValue() {
        return value;
    }

    @Override
    public String toString() {
        return color + "_" + value;
    }
}
