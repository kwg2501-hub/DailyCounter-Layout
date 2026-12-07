package com.dailycounter.app;
import android.content.*;import android.database.*;import android.database.sqlite.*;import java.time.*;import java.util.*;
class Store extends SQLiteOpenHelper {
 Store(Context c){super(c,"counts.db",null,1);} public void onCreate(SQLiteDatabase d){d.execSQL("CREATE TABLE events(id INTEGER PRIMARY KEY, day TEXT NOT NULL, time TEXT NOT NULL)");d.execSQL("CREATE INDEX day_idx ON events(day)");} public void onUpgrade(SQLiteDatabase d,int a,int b){}
 void add(){LocalDateTime n=LocalDateTime.now();ContentValues v=new ContentValues();v.put("day",n.toLocalDate().toString());v.put("time",n.toLocalTime().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")));getWritableDatabase().insertOrThrow("events",null,v);}
 void undo(){getWritableDatabase().execSQL("DELETE FROM events WHERE id=(SELECT MAX(id) FROM events WHERE day=?)",new Object[]{LocalDate.now().toString()});}
 ArrayList<String> times(LocalDate day){ArrayList<String> a=new ArrayList<>();try(Cursor c=getReadableDatabase().rawQuery("SELECT time FROM events WHERE day=? ORDER BY time ASC, id ASC",new String[]{day.toString()})){while(c.moveToNext())a.add(c.getString(0));}return a;}
 int count(LocalDate day){try(Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM events WHERE day=?",new String[]{day.toString()})){c.moveToFirst();return c.getInt(0);}}
}
