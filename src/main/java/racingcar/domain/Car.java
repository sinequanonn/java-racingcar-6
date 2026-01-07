package racingcar.domain;

public class Car {
    private String name;
    private int move;

    public Car(String name) {
        this.name = name;
        this.move = 0;
    }

    public void addMove() {
        move += 1;
    }
}
