package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.CarRepository;
import racingcar.domain.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class CarRacingService {
    private final CarRepository carRepository;
    private final NumberGenerator generator;

    public CarRacingService(CarRepository carRepository, NumberGenerator generator) {
        this.carRepository = carRepository;
        this.generator = generator;
    }

    public void saveCars(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        carRepository.init(cars);
    }

    public void race() {
        List<Car> cars = carRepository.findAll();
        for (Car car : cars) {
            car.move(generator.generate());
        }
    }

    public List<Car> findAll() {
        return carRepository.findAll();
    }

    public List<String> findWinner() {
        List<Car> cars = carRepository.findAll();
        int max = cars.stream()
                .mapToInt(car -> car.getPosition())
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .toList();
    }
}
