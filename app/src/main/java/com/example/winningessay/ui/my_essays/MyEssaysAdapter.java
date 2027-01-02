package com.example.winningessay.ui.my_essays;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.winningessay.R;
import com.example.winningessay.databinding.LayoutEssayItemBinding;
import com.example.winningessay.model.EssayItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MyEssaysAdapter extends RecyclerView.Adapter<MyEssaysAdapter.ViewHolder> {

    private List<EssayItem> essayItems;
    public interface OnEssayClickListener {
        void onEssayClick(EssayItem item);
    }
    private final OnEssayClickListener listener;

    public MyEssaysAdapter(List<EssayItem> essayItems, OnEssayClickListener listener) {
        this.essayItems = essayItems != null ? essayItems : new ArrayList<>();
        this.listener = listener;
    }

    public void setEssayItems(List<EssayItem> newItems) {
        this.essayItems = newItems;
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutEssayItemBinding binding = LayoutEssayItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MyEssaysAdapter.ViewHolder holder, int position) {
        EssayItem item = essayItems.get(position);
        holder.binding.authorNameEssayItem.setText(item.getAuthorName());
        holder.binding.writingPreviewEssayItem.setText(item.getWritingPreview());
        holder.binding.scoreLanguageEssayItem.setText(String.format(Locale.US, "%.1f", item.getLanguage()));
        holder.binding.scoreContentEssayItem.setText(String.format(Locale.US, "%.1f", item.getContent()));
        holder.binding.scoreGeneralEssayItem.setText(String.valueOf(item.getGeneral()));

        holder.binding.essayItemLayout.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEssayClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return essayItems == null ? 0 : essayItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final LayoutEssayItemBinding binding;
        public ViewHolder(@NonNull LayoutEssayItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
