package com.example.hotel;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

public final class HotelLogic {
    public static final String STATUS_FREE = "FREE";
    public static final String STATUS_BOOKED = "BOOKED";
    public static final String STATUS_OCCUPIED = "OCCUPIED";

    private static final String[] FILTER_LABELS = {
            "Все номера",
            "Свободные",
            "В броне",
            "Гости сейчас"
    };

    private HotelLogic() {
    }

    public static int calculateTotalPrice(int pricePerNight, int nights) {
        if (pricePerNight <= 0 || nights <= 0) {
            return 0;
        }
        return pricePerNight * nights;
    }

    public static String formatTenge(int amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setGroupingSeparator(' ');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return df.format(Math.max(0, amount)) + " \u20B8";
    }

    public static String normalizeGuestName(String raw) {
        if (raw == null) {
            return "";
        }
        return raw.trim().replaceAll("\\s+", " ");
    }

    public static String statusTitle(String status) {
        if (STATUS_OCCUPIED.equals(status)) {
            return "Гость сейчас";
        }
        if (STATUS_BOOKED.equals(status)) {
            return "В броне";
        }
        return "Свободен";
    }

    public static String filterTitle(int index) {
        if (index < 0 || index >= FILTER_LABELS.length) {
            return FILTER_LABELS[0];
        }
        return FILTER_LABELS[index];
    }

    public static int countByStatus(List<Room> rooms, String status) {
        if (rooms == null || status == null) {
            return 0;
        }
        int count = 0;
        for (Room room : rooms) {
            if (status.equals(room.status)) {
                count++;
            }
        }
        return count;
    }
}
