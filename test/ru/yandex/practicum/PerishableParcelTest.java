package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelTest {

    private final PerishableParcel parcel = new PerishableParcel("пирог", 2, "addr", 5, 3);

    @Test
    void notExpiredBeforeDeadline() {
        assertFalse(parcel.isExpired(6));
    }

    @Test
    void expiredAfterDeadline() {
        assertTrue(parcel.isExpired(20));
    }

    @Test
    void notExpiredOnBoundary() {
        assertFalse(parcel.isExpired(8));
    }

    @Test
    void expiredOneDayAfterBoundary() {
        assertTrue(parcel.isExpired(9));
    }
}