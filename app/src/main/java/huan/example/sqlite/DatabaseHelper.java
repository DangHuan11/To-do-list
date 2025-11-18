package huan.example.sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "ghichu.db"; // tên database mới
    private static final int DB_VERSION = 1;
    private static final String TABLE_NAME = "ghichu"; // table "ghi chú của tôi"
    private static final String COL_ID = "id";
    private static final String COL_TEXT = "text";
    private static final String COL_STATUS = "status"; // 0 = chưa xong, 1 = hoàn thành

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TEXT + " TEXT, " +
                COL_STATUS + " INTEGER DEFAULT 0)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void addGhiChu(String text) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TEXT, text);
        values.put(COL_STATUS, 0);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    public ArrayList<GhiChu> getAllGhiChu() {
        ArrayList<GhiChu> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, new String[]{COL_ID, COL_TEXT, COL_STATUS},
                null, null, null, null, COL_ID + " DESC");
        if(cursor.moveToFirst()){
            do{
                int id = cursor.getInt(0);
                String text = cursor.getString(1);
                int status = cursor.getInt(2);
                list.add(new GhiChu(id, text, status));
            }while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public void updateGhiChu(int id, String text) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TEXT, text);
        db.update(TABLE_NAME, values, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void updateStatus(int id, int status) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_STATUS, status);
        db.update(TABLE_NAME, values, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void deleteGhiChu(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_NAME, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
}
