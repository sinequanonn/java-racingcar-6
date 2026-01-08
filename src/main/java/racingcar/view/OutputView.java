package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String STATUS_FORMAT = "%s : %s\n";
    public static final String DASH = "-";
    public static final String WINNER_FORMAT = "최종 우승자 : %s";

    public void printError(String message) {
        System.out.println(message);
    }

    public void printRacingStatus(List<Car> cars) {
        for (Car car : cars) {
            System.out.printf(STATUS_FORMAT, car.getName(), DASH.repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public void printWinners(List<String> winners) {
        System.out.printf(WINNER_FORMAT, String.join(", ", winners));
    }
}
