package com.captainrex.todolist;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.CheckBox;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskAdapter extends
        RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private final ArrayList<Task> taskList;
    private final OnTaskActionListener listener;

    public TaskAdapter(ArrayList<Task> taskList,
                       OnTaskActionListener listener) {

        this.taskList = taskList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.task, parent, false);

        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull TaskViewHolder holder, int position) {

        Task task = taskList.get(position);

        holder.checkBoxTask.setOnCheckedChangeListener(null);

        holder.checkBoxTask.setText(task.getTaskName());

        holder.checkBoxTask.setChecked(task.isCompleted());

        updateStrikeThrough(
                holder.checkBoxTask, task.isCompleted());

        holder.checkBoxTask.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    task.setCompleted(isChecked);

                    updateStrikeThrough(
                            holder.checkBoxTask, isChecked);

                    if (listener != null) {

                        int currentPosition =
                                holder.getAdapterPosition();

                        if (currentPosition !=
                                RecyclerView.NO_POSITION) {

                            listener.onTaskStatusChanger(
                                    currentPosition, isChecked);
                        }
                    }
                });

        holder.btnDelete.setOnClickListener(v -> {

            int currentPosition = holder.getAdapterPosition();

            if (listener != null &&
                    currentPosition != RecyclerView.NO_POSITION) {

                listener.onTaskDelete(currentPosition);
            }
        });

        holder.btnEdit.setOnClickListener(v -> {

            int currentPosition = holder.getAdapterPosition();

            if (listener != null &&
                    currentPosition != RecyclerView.NO_POSITION) {

                listener.onTaskEdit(currentPosition);
            }
        });
    }

    private void updateStrikeThrough(
            CheckBox checkBox, boolean completed) {

        if (completed) {

            checkBox.setPaintFlags(
                    checkBox.getPaintFlags()
                            | Paint.STRIKE_THRU_TEXT_FLAG);

        } else {

            checkBox.setPaintFlags(
                    checkBox.getPaintFlags()
                            & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }
    }

    @Override
    public int getItemCount() {

        return taskList.size();
    }

    public interface OnTaskActionListener {

        void onTaskDelete(int position);

        void onTaskStatusChanger(
                int position, boolean isChecked);

        void onTaskEdit(int position);
    }

    public static class TaskViewHolder
            extends RecyclerView.ViewHolder {

        CheckBox checkBoxTask;
        View btnEdit;
        View btnDelete;

        public TaskViewHolder(@NonNull View itemView) {

            super(itemView);

            checkBoxTask =
                    itemView.findViewById(R.id.checkBoxTask);

            btnEdit =
                    itemView.findViewById(R.id.buttonEdit);

            btnDelete =
                    itemView.findViewById(R.id.btnDelete);
        }
    }
}
