package com.captainrex.crudsqlite;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etRoll, etName, etMarks;
    private TextView tvRecords;
    private StudentDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etRoll = findViewById(R.id.etRoll);
        etName = findViewById(R.id.etName);
        etMarks = findViewById(R.id.etMarks);
        tvRecords = findViewById(R.id.tvRecords);

        Button btnInsert = findViewById(R.id.btnInsert);
        Button btnView = findViewById(R.id.btnView);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new StudentDBHelper();

        btnInsert.setOnClickListener(v -> insertStudent());
        btnView.setOnClickListener(v -> viewStudents());
        btnUpdate.setOnClickListener(v -> updateStudent());
        btnDelete.setOnClickListener(v -> deleteStudent());

        viewStudents();
    }

    private void insertStudent() {
        String roll = etRoll.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String marksText = etMarks.getText().toString().trim();

        if (roll.isEmpty() || name.isEmpty() || marksText.isEmpty()) {
            showMessage("Please fill in all fields");
            return;
        }

        double marks;
        try {
            marks = Double.parseDouble(marksText);
            if (marks < 0 || marks > 100) {
                showMessage("Marks must be between 0 and 100");
                return;
            }
        } catch (NumberFormatException e) {
            showMessage("Enter valid marks");
            return;
        }

        ContentValues values = new ContentValues();
        values.put("roll", roll);
        values.put("name", name);
        values.put("marks", marks);

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        long result = db.insert("students", null, values);

        if (result == -1) {
            showMessage("Roll number already exists");
        } else {
            showMessage("Student inserted successfully");
            clearFields();
            viewStudents();
        }
    }

    private void viewStudents() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "students",
                new String[]{"roll", "name", "marks"},
                null, null, null, null,
                "roll ASC"
        );

        StringBuilder records = new StringBuilder();

        try {
            if (cursor.moveToFirst()) {
                do {
                    String roll = cursor.getString(
                            cursor.getColumnIndexOrThrow("roll"));
                    String name = cursor.getString(
                            cursor.getColumnIndexOrThrow("name"));
                    double marks = cursor.getDouble(
                            cursor.getColumnIndexOrThrow("marks"));

                    records.append("Roll Number: ")
                            .append(roll)
                            .append("\nName: ")
                            .append(name)
                            .append("\nMarks: ")
                            .append(marks)
                            .append("/100\n")
                            .append("-------------------------\n");
                } while (cursor.moveToNext());
            }
        } finally {
            cursor.close();
        }

        if (records.length() == 0) {
            tvRecords.setText("No student records found.");
        } else {
            tvRecords.setText(records.toString());
        }
    }

    private void updateStudent() {
        String roll = etRoll.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String marksText = etMarks.getText().toString().trim();

        if (roll.isEmpty() || name.isEmpty() || marksText.isEmpty()) {
            showMessage("Enter roll number, name and marks");
            return;
        }

        double marks;
        try {
            marks = Double.parseDouble(marksText);
            if (marks < 0 || marks > 100) {
                showMessage("Marks must be between 0 and 100");
                return;
            }
        } catch (NumberFormatException e) {
            showMessage("Enter valid marks");
            return;
        }

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("marks", marks);

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        int rows = db.update(
                "students",
                values,
                "roll = ?",
                new String[]{roll}
        );

        if (rows > 0) {
            showMessage("Student updated successfully");
            clearFields();
            viewStudents();
        } else {
            showMessage("Student roll number not found");
        }
    }

    private void deleteStudent() {
        String roll = etRoll.getText().toString().trim();

        if (roll.isEmpty()) {
            showMessage("Enter the roll number to delete");
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        int rows = db.delete(
                "students",
                "roll = ?",
                new String[]{roll}
        );

        if (rows > 0) {
            showMessage("Student deleted successfully");
            clearFields();
            viewStudents();
        } else {
            showMessage("Student roll number not found");
        }
    }

    private void clearFields() {
        etRoll.setText("");
        etName.setText("");
        etMarks.setText("");
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private class StudentDBHelper extends SQLiteOpenHelper {

        private static final String DATABASE_NAME = "StudentDB.db";
        private static final int DATABASE_VERSION = 1;

        StudentDBHelper() {
            super(MainActivity.this, DATABASE_NAME,
                    null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(
                    "CREATE TABLE students (" +
                            "roll TEXT PRIMARY KEY, " +
                            "name TEXT NOT NULL, " +
                            "marks REAL NOT NULL)"
            );
        }

        @Override
        public void onUpgrade(SQLiteDatabase db,
                              int oldVersion, int newVersion) {
            // Add database migration logic here when the schema changes.
        }
    }

    @Override
    protected void onDestroy() {
        if (dbHelper != null) {
            dbHelper.close();
        }
        super.onDestroy();
    }
}
