package com.example.hotel;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private HotelDbHelper db;
    private LinearLayout roomsContainer;
    private TextView tvCountFree;
    private TextView tvCountBooked;
    private TextView tvCountOccupied;
    private TextView tvActiveFilter;
    private TextView[] filterButtons;

    private int activeFilterIndex = 0;
    private String searchQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new HotelDbHelper(this);
        roomsContainer = findViewById(R.id.roomsContainer);
        tvCountFree = findViewById(R.id.tvCountFree);
        tvCountBooked = findViewById(R.id.tvCountBooked);
        tvCountOccupied = findViewById(R.id.tvCountOccupied);
        tvActiveFilter = findViewById(R.id.tvActiveFilter);

        TextView tvVersionBadge = findViewById(R.id.tvVersionBadge);
        tvVersionBadge.setText("v" + BuildConfig.VERSION_NAME + " · " + BuildConfig.ENV_NAME);

        EditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s == null ? "" : s.toString().trim().toLowerCase(Locale.ROOT);
                renderRooms();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        findViewById(R.id.btnAddRoom).setOnClickListener(v -> showAddRoomDialog());

        filterButtons = new TextView[]{
                findViewById(R.id.btnFilterAll),
                findViewById(R.id.btnFilterFree),
                findViewById(R.id.btnFilterBooked),
                findViewById(R.id.btnFilterOccupied)
        };

        for (int i = 0; i < filterButtons.length; i++) {
            final int idx = i;
            filterButtons[i].setOnClickListener(v -> {
                activeFilterIndex = idx;
                Telemetry.logEvent(this, "filter_selected", HotelLogic.filterTitle(idx));
                renderRooms();
            });
        }

        renderRooms();
    }

    private void renderRooms() {
        List<Room> allRooms = db.getAllRooms();
        tvCountFree.setText(String.valueOf(HotelLogic.countByStatus(allRooms, HotelLogic.STATUS_FREE)));
        tvCountBooked.setText(String.valueOf(HotelLogic.countByStatus(allRooms, HotelLogic.STATUS_BOOKED)));
        tvCountOccupied.setText(String.valueOf(HotelLogic.countByStatus(allRooms, HotelLogic.STATUS_OCCUPIED)));

        for (int i = 0; i < filterButtons.length; i++) {
            boolean active = (i == activeFilterIndex);
            filterButtons[i].setBackgroundResource(active ? R.drawable.bg_chip_active : R.drawable.bg_chip_idle);
            filterButtons[i].setTextColor(active ? Color.WHITE : Color.parseColor("#14532D"));
        }

        tvActiveFilter.setText("Раздел: " + HotelLogic.filterTitle(activeFilterIndex));
        roomsContainer.removeAllViews();

        LayoutInflater inflater = LayoutInflater.from(this);
        int shown = 0;
        for (Room room : allRooms) {
            if (!matchesFilter(room) || !matchesSearch(room)) {
                continue;
            }
            shown++;
            View card = inflater.inflate(R.layout.item_room, roomsContainer, false);
            bindRoomCard(card, room);
            roomsContainer.addView(card);
        }

        if (shown == 0) {
            TextView empty = new TextView(this);
            empty.setText(R.string.empty_list);
            empty.setTextColor(Color.parseColor("#14532D"));
            empty.setPadding(16, 24, 16, 24);
            roomsContainer.addView(empty);
        }
    }

    private boolean matchesFilter(Room room) {
        if (activeFilterIndex == 1) {
            return HotelLogic.STATUS_FREE.equals(room.status);
        }
        if (activeFilterIndex == 2) {
            return HotelLogic.STATUS_BOOKED.equals(room.status);
        }
        if (activeFilterIndex == 3) {
            return HotelLogic.STATUS_OCCUPIED.equals(room.status);
        }
        return true;
    }

    private boolean matchesSearch(Room room) {
        if (searchQuery.isEmpty()) {
            return true;
        }
        return String.valueOf(room.number).contains(searchQuery)
                || room.guestName.toLowerCase(Locale.ROOT).contains(searchQuery)
                || room.category.toLowerCase(Locale.ROOT).contains(searchQuery)
                || room.phone.toLowerCase(Locale.ROOT).contains(searchQuery);
    }

    private void bindRoomCard(View card, Room room) {
        TextView tvTitle = card.findViewById(R.id.tvRoomTitle);
        TextView tvPrice = card.findViewById(R.id.tvRoomPrice);
        TextView tvStatus = card.findViewById(R.id.tvRoomStatus);
        TextView tvGuest = card.findViewById(R.id.tvGuestDetails);
        TextView btnSecondary = card.findViewById(R.id.btnActionSecondary);
        TextView btnPrimary = card.findViewById(R.id.btnActionPrimary);
        LinearLayout.LayoutParams primaryLp = (LinearLayout.LayoutParams) btnPrimary.getLayoutParams();

        tvTitle.setText("№ " + room.number + " · " + room.category);
        tvPrice.setText(HotelLogic.formatTenge(room.pricePerNight) + " / ночь");
        tvStatus.setText(HotelLogic.statusTitle(room.status));

        String noteLine = room.note.isEmpty() ? "" : "\nЗаметка: " + room.note;

        if (HotelLogic.STATUS_FREE.equals(room.status)) {
            tvStatus.setBackgroundResource(R.drawable.bg_pill_free);
            tvStatus.setTextColor(Color.parseColor("#365314"));
            tvGuest.setText("Номер свободен — готов к бронированию или заселению.");
            btnSecondary.setVisibility(View.VISIBLE);
            primaryLp.setMarginStart(dp(8));
            btnSecondary.setText(R.string.action_book);
            btnSecondary.setOnClickListener(v -> showGuestDialog(room, HotelLogic.STATUS_BOOKED));
            btnPrimary.setText(R.string.action_checkin);
            btnPrimary.setOnClickListener(v -> showGuestDialog(room, HotelLogic.STATUS_OCCUPIED));
        } else if (HotelLogic.STATUS_BOOKED.equals(room.status)) {
            tvStatus.setBackgroundResource(R.drawable.bg_pill_booked);
            tvStatus.setTextColor(Color.parseColor("#713F12"));
            tvGuest.setText("Бронь: " + room.guestName
                    + (room.phone.isEmpty() ? "" : " (" + room.phone + ")")
                    + "\nДаты: " + room.dates + " · Итого: " + HotelLogic.formatTenge(room.totalPrice())
                    + noteLine);
            btnSecondary.setVisibility(View.VISIBLE);
            primaryLp.setMarginStart(dp(8));
            btnSecondary.setText(R.string.action_cancel_booking);
            btnSecondary.setOnClickListener(v -> {
                db.freeRoom(room.number);
                Telemetry.logEvent(this, "booking_cancelled", "room_" + room.number);
                renderRooms();
            });
            btnPrimary.setText(R.string.action_checkin);
            btnPrimary.setOnClickListener(v -> {
                db.checkInBooked(room.number);
                Telemetry.logEvent(this, "guest_checked_in", "room_" + room.number);
                renderRooms();
            });
        } else {
            tvStatus.setBackgroundResource(R.drawable.bg_pill_occupied);
            tvStatus.setTextColor(Color.WHITE);
            tvGuest.setText("Гость сейчас: " + room.guestName
                    + (room.phone.isEmpty() ? "" : " (" + room.phone + ")")
                    + "\nДаты: " + room.dates + " · Итого: " + HotelLogic.formatTenge(room.totalPrice())
                    + noteLine);
            btnSecondary.setVisibility(View.GONE);
            primaryLp.setMarginStart(0);
            btnPrimary.setText(R.string.action_checkout);
            btnPrimary.setOnClickListener(v -> {
                db.freeRoom(room.number);
                Telemetry.logEvent(this, "guest_checked_out", "room_" + room.number);
                renderRooms();
            });
        }
        btnPrimary.setLayoutParams(primaryLp);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void showGuestDialog(Room room, String targetStatus) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_guest, null);
        EditText etName = view.findViewById(R.id.etGuestName);
        EditText etPhone = view.findViewById(R.id.etGuestPhone);
        EditText etDates = view.findViewById(R.id.etDates);
        EditText etNights = view.findViewById(R.id.etNights);
        EditText etNote = view.findViewById(R.id.etNote);
        etDates.setText("17.12 - 19.12");

        String title = HotelLogic.STATUS_BOOKED.equals(targetStatus)
                ? "Бронь номера № " + room.number
                : "Заселение в номер № " + room.number;

        new AlertDialog.Builder(this)
                .setTitle(title)
                .setView(view)
                .setPositiveButton("Сохранить", (d, w) -> {
                    String guest = HotelLogic.normalizeGuestName(etName.getText().toString());
                    if (guest.isEmpty()) {
                        Toast.makeText(this, "Введите имя гостя", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    int nights = 1;
                    try {
                        nights = Math.max(1, Integer.parseInt(etNights.getText().toString().trim()));
                    } catch (NumberFormatException ignored) {
                    }
                    db.updateGuest(room.number, targetStatus, guest,
                            etPhone.getText().toString(), etDates.getText().toString(),
                            nights, etNote.getText().toString());
                    Telemetry.logEvent(this, "room_saved", room.number + ":" + targetStatus);
                    renderRooms();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void showAddRoomDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_room, null);
        EditText etNum = view.findViewById(R.id.etRoomNumber);
        EditText etCat = view.findViewById(R.id.etRoomCategory);
        EditText etPrice = view.findViewById(R.id.etRoomPrice);

        new AlertDialog.Builder(this)
                .setTitle("Добавить номер в базу")
                .setView(view)
                .setPositiveButton("Добавить", (d, w) -> {
                    try {
                        int num = Integer.parseInt(etNum.getText().toString().trim());
                        int price = Integer.parseInt(etPrice.getText().toString().trim());
                        String cat = etCat.getText().toString().trim();
                        if (cat.isEmpty()) {
                            cat = "Стандарт";
                        }
                        if (db.addRoom(num, cat, price)) {
                            Telemetry.logEvent(this, "room_added", "room_" + num);
                            renderRooms();
                        } else {
                            Toast.makeText(this, "Номер уже существует", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Проверьте номер и цену", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
}
