package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

public class AviaSoulsTest {
    AviaSouls souls = new AviaSouls();
    TicketTimeComparator timeComparator = new TicketTimeComparator();

    Ticket t1 = new Ticket("SVO", "LED", 3000, 10, 12); // 2 часа
    Ticket t2 = new Ticket("SVO", "LED", 2000, 11, 14); // 3 часа
    Ticket t3 = new Ticket("SVO", "LED", 5000, 15, 16); // 1 час
    Ticket t4 = new Ticket("DME", "LED", 4000, 12, 15); // 3 часа
    Ticket t5 = new Ticket("SVO", "LED", 2500, 18, 21); // 3 часа

    @BeforeEach
    void setup() {
        souls.add(t1);
        souls.add(t2);
        souls.add(t3);
        souls.add(t4);
        souls.add(t5);
    }

    @Test
    void shouldSearchAndSortByPrice() {
        // Обычный поиск (Comparable - по цене)
        // Ожидаем t2 (2000), t5 (2500), t1 (3000), t3 (5000)
        Ticket[] expected = {t2, t5, t1, t3};
        Ticket[] actual = souls.search("SVO", "LED");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchAndSortByTime() {
        // Поиск с компаратором времени
        // Ожидаем t3 (1ч), t1 (2ч), t2 (3ч), t5 (3ч)
        Ticket[] expected = {t3, t1, t2, t5};
        Ticket[] actual = souls.searchAndSortBy("SVO", "LED", timeComparator);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldReturnEmptyIfNotFound() {
        // Поиск несуществующего маршрута
        Ticket[] expected = {};
        Ticket[] actual = souls.search("LED", "SVO");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldReturnOneTicket() {
        // Поиск, где только один билет
        Ticket[] expected = {t4};
        Ticket[] actual = souls.search("DME", "LED");

        Assertions.assertArrayEquals(expected, actual);
    }
}