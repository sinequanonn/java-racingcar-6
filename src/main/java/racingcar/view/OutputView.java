package racingcar.view;

public class OutputView {
    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";

    public OutputView() {
    }

    public void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public void printWinners() {
        System.out.println(WINNER_MESSAGE);
    }
}
