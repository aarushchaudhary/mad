package com.captainrex.todolist;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recview;
    FloatingActionButton addTask;

    ArrayList<Task> taskList;
    TaskAdapter adapter;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.addtask), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        databaseHelper = new DatabaseHelper(this);

        recview = findViewById(R.id.recview);
        addTask = findViewById(R.id.addTask);

        taskList = new ArrayList<>();

        adapter = new TaskAdapter(taskList,
                new TaskAdapter.OnTaskActionListener() {

                    @Override
                    public void onTaskDelete(int position) {

                        Task task = taskList.get(position);

                        databaseHelper.deleteTask(task.getId());

                        loadTasks();

                        Toast.makeText(MainActivity.this,
                                "Task deleted",
                                Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onTaskStatusChanger(
                            int position, boolean isChecked) {

                        Task task = taskList.get(position);

                        task.setCompleted(isChecked);

                        databaseHelper.updateTaskStatus(
                                task.getId(), isChecked);
                    }

                    @Override
                    public void onTaskEdit(int position) {

                        Task task = taskList.get(position);

                        showEditTaskDialog(task);
                    }
                });

        recview.setLayoutManager(
                new LinearLayoutManager(this));

        recview.setAdapter(adapter);

        addTask.setOnClickListener(v ->
                showAddTaskDialog());

        loadTasks();
    }

    private void loadTasks() {

        taskList.clear();

        Cursor cursor = databaseHelper.getAllTasks();

        if (cursor != null) {

            while (cursor.moveToNext()) {

                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COLUMN_ID));

                String taskName = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COLUMN_TASK));

                boolean completed = cursor.getInt(
                        cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COLUMN_STATUS)) == 1;

                taskList.add(
                        new Task(id, taskName, completed));
            }

            cursor.close();
        }

        adapter.notifyDataSetChanged();
    }

    private void showAddTaskDialog() {

        View view = LayoutInflater.from(this).inflate(
                R.layout.dialog_add_task, null);

        EditText taskEnter =
                view.findViewById(R.id.taskenter);

        taskEnter.setText("");

        new AlertDialog.Builder(this)
                .setTitle("Add New Task")
                .setView(view)
                .setPositiveButton("Add", (dialog, which) -> {

                    String taskName = taskEnter.getText()
                            .toString().trim();

                    if (!taskName.isEmpty()) {

                        databaseHelper.addTask(taskName);

                        loadTasks();

                    } else {

                        Toast.makeText(this,
                                "Task cannot be empty",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditTaskDialog(Task task) {

        View view = LayoutInflater.from(this).inflate(
                R.layout.dialog_add_task, null);

        EditText taskEnter =
                view.findViewById(R.id.taskenter);

        taskEnter.setText(task.getTaskName());

        new AlertDialog.Builder(this)
                .setTitle("Edit Task")
                .setView(view)
                .setPositiveButton("Update", (dialog, which) -> {

                    String newName = taskEnter.getText()
                            .toString().trim();

                    if (!newName.isEmpty()) {

                        databaseHelper.updateTaskName(
                                task.getId(), newName);

                        loadTasks();

                    } else {

                        Toast.makeText(this,
                                "Task name cannot be empty",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    protected void onDestroy() {

        databaseHelper.close();

        super.onDestroy();
    }
}
