package com.vetdeft.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class LocalStore extends SQLiteOpenHelper {
    public LocalStore(Context context) { super(context, "vetdeft_local.db", null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE appointments (_id INTEGER PRIMARY KEY AUTOINCREMENT, customer TEXT NOT NULL, pet TEXT NOT NULL, when_text TEXT NOT NULL, reason TEXT, status TEXT NOT NULL DEFAULT 'Scheduled')");
        db.execSQL("CREATE TABLE entries (_id INTEGER PRIMARY KEY AUTOINCREMENT, kind TEXT NOT NULL, name TEXT NOT NULL, detail TEXT)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { }
    public long addAppointment(String customer, String pet, String when, String reason) {
        ContentValues v = new ContentValues(); v.put("customer", customer); v.put("pet", pet);
        v.put("when_text", when); v.put("reason", reason); v.put("status", "Scheduled");
        return getWritableDatabase().insert("appointments", null, v);
    }
    public List<String> appointments() {
        List<String> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery("SELECT customer,pet,when_text,reason,status FROM appointments ORDER BY _id DESC", null)) {
            while (c.moveToNext()) out.add(c.getString(1) + " • " + c.getString(0) + "\n" + c.getString(2) + " • " + c.getString(4) + (c.getString(3).isEmpty() ? "" : "\n" + c.getString(3)));
        }
        return out;
    }
    public long addEntry(String kind, String name, String detail) {
        ContentValues v = new ContentValues(); v.put("kind", kind); v.put("name", name); v.put("detail", detail);
        return getWritableDatabase().insert("entries", null, v);
    }
    public List<String> entries(String kind) {
        List<String> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery("SELECT name,detail FROM entries WHERE kind=? ORDER BY _id DESC", new String[]{kind})) {
            while (c.moveToNext()) out.add(c.getString(0) + (c.getString(1).isEmpty() ? "" : "\n" + c.getString(1)));
        }
        return out;
    }
}
