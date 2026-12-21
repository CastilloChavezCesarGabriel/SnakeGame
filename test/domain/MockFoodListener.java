package domain;

import static org.junit.jupiter.api.Assertions.fail;

public final class MockFoodListener implements FoodListener {
    @Override
    public void onEat() {
        fail("An unexpected meal arrived");
    }
}