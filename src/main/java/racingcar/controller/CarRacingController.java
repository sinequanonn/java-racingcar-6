package racingcar.controller;

import racingcar.domain.Car;
import racingcar.service.CarRacingService;
import racingcar.utils.InputConverter;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class CarRacingController {
    private final InputView inputView;
    private final OutputView outputView;
    private final CarRacingService carRacingService;

    public CarRacingController(InputView inputView, OutputView outputView, CarRacingService carRacingService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.carRacingService = carRacingService;
    }

    public void run() {
        initCar();
        processCarRacing();
        printWinner();
    }

    private void printWinner() {
        List<String> winners = carRacingService.findWinner();
        outputView.printWinners(winners);
    }

    private void processCarRacing() {
        int count = InputConverter.convertStrToInt(inputView.inputTrialCount());

        outputView.printResultMessage();
        for (int i = 0; i < count; i++) {
            carRacingService.race();
            outputView.printRacingStatus(carRacingService.findAll());
        }
    }

    private void initCar() {
        List<String> names = InputConverter.convertStrToList(inputView.inputCarNames());
        carRacingService.saveCars(names);
    }
}
