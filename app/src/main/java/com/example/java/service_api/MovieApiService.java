package com.example.java.service_api;

import com.example.java.model.Result;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MovieApiService {
    @GET("movie/popular")
    Call<Result> getPopularMovie(
            @Query("api_key") String apiKey
    );
}
