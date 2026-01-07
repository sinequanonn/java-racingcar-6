package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.RandomNumberGenerator;

import java.util.List;

public class CarService {
    private RandomNumberGenerator generator;
    private List<Car> cars;

    public CarService(RandomNumberGenerator generator) {
        this.generator = generator;
    }
}
