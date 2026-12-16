package com.example.hotel;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class HotelDbHelper extends SQLiteOpenHelper {
    public static final int DATABASE_VERSION = 2;
    public static final String TABLE_ROOMS = "rooms";

    public HotelDbHelper(Context context) {
        super(context, BuildConfig.DB_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_ROOMS + " ("
                + "room_number INTEGER PRIMARY KEY, "
                + "category TEXT NOT NULL, "
                + "price_per_night INTEGER NOT NULL, "
                + "status TEXT NOT NULL, "
                + "guest_name TEXT NOT NULL DEFAULT '', "
                + "phone TEXT NOT NULL DEFAULT '', "
                + "dates TEXT NOT NULL DEFAULT '', "
                + "nights INTEGER NOT NULL DEFAULT 0, "
                + "note TEXT NOT NULL DEFAULT ''"
                + ")");
        seedInitialRooms(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_ROOMS + " ADD COLUMN note TEXT NOT NULL DEFAULT ''");
        }
    }

    private void seedInitialRooms(SQLiteDatabase db) {
        insertRoom(db, 101, "Стандарт", 15000, HotelLogic.STATUS_OCCUPIED,
                "Айдос Серіков", "+7 701 555 1010", "16.12 - 19.12", 3, "Завтрак включён");
        insertRoom(db, 102, "Стандарт", 15000, HotelLogic.STATUS_BOOKED,
                "Алина Нұрлан", "+7 707 234 5678", "18.12 - 20.12", 2, "Ранний заезд");
        insertRoom(db, 103, "Стандарт", 15000, HotelLogic.STATUS_FREE,
                "", "", "", 0, "");
        insertRoom(db, 201, "Комфорт", 24000, HotelLogic.STATUS_OCCUPIED,
                "Дамир Қасымов", "+7 777 808 2020", "17.12 - 18.12", 1, "");
        insertRoom(db, 202, "Комфорт", 24000, HotelLogic.STATUS_FREE,
                "", "", "", 0, "");
        insertRoom(db, 301, "Люкс", 40000, HotelLogic.STATUS_BOOKED,
                "Мадина Ерлан", "+7 705 999 3010", "19.12 - 22.12", 3, "Вид на сад");
    }

    private void insertRoom(SQLiteDatabase db, int number, String category, int price,
                            String status, String guest, String phone, String dates,
                            int nights, String note) {
        ContentValues cv = new ContentValues();
        cv.put("room_number", number);
        cv.put("category", category);
        cv.put("price_per_night", price);
        cv.put("status", status);
        cv.put("guest_name", guest);
        cv.put("phone", phone);
        cv.put("dates", dates);
        cv.put("nights", nights);
        cv.put("note", note);
        db.insert(TABLE_ROOMS, null, cv);
    }

    public List<Room> getAllRooms() {
        List<Room> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor c = db.query(TABLE_ROOMS, null, null, null, null, null, "room_number ASC")) {
            int noteIdx = c.getColumnIndex("note");
            while (c.moveToNext()) {
                result.add(new Room(
                        c.getInt(c.getColumnIndexOrThrow("room_number")),
                        c.getString(c.getColumnIndexOrThrow("category")),
                        c.getInt(c.getColumnIndexOrThrow("price_per_night")),
                        c.getString(c.getColumnIndexOrThrow("status")),
                        c.getString(c.getColumnIndexOrThrow("guest_name")),
                        c.getString(c.getColumnIndexOrThrow("phone")),
                        c.getString(c.getColumnIndexOrThrow("dates")),
                        c.getInt(c.getColumnIndexOrThrow("nights")),
                        noteIdx >= 0 ? c.getString(noteIdx) : ""
                ));
            }
        }
        return result;
    }

    public boolean addRoom(int roomNumber, String category, int pricePerNight) {
        ContentValues cv = new ContentValues();
        cv.put("room_number", roomNumber);
        cv.put("category", category);
        cv.put("price_per_night", Math.max(1000, pricePerNight));
        cv.put("status", HotelLogic.STATUS_FREE);
        cv.put("guest_name", "");
        cv.put("phone", "");
        cv.put("dates", "");
        cv.put("nights", 0);
        cv.put("note", "");
        long rowId = getWritableDatabase().insertWithOnConflict(
                TABLE_ROOMS, null, cv, SQLiteDatabase.CONFLICT_IGNORE);
        return rowId != -1;
    }

    public void updateGuest(int roomNumber, String status, String guestName,
                            String phone, String dates, int nights, String note) {
        ContentValues cv = new ContentValues();
        cv.put("status", status);
        cv.put("guest_name", HotelLogic.normalizeGuestName(guestName));
        cv.put("phone", phone == null ? "" : phone.trim());
        cv.put("dates", dates == null ? "" : dates.trim());
        cv.put("nights", Math.max(0, nights));
        cv.put("note", note == null ? "" : note.trim());
        getWritableDatabase().update(TABLE_ROOMS, cv, "room_number = ?",
                new String[]{String.valueOf(roomNumber)});
    }

    public void checkInBooked(int roomNumber) {
        ContentValues cv = new ContentValues();
        cv.put("status", HotelLogic.STATUS_OCCUPIED);
        getWritableDatabase().update(TABLE_ROOMS, cv, "room_number = ?",
                new String[]{String.valueOf(roomNumber)});
    }

    public void freeRoom(int roomNumber) {
        updateGuest(roomNumber, HotelLogic.STATUS_FREE, "", "", "", 0, "");
    }
}
