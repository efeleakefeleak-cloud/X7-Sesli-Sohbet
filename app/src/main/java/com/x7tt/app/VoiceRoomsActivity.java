package com.x7tt.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class VoiceRoomsActivity extends Activity {

    int bg = Color.rgb(12,12,14);
    int panel = Color.rgb(25,25,29);
    int red = Color.rgb(225,28,45);
    LinearLayout root;

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(22);
        return d;
    }

    TextView text(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    Button button(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(red));
        return b;
    }

    public void onCreate(Bundle b) {
        super.onCreate(b);
        showRooms();
    }

    void showRooms() {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(20,25,20,20);
        root.setBackgroundColor(bg);

        setContentView(root);

        root.addView(text("X7 SESLİ SOHBET",26,Color.WHITE));
        root.addView(text("CANLI SOHBET ODALARI",14,red));

        Button create = button("＋ YENİ ODA OLUŞTUR");
        create.setOnClickListener(v -> createRoom());
        root.addView(create);

        addRoom("X7 Genel Sohbet","Herkese açık oda");
        addRoom("X7 Muhabbet","Sohbet ve arkadaşlık");
        addRoom("X7 VIP Lounge","Özel sohbet odası");

        Button back = button("GERİ DÖN");
        back.setOnClickListener(v -> finish());
        root.addView(back);
    }

    void addRoom(String name, String info) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(1);
        card.setPadding(16,16,16,16);
        card.setBackground(shape(panel));

        TextView title = text("🎙️ " + name,19,Color.WHITE);
        title.setTypeface(null,Typeface.BOLD);
        card.addView(title);
        card.addView(text(info,13,Color.LTGRAY));

        Button join = button("Odaya Katıl");
        join.setOnClickListener(v ->
            Toast.makeText(this,
                "Ses sunucusu bağlantısı sonraki aşamada kurulacak.",
                Toast.LENGTH_LONG).show());

        card.addView(join);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.topMargin = 15;
        root.addView(card,p);
    }

    void createRoom() {
        EditText input = new EditText(this);
        input.setHint("Oda adı");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);

        new android.app.AlertDialog.Builder(this)
            .setTitle("Yeni X7 Odası")
            .setView(input)
            .setPositiveButton("Oluştur",(d,w) -> {
                String name = input.getText().toString().trim();
                if(!name.isEmpty()) {
                    addRoom(name,"Yeni oluşturulan oda");
                }
            })
            .setNegativeButton("İptal",null)
            .show();
    }
}
