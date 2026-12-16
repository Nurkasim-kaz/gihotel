package com.example.hotel;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class HotelLogicTest {

    @Test
    public void calculateTotalPriceNormal() {
        assertEquals(45000, HotelLogic.calculateTotalPrice(15000, 3));
    }

    @Test
    public void calculateTotalPriceInvalidInput() {
        assertEquals(0, HotelLogic.calculateTotalPrice(15000, 0));
        assertEquals(0, HotelLogic.calculateTotalPrice(-5000, 2));
    }

    @Test
    public void formatTengeSpacing() {
        assertEquals("24 000 \u20B8", HotelLogic.formatTenge(24000));
    }

    @Test
    public void normalizeGuestNameTrimsSpaces() {
        assertEquals("Айдос Серіков", HotelLogic.normalizeGuestName("  Айдос   Серіков  "));
        assertEquals("", HotelLogic.normalizeGuestName(null));
    }

    @Test
    public void countByStatusMatchesRooms() {
        List<Room> sample = Arrays.asList(
                new Room(101, "Стандарт", 15000, HotelLogic.STATUS_OCCUPIED, "Айдос", "", "17.12", 2, ""),
                new Room(102, "Стандарт", 15000, HotelLogic.STATUS_BOOKED, "Алина", "", "18.12", 1, ""),
                new Room(103, "Стандарт", 15000, HotelLogic.STATUS_FREE, "", "", "", 0, "")
        );
        assertEquals(1, HotelLogic.countByStatus(sample, HotelLogic.STATUS_FREE));
        assertEquals(1, HotelLogic.countByStatus(sample, HotelLogic.STATUS_BOOKED));
        assertEquals(1, HotelLogic.countByStatus(sample, HotelLogic.STATUS_OCCUPIED));
    }

    @Test
    public void statusTitlesAreReadable() {
        assertEquals("Свободен", HotelLogic.statusTitle(HotelLogic.STATUS_FREE));
        assertEquals("В броне", HotelLogic.statusTitle(HotelLogic.STATUS_BOOKED));
        assertEquals("Гость сейчас", HotelLogic.statusTitle(HotelLogic.STATUS_OCCUPIED));
    }

    @Test
    public void filterTitleCoversAllButtons() {
        assertEquals("Все номера", HotelLogic.filterTitle(0));
        assertEquals("Свободные", HotelLogic.filterTitle(1));
        assertEquals("В броне", HotelLogic.filterTitle(2));
        assertEquals("Гости сейчас", HotelLogic.filterTitle(3));
        assertEquals("Все номера", HotelLogic.filterTitle(99));
    }
}
