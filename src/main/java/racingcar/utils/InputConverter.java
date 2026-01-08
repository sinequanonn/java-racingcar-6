package racingcar.utils;

import racingcar.exception.ErrorMessage;

import java.util.Arrays;
import java.util.List;

public class InputConverter {
    private static final String DELIMITER_COMMA = ",";

    public static List<String> convertStrToList(String input) {
        return Arrays.stream(input.split(DELIMITER_COMMA))
                .map(String::trim)
                .toList();
    }

    public static int convertStrToInt(String input) {
        try {
            int count = Integer.parseInt(input);
            validate(count);
            return count;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    private static void validate(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }
}
