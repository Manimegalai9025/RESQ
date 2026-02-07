package com.example.RESQ;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String TAG = "DatabaseHelper";
    private static final String DATABASE_NAME = "bloodlink.db";
    private static final int DATABASE_VERSION = 3; // INCREASED VERSION

    // ========== TABLES ==========
    private static final String TABLE_USERS = "users";
    private static final String TABLE_REQUESTS = "blood_requests";
    private static final String TABLE_DONORS = "donors";

    // ========== USERS TABLE COLUMNS ==========
    private static final String COL_ID = "id";
    private static final String COL_EMAIL = "email";
    private static final String COL_PASSWORD = "password";
    private static final String COL_NAME = "name";
    private static final String COL_PHONE = "phone";
    private static final String COL_ROLE = "role"; // "donor" or "hospital"

    // ========== BLOOD REQUESTS TABLE COLUMNS ==========
    private static final String COL_REQ_ID = "id";
    private static final String COL_HOSPITAL_NAME = "hospital_name";
    private static final String COL_BLOOD_NEEDED = "blood_needed";
    private static final String COL_LOCATION = "location";
    private static final String COL_CONTACT = "contact";
    private static final String COL_URGENCY = "urgency";
    private static final String COL_DATE = "date"; // ADDED THIS

    // ========== DONORS TABLE COLUMNS ==========
    private static final String COL_DONOR_ID = "id";
    private static final String COL_DONOR_USER_ID = "user_id";
    private static final String COL_DONOR_BLOOD_GROUP = "blood_group";
    private static final String COL_DONOR_AGE = "age";
    private static final String COL_DONOR_WEIGHT = "weight";
    private static final String COL_DONOR_CITY = "city";
    private static final String COL_DONOR_ELIGIBLE = "eligible";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users Table
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COL_PASSWORD + " TEXT NOT NULL, " +
                COL_NAME + " TEXT NOT NULL, " +
                COL_PHONE + " TEXT NOT NULL, " +
                COL_ROLE + " TEXT NOT NULL)";
        db.execSQL(createUsersTable);
        Log.d(TAG, "✓ Users table created");

        // Create Blood Requests Table (WITH DATE COLUMN)
        String createRequestsTable = "CREATE TABLE " + TABLE_REQUESTS + " (" +
                COL_REQ_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_HOSPITAL_NAME + " TEXT, " +
                COL_BLOOD_NEEDED + " TEXT, " +
                COL_LOCATION + " TEXT, " +
                COL_CONTACT + " TEXT, " +
                COL_URGENCY + " TEXT, " +
                COL_DATE + " INTEGER)"; // TIMESTAMP
        db.execSQL(createRequestsTable);
        Log.d(TAG, "✓ Blood requests table created");

        // Create Donors Table
        String createDonorsTable = "CREATE TABLE " + TABLE_DONORS + " (" +
                COL_DONOR_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DONOR_USER_ID + " INTEGER, " +
                COL_DONOR_BLOOD_GROUP + " TEXT, " +
                COL_DONOR_AGE + " INTEGER, " +
                COL_DONOR_WEIGHT + " REAL, " +
                COL_DONOR_CITY + " TEXT, " +
                COL_DONOR_ELIGIBLE + " TEXT, " +
                "FOREIGN KEY(" + COL_DONOR_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COL_ID + "))";
        db.execSQL(createDonorsTable);
        Log.d(TAG, "✓ Donors table created");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REQUESTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DONORS);
        Log.d(TAG, "Database upgraded, tables recreated");
        onCreate(db);
    }

    // ========== USER OPERATIONS ==========

    public boolean registerUser(String email, String password, String name, String phone, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD, password);
        values.put(COL_NAME, name);
        values.put(COL_PHONE, phone);
        values.put(COL_ROLE, role);

        long result = db.insert(TABLE_USERS, null, values);
        if (result != -1) {
            Log.d(TAG, "✓ User registered: " + email + " | Role: " + role);
        } else {
            Log.e(TAG, "✗ Registration failed: " + email);
        }
        return result != -1;
    }

    public boolean loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_ID, COL_EMAIL, COL_PASSWORD, COL_ROLE},
                COL_EMAIL + "=? AND " + COL_PASSWORD + "=?",
                new String[]{email, password},
                null, null, null);

        boolean exists = cursor.getCount() > 0;
        if (exists) {
            cursor.moveToFirst();
            String role = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROLE));
            Log.d(TAG, "✓ Login success: " + email + " | Role: " + role);
        } else {
            Log.e(TAG, "✗ Login failed: " + email);
        }
        cursor.close();
        return exists;
    }

    public String getUserRole(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_ROLE},
                COL_EMAIL + "=?",
                new String[]{email},
                null, null, null);

        String role = null;
        if (cursor.moveToFirst()) {
            role = cursor.getString(0);
            Log.d(TAG, "✓ Role for " + email + ": " + role);
        }
        cursor.close();
        return role;
    }

    public boolean emailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_ID},
                COL_EMAIL + "=?",
                new String[]{email},
                null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public String getUserName(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_NAME},
                COL_EMAIL + "=?",
                new String[]{email},
                null, null, null);

        String name = "";
        if (cursor.moveToFirst()) {
            name = cursor.getString(0);
        }
        cursor.close();
        return name;
    }

    // ========== BLOOD REQUEST OPERATIONS ==========

    public boolean addBloodRequest(String hospital, String blood, String location,
                                   String contact, String urgency) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_HOSPITAL_NAME, hospital);
        cv.put(COL_BLOOD_NEEDED, blood);
        cv.put(COL_LOCATION, location);
        cv.put(COL_CONTACT, contact);
        cv.put(COL_URGENCY, urgency);
        cv.put(COL_DATE, System.currentTimeMillis()); // CURRENT TIMESTAMP

        long result = db.insert(TABLE_REQUESTS, null, cv);
        Log.d(TAG, result != -1 ? "✓ Request added" : "✗ Request failed");
        return result != -1;
    }

    public Cursor getAllBloodRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_REQUESTS + " ORDER BY " + COL_DATE + " DESC", null);
    }

    public Cursor getUrgentRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_REQUESTS +
                        " WHERE " + COL_URGENCY + " IN ('Critical', 'Urgent') " +
                        "ORDER BY " + COL_DATE + " DESC",
                null
        );
    }

    // ========== DONOR OPERATIONS ==========

    public long addDonor(String name, String phone, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_PHONE, phone);
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD, "default123");
        values.put(COL_ROLE, "donor");

        long result = db.insert(TABLE_USERS, null, values);
        Log.d(TAG, result != -1 ? "✓ Donor added" : "✗ Donor failed");
        return result;
    }

    // ========== DEBUG METHOD ==========

    public void printAllUsers() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS, null);
        Log.d(TAG, "========== ALL USERS ==========");
        Log.d(TAG, "Total: " + cursor.getCount());
        if (cursor.moveToFirst()) {
            do {
                String email = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String role = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROLE));
                Log.d(TAG, name + " | " + email + " | " + role);
            } while (cursor.moveToNext());
        }
        Log.d(TAG, "==============================");
        cursor.close();
    }
}