package com.x7tt.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.Gravity;
import android.widget.*;
import java.io.InputStream;

public class MainActivity extends Activity {
    int BG = Color.rgb(12,12,14);
    int PANEL = Color.rgb(25,25,29);
    int RED = Color.rgb(225,28,45);

    LinearLayout root;
    SharedPreferences prefs;
    ImageView avatar;

    String username;
    String bio;
    String photo;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("x7profile", MODE_PRIVATE);
        username = prefs.getString("username", "x7can");
        bio = prefs.getString("bio", "X7 TT kullanıcısı");
        photo = prefs.getString("photo", "");
        startActivity(new Intent(this, VoiceRoomsActivity.class));
        finish();
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    Button button(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(RED));
        return b;
    }

    void start(String subtitle) {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(20,18,20,15);
        root.setBackgroundColor(BG);
        setContentView(root);

        root.addView(text("X7 TT",27,Color.WHITE,true));
        root.addView(text(subtitle,13,RED,true));

        TextView line = text("━━━━━━━━━━━━━━━━━━━━",12,RED,true);
        root.addView(line);
    }

    void showFeed() {
        start("KEŞFET • KISA VİDEOLAR");

        root.addView(text("X7 TT'ye hoş geldin",21,Color.WHITE,true));
        root.addView(text("Videoları keşfet ve topluluğa katıl.",
            14,Color.LTGRAY,false));

        LinearLayout video = new LinearLayout(this);
        video.setOrientation(1);
        video.setGravity(Gravity.CENTER);
        video.setBackground(shape(PANEL,24));

        TextView play = text("▶",60,RED,true);
        video.addView(play);
        video.addView(text("VİDEO ALANI",18,Color.WHITE,true));
        video.addView(text("Henüz video paylaşılmadı.",
            13,Color.LTGRAY,false));

        root.addView(video,new LinearLayout.LayoutParams(-1,0,1));

        addNavigation();
    }

    void addNavigation() {
        LinearLayout nav = new LinearLayout(this);
        nav.setBackground(shape(PANEL,18));
        nav.setGravity(Gravity.CENTER);

        String[] labels = {"Ana Sayfa","Keşfet","＋ Yükle","Profil"};

        for (String label : labels) {
            TextView item = text(label,12,Color.WHITE,true);
            item.setGravity(Gravity.CENTER);
            item.setPadding(5,17,5,17);
            nav.addView(item,new LinearLayout.LayoutParams(0,-2,1));

            item.setOnClickListener(v -> {
                if(label.equals("Profil")) showProfile();
                else if(label.contains("Yükle"))
                    Toast.makeText(this,
                        "Video yükleme sonraki aşamada eklenecek.",
                        Toast.LENGTH_SHORT).show();
                else showFeed();
            });
        }

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.topMargin = 10;
        root.addView(nav,p);
    }

    void showProfile() {
        start("KULLANICI PROFİLİ");

        avatar = new ImageView(this);
        avatar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        avatar.setBackground(shape(PANEL,100));
        avatar.setClipToOutline(true);

        if(!photo.isEmpty()) {
            try {
                InputStream in = getContentResolver()
                    .openInputStream(Uri.parse(photo));
                Bitmap bitmap = BitmapFactory.decodeStream(in);
                if(in != null) in.close();
                avatar.setImageBitmap(bitmap);
            } catch(Exception e) {}
        }

        LinearLayout.LayoutParams ap =
            new LinearLayout.LayoutParams(120,120);
        ap.gravity = Gravity.CENTER;
        ap.topMargin = 20;
        root.addView(avatar,ap);

        Button pp = button("📷 Profil Fotoğrafı Seç");
        pp.setOnClickListener(v -> choosePhoto());
        root.addView(pp);

        TextView name = text("@"+username,23,Color.WHITE,true);
        name.setGravity(Gravity.CENTER);
        root.addView(name);

        TextView description = text(bio,14,Color.LTGRAY,false);
        description.setGravity(Gravity.CENTER);
        root.addView(description);

        Button edit = button("✏️ Profili Düzenle");
        edit.setOnClickListener(v -> editProfile());
        root.addView(edit);

        Button back = button("Ana Sayfa");
        back.setOnClickListener(v -> showFeed());
        root.addView(back);
    }

    void choosePhoto() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent,100);
    }

    @Override
    protected void onActivityResult(int requestCode,int resultCode,
                                    Intent data) {
        super.onActivityResult(requestCode,resultCode,data);

        if(requestCode == 100 && resultCode == RESULT_OK
                && data != null) {
            Uri uri = data.getData();
            try {
                getContentResolver().takePersistableUriPermission(
                    uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);
            } catch(Exception e) {}

            photo = uri.toString();
            prefs.edit().putString("photo",photo).apply();
            showProfile();
        }
    }

    void editProfile() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(20,10,20,10);
        layout.setBackgroundColor(BG);

        EditText user = new EditText(this);
        user.setSingleLine(true);
        user.setText(username);
        user.setHint("Kullanıcı adı");
        user.setTextColor(Color.WHITE);
        layout.addView(user);

        EditText biography = new EditText(this);
        biography.setText(bio);
        biography.setHint("Biyografi");
        biography.setTextColor(Color.WHITE);
        layout.addView(biography);

        new android.app.AlertDialog.Builder(this)
            .setTitle("Profili Düzenle")
            .setView(layout)
            .setPositiveButton("Kaydet",(d,w) -> {
                String u = user.getText().toString().trim();
                String b = biography.getText().toString().trim();

                if(!u.isEmpty()) username = u;
                bio = b;

                prefs.edit()
                    .putString("username",username)
                    .putString("bio",bio)
                    .apply();

                showProfile();
            })
            .setNegativeButton("İptal",null)
            .show();
    }
}
