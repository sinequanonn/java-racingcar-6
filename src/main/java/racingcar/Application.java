package racingcar;

import racingcar.controller.CarController;
import racingcar.domain.RandomNumberGenerator;
import racingcar.service.CarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        CarService carService = new CarService(new RandomNumberGenerator());
        CarController carController = new CarController(inputView, outputView, carService);

        carController.startRace();
    }
}
