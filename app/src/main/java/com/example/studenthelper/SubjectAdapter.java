package com.example.studenthelper;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studenthelper.data.Subject;

import java.util.ArrayList;
import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {

    private List<Subject> subjects = new ArrayList<>();
    private final OnSubjectClickListener listener;
    private final OnSubjectMenuClickListener menuListener;

    public interface OnSubjectClickListener {
        void onSubjectClick(Subject subject);
    }

    public interface OnSubjectMenuClickListener {
        void onEdit(Subject subject);
        void onDelete(Subject subject);
    }

    public SubjectAdapter(OnSubjectClickListener listener, OnSubjectMenuClickListener menuListener) {
        this.listener = listener;
        this.menuListener = menuListener;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        Subject subject = subjects.get(position);
        holder.nameTextView.setText(subject.getName());
        holder.expertiseValTextView.setText(subject.getExpertise() + "%");
        holder.progressBar.setProgress(subject.getExpertise());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSubjectClick(subject);
            }
        });

        holder.menuButton.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(v.getContext(), holder.menuButton);
            popupMenu.inflate(R.menu.subject_popup_menu);
            popupMenu.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.popup_edit) {
                    if (menuListener != null) {
                        menuListener.onEdit(subject);
                    }
                    return true;
                } else if (itemId == R.id.popup_delete) {
                    if (menuListener != null) {
                        menuListener.onDelete(subject);
                    }
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });
    }

    @Override
    public int getItemCount() {
        return subjects.size();
    }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView;
        TextView expertiseValTextView;
        ProgressBar progressBar;
        ImageButton menuButton;

        public SubjectViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.text_subject_name);
            expertiseValTextView = itemView.findViewById(R.id.text_subject_expertise_val);
            progressBar = itemView.findViewById(R.id.progress_subject_expertise);
            menuButton = itemView.findViewById(R.id.button_subject_menu);
        }
    }
}
