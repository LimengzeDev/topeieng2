package com.tpln.classwork.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class HomeworkAdapter extends Adapter<MHolder> {

    static class MHolder extends ViewHolder {
        public MHolder(@NonNull View view) {
        }
    }

    public int getItemCount() {
        return 0;
    }

    public void onBindViewHolder(@NonNull MHolder mHolder, int i) {
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return null;
    }
}