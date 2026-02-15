package com.example.fly;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * ThreadAdapter - RecyclerView adapter for displaying threads
 */
public class ThreadAdapter extends RecyclerView.Adapter<ThreadAdapter.ThreadViewHolder> {

    private List<Thread> threadList;
    private OnThreadClickListener listener;

    /**
     * Interface for thread click callbacks
     */
    public interface OnThreadClickListener {
        void onThreadClick(Thread thread);
        void onLikeClick(Thread thread, int position);
        void onReplyClick(Thread thread);
    }

    /**
     * Constructor
     */
    public ThreadAdapter(List<Thread> threadList, OnThreadClickListener listener) {
        this.threadList = threadList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ThreadViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_thread, parent, false);
        return new ThreadViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ThreadViewHolder holder, int position) {
        Thread thread = threadList.get(position);
        holder.bind(thread, position);
    }

    @Override
    public int getItemCount() {
        return threadList != null ? threadList.size() : 0;
    }

    /**
     * Update the thread list
     */
    public void updateThreads(List<Thread> newThreads) {
        this.threadList = newThreads;
        notifyDataSetChanged();
    }

    /**
     * ViewHolder for thread items
     */
    class ThreadViewHolder extends RecyclerView.ViewHolder {

        private TextView tvAuthorName;
        private TextView tvTimeAgo;
        private TextView tvTitle;
        private TextView tvContent;
        private TextView tvLikesCount;
        private TextView tvRepliesCount;
        private ImageButton btnLike;
        private ImageButton btnReply;

        public ThreadViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAuthorName = itemView.findViewById(R.id.tv_author_name);
            tvTimeAgo = itemView.findViewById(R.id.tv_time_ago);
            tvTitle = itemView.findViewById(R.id.tv_thread_title);
            tvContent = itemView.findViewById(R.id.tv_thread_content);
            tvLikesCount = itemView.findViewById(R.id.tv_likes_count);
            tvRepliesCount = itemView.findViewById(R.id.tv_replies_count);
            btnLike = itemView.findViewById(R.id.btn_like);
            btnReply = itemView.findViewById(R.id.btn_reply);
        }

        public void bind(Thread thread, int position) {
            tvAuthorName.setText(thread.getAuthorName());
            tvTimeAgo.setText(thread.getTimeAgo());
            tvTitle.setText(thread.getTitle());
            tvContent.setText(thread.getContent());
            tvLikesCount.setText(String.valueOf(thread.getLikesCount()));
            tvRepliesCount.setText(String.valueOf(thread.getRepliesCount()));

            // Update like button appearance based on like state
            btnLike.setSelected(thread.isLikedByUser());

            // Item click listener
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onThreadClick(thread);
                }
            });

            // Like button click listener
            btnLike.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onLikeClick(thread, position);
                }
            });

            // Reply button click listener
            btnReply.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onReplyClick(thread);
                }
            });
        }
    }
}

