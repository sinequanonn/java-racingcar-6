package racingcar.exception;

public enum ErrorMessage {
    INVALID("유효하지 않습니다."),
    INVALID_NAME_LENGTH("자동차 이름은 5자 이하만 가능합니다."),
    INVALID_NUMBER_FORMAT("시도할 횟수는 양수여야 합니다.");

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
