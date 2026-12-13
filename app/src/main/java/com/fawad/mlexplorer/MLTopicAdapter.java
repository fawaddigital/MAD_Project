package com.fawad.mlexplorer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MLTopicAdapter extends RecyclerView.Adapter<MLTopicAdapter.TopicViewHolder> {

    private List<MLTopic> topicList;
    private OnItemClickListener itemClickListener;
    private OnBookmarkClickListener bookmarkClickListener;
    private OnOverflowClickListener overflowClickListener;

    public interface OnItemClickListener {
        void onItemClick(MLTopic topic);
    }

    public interface OnBookmarkClickListener {
        void onBookmarkClick(MLTopic topic, int position);
    }

    public interface OnOverflowClickListener {
        void onOverflowClick(View anchorView, MLTopic topic, int position);
    }

    public MLTopicAdapter(List<MLTopic> topicList) {
        this.topicList = topicList;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public void setOnBookmarkClickListener(OnBookmarkClickListener listener) {
        this.bookmarkClickListener = listener;
    }

    public void setOnOverflowClickListener(OnOverflowClickListener listener) {
        this.overflowClickListener = listener;
    }

    public void updateList(List<MLTopic> newList) {
        this.topicList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ml_topic, parent, false);
        return new TopicViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        MLTopic topic = topicList.get(position);

        holder.tvTitle.setText(topic.getTitle());
        holder.tvCategory.setText(topic.getCategory());
        holder.tvDescription.setText(topic.getDescription());
        holder.tvDifficulty.setText(topic.getDifficulty());

        if (topic.isSaved()) {
            holder.ibBookmark.setImageResource(R.drawable.ic_bookmark_filled);
        } else {
            holder.ibBookmark.setImageResource(R.drawable.ic_bookmark_border);
        }

        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) {
                itemClickListener.onItemClick(topic);
            }
        });

        holder.ibBookmark.setOnClickListener(v -> {
            if (bookmarkClickListener != null) {
                int pos = holder.getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    bookmarkClickListener.onBookmarkClick(topic, pos);
                }
            }
        });

        holder.ibMoreOptions.setOnClickListener(v -> {
            if (overflowClickListener != null) {
                int pos = holder.getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    overflowClickListener.onOverflowClick(v, topic, pos);
                }
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            v.setTag(topic);
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return topicList != null ? topicList.size() : 0;
    }

    public static class TopicViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvCategory, tvDescription, tvDifficulty;
        ImageButton ibBookmark, ibMoreOptions;

        public TopicViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTopicTitle);
            tvCategory = itemView.findViewById(R.id.tvCategoryChip);
            tvDescription = itemView.findViewById(R.id.tvTopicDescription);
            tvDifficulty = itemView.findViewById(R.id.tvDifficultyBadge);
            ibBookmark = itemView.findViewById(R.id.ibBookmark);
            ibMoreOptions = itemView.findViewById(R.id.ibMoreOptions);
        }
    }
}
