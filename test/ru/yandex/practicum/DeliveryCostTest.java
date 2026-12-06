package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryCostTest {

    @Test
    void standardCost() {
        assertEquals(20, new StandardParcel("a", 10, "addr", 1).calculateDeliveryCost());
    }

    @Test
    void fragileCost() {
        assertEquals(20, new FragileParcel("a", 5, "addr", 1).calculateDeliveryCost());
    }

    @Test
    void perishableCost() {
        assertEquals(21, new PerishableParcel("a", 7, "addr", 1, 3).calculateDeliveryCost());
    }

    @Test
    void zeroWeightCostIsZero() {
        assertEquals(0, new StandardParcel("a", 0, "addr", 1).calculateDeliveryCost());
    }
}