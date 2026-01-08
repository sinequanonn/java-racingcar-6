package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String INPUT_CAR_NAME = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String INPUT_TRIAL_COUNT_MESSAGE = "시도할 회수는 몇회인가요?";

    public String inputCarNames() {
        System.out.println(INPUT_CAR_NAME);
        return Console.readLine();
    }

    public String inputTrialCount() {
        System.out.println(INPUT_TRIAL_COUNT_MESSAGE);
        return Console.readLine();
    }
}
