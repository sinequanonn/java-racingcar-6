package racingcar;

import racingcar.controller.CarRacingController;

public class Application {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        CarRacingController carRacingController = appConfig.carRacingController();

        carRacingController.run();
    }
}
