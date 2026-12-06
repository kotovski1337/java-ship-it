package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.*;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {

    @Test
    void addsParcelWithinLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        assertTrue(box.addParcel(new StandardParcel("a", 5, "addr", 1)));
        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    void rejectsParcelOverLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        assertFalse(box.addParcel(new StandardParcel("a", 11, "addr", 1)));
        assertTrue(box.getAllParcels().isEmpty());
    }

    @Test
    void acceptsParcelExactlyAtLimit() {
        ParcelBox<FragileParcel> box = new ParcelBox<>(10);
        assertTrue(box.addParcel(new FragileParcel("a", 10, "addr", 1)));
    }

    @Test
    void rejectsSecondParcelWhenTotalExceeds() {
        ParcelBox<PerishableParcel> box = new ParcelBox<>(10);
        box.addParcel(new PerishableParcel("a", 6, "addr", 1, 2));
        assertFalse(box.addParcel(new PerishableParcel("b", 5, "addr", 1, 2)));
        assertEquals(1, box.getAllParcels().size());
    }
}