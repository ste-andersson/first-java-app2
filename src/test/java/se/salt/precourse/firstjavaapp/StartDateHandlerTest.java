package se.salt.precourse.firstjavaapp;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class StartDateHandlerTest {

    @Test
    void returns2ForDateTwoDaysInTheFuture() {
        LocalDate twoDaysInTheFuture = LocalDate.now().plusDays(2);
        long two = new StartDateHandler().daysToCourseStart(twoDaysInTheFuture.toString());

        assertEquals(2, two);
    }

    @Test
    void returnsTrueForValidDateInDateHasOnlyNumbers() {
    String date = "2026-02-16";
    boolean dateCheck = new StartDateHandler().dateHasOnlyNumbers(date);

    assertEquals(true, dateCheck);
    }

    @Test
    void returnsFalseForInvalidDateInDateHasOnlyNumbers() {
        String date = "2026-0B-16";
        boolean dateCheck = new StartDateHandler().dateHasOnlyNumbers(date);

        assertEquals(false, dateCheck);
    }

}