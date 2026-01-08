package racingcar.domain;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class CarRepository {
    private List<Car> cars;

    public void init(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> findAll() {
        return cars;
    }
}
