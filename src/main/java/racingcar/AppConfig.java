package racingcar;

import racingcar.controller.CarRacingController;
import racingcar.domain.CarRepository;
import racingcar.domain.NumberGenerator;
import racingcar.service.CarRacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class AppConfig {
    private InputView inputView;
    private OutputView outputView;
    private CarRacingController carRacingController;
    private CarRacingService carRacingService;

    public InputView inputView() {
        if (inputView == null) {
            inputView = new InputView();
        }
        return inputView;
    }

    public OutputView outputView() {
        if (outputView == null) {
            outputView = new OutputView();
        }
        return outputView;
    }

    public CarRacingController carRacingController() {
        if (carRacingController == null) {
            carRacingController = new CarRacingController(inputView(), outputView(), carRacingService());
        }
        return carRacingController;
    }

    public CarRacingService carRacingService() {
        if (carRacingService == null) {
            carRacingService = new CarRacingService(
                    new CarRepository(),
                    new NumberGenerator()
            );
        }
        return carRacingService;
    }

}
