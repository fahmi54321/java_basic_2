package com.example.java;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.bumptech.glide.RequestManager;
import com.example.java.Adapter.MoviesAdapter;
import com.example.java.Adapter.MoviesLoadStateAdapter;
import com.example.java.databinding.ActivityMainBinding;
import com.example.java.utils.GridSpace;
import com.example.java.utils.MovieComparator;
import com.example.java.viewmodel.MovieViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private MoviesAdapter moviesAdapter;
    private ActivityMainBinding binding;
    private MovieViewModel viewModel;

    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Inject
    RequestManager requestManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        moviesAdapter = new MoviesAdapter(new MovieComparator(), requestManager);

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        // init recycler view and adapter
        initRecyclerViewAndAdapter();


        // subscribe to paging data
        Disposable disposable = viewModel.moviePagingDataFlowable
                .subscribe(moviePagingData -> {
                    moviesAdapter.submitData(getLifecycle(), moviePagingData);
                });

        compositeDisposable.add(disposable);

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        compositeDisposable.clear();
    }


    private void initRecyclerViewAndAdapter(){
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        binding.recyclerview.setLayoutManager(gridLayoutManager);

        binding.recyclerview.addItemDecoration(new GridSpace(2,20,true));

        binding.recyclerview.setAdapter(
                moviesAdapter.withLoadStateFooter(
                        new MoviesLoadStateAdapter(view -> {
                            moviesAdapter.retry();
                        })
                )
        );

        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                return moviesAdapter.getItemViewType(position) == MoviesAdapter.loadingItem? 1: 2;
            }
        });
    }
}