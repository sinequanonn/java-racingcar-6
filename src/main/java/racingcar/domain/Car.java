package racingcar.domain;

import racingcar.exception.ErrorMessage;

public class Car {
    public static final int MIN_LENGTH = 5;
    public static final int MIN_CONDITION = 4;

    private final String name;
    private int position;

    public Car(String name) {
        validate(name);
        this.name = name;
        this.position = 0;
    }

    public void move(int number) {
        if (number >= MIN_CONDITION) {
            position += 1;
        }
    }

    private void validate(String name) {
        if (name.length() > MIN_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NAME_LENGTH.getMessage());
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
