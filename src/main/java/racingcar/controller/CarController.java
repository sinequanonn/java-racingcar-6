package racingcar.controller;

import racingcar.service.CarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class CarController {
    private InputView inputView;
    private OutputView outputView;
    private CarService carService;

    public CarController(InputView inputView, OutputView outputView, CarService carService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.carService = carService;
    }

    public void startRace() {
        String carNames = inputView.printInputCarNameMessage();
        
        String repeatNumber = inputView.printTrialMessage();
    }
}
