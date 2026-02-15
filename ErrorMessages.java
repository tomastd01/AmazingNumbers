package numbers;

public enum ErrorMessages {
    INVALID_PARAM("The first parameter should be a natural number or zero."),
    INVALID_PARAM_2("The second parameter should be a natural number."),
    INVALID_PROPERTY("""
            The property [%s] is wrong.
            Available properties: [%s]
            """),
    INVALID_PROPERTIES("""
            The properties [%s] are wrong.
            Available properties: [%s]
            """),
    EXCLUSIVE_PROPERTIES("""
            The request contains mutually exclusive properties: [%s, %s]
            There are no numbers with these properties.
            """);

    private final String message;
    ErrorMessages(String message) {
        this.message = message;
    }

    public String format(Object... params) {
        return String.format(message, params);
    }

    @Override
    public String toString() {
        return message;
    }
}
