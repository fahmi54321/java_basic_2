package com.example.java.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.RequestManager;
import com.example.java.databinding.ItemMovieBinding;
import com.example.java.model.Movie;

import kotlin.coroutines.CoroutineContext;

public class MoviesAdapter extends PagingDataAdapter<Movie, MoviesAdapter.MovieViewHolder> {

    public static final int loadingItem = 0;
    public static final int movieItem = 0;

    RequestManager glide;

    public MoviesAdapter(@NonNull DiffUtil.ItemCallback<Movie> diffCallback, RequestManager glide) {
        super(diffCallback);
        this.glide = glide;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MovieViewHolder(ItemMovieBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        ));
    }

    @Override
    public int getItemViewType(int position) {
        return position == getItemCount()? movieItem: loadingItem;
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie currentMovie = getItem(position);

        if(currentMovie != null){
            glide.load("https://image.tmdb.org/t/p/w500/"+currentMovie.getPosterPath())
                    .into(holder.movieItemBinding.ivMovie);

            holder.movieItemBinding.tvTitle.setText(currentMovie.getTitle());
        }
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder{

        ItemMovieBinding movieItemBinding;

        public MovieViewHolder(@NonNull ItemMovieBinding binding) {
            super(binding.getRoot());

            this.movieItemBinding = binding;
        }
    }
}
