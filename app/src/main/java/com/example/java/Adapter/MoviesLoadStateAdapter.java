package com.example.java.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.paging.LoadState;
import androidx.paging.LoadStateAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.java.R;
import com.example.java.databinding.LoadStateItemBinding;

public class MoviesLoadStateAdapter extends LoadStateAdapter<MoviesLoadStateAdapter.LoadViewHolder> {

    private View.OnClickListener retryCallback;

    public MoviesLoadStateAdapter(View.OnClickListener retryCallback) {
        this.retryCallback = retryCallback;
    }

    public void setRetryCallback(View.OnClickListener retryCallback) {
        this.retryCallback = retryCallback;
    }

    @Override
    public void onBindViewHolder(@NonNull LoadViewHolder loadViewHolder, @NonNull LoadState loadState) {
        loadViewHolder.bind(loadState);
    }

    @NonNull
    @Override
    public LoadViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, @NonNull LoadState loadState) {
        return new LoadViewHolder(viewGroup, retryCallback);
    }

    public static class LoadViewHolder extends RecyclerView.ViewHolder{
        private ProgressBar progressBar;
        private TextView errorMsg;
        private Button retry;

        public LoadViewHolder(@NonNull ViewGroup parent, @NonNull View.OnClickListener retryCallback) {
            super(LayoutInflater.from(parent.getContext()).inflate(
                    R.layout.load_state_item,
                    parent,
                    false
            ));

            LoadStateItemBinding binding = LoadStateItemBinding.bind(itemView);
            progressBar = binding.progressBar;
            errorMsg = binding.errorMsg;
            retry = binding.retryButton;
            retry.setOnClickListener(retryCallback);
        }

        public void bind(LoadState loadState){
            if(loadState instanceof LoadState.Error){
                LoadState.Error loadStateError = (LoadState.Error) loadState;
                errorMsg.setText(loadStateError.getError().getLocalizedMessage());
            }
            progressBar.setVisibility(
                    loadState instanceof LoadState.Loading ? View.VISIBLE : View.GONE
            );
            retry.setVisibility(
                    loadState instanceof LoadState.Error ? View.VISIBLE : View.GONE
            );
            errorMsg.setVisibility(
                    loadState instanceof LoadState.Error ? View.VISIBLE : View.GONE
            );
        }
    }
}
