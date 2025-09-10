package com.example.java.api;

import static com.example.java.utils.Utils.API_KEY;
import static com.example.java.utils.Utils.BASE_URL;

import com.example.java.model.MovieResponse;

import io.reactivex.rxjava3.core.Single;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Query;

public class ApiClient {

    public static ApiInterface apiInterface;

    // Retrofit Intance
    public static ApiInterface getApiInterface(){
        if(apiInterface == null){
            OkHttpClient.Builder client = getBuilder();

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client.build())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
                    .build();

            apiInterface = retrofit.create(ApiInterface.class);
        }

        return apiInterface;
    }

    private static OkHttpClient.Builder getBuilder() {
        OkHttpClient.Builder client = new OkHttpClient.Builder();

        client.addInterceptor(chain -> {
            Request original = chain.request();
            HttpUrl originalHttpUrl = original.url();

            HttpUrl url = originalHttpUrl.newBuilder()
                    .addQueryParameter("api_key",API_KEY)
                    .build();

            Request.Builder requestBuilder = original.newBuilder()
                    .url(url);
            Request request = requestBuilder.build();
            return chain.proceed(request);
        });
        return client;
    }

    public interface ApiInterface {
        @GET("movie/popular")
        Single<MovieResponse> getMoviesByPage(
                @Query("page") Integer page
        );
    }
}

/**
 Oke, saya jelaskan detail kode `ApiClient` ini 👇

 ---

 ### 📦 Package & Import

 ```java
 import static com.example.java.utils.Utils.API_KEY;
 import static com.example.java.utils.Utils.BASE_URL;
 ```

 → Mengambil **konstanta** `API_KEY` dan `BASE_URL` dari `Utils`. Biasanya `BASE_URL` = `https://api.themoviedb.org/3/` misalnya, dan `API_KEY` = API key TMDB.

 ---

 ### 📌 Class `ApiClient`

 Tujuannya: **membuat instance Retrofit** untuk memanggil API dengan OkHttp + RxJava3.

 ---

 ### 🔧 `getApiInterface()`

 ```java
 public ApiInterface getApiInterface(){
 if(apiInterface == null){
 OkHttpClient.Builder client = getBuilder();

 Retrofit retrofit = new Retrofit.Builder()
 .baseUrl(BASE_URL)
 .client(client.build())
 .addConverterFactory(GsonConverterFactory.create())
 .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
 .build();

 apiInterface = retrofit.create(ApiInterface.class);
 }
 return apiInterface;
 }
 ```

 * `apiInterface` dibuat **lazy** → hanya dibuat sekali (singleton).
 * `OkHttpClient` dipakai supaya setiap request otomatis disisipi `api_key`.
 * `GsonConverterFactory` → untuk parsing JSON ke model (`MovieResponse`).
 * `RxJava3CallAdapterFactory` → supaya API bisa mengembalikan tipe RxJava (`Single`, `Observable`, dll).

 ---

 ### 🔧 `getBuilder()`

 ```java
 private static OkHttpClient.Builder getBuilder() {
 OkHttpClient.Builder client = new OkHttpClient.Builder();

 client.addInterceptor(chain -> {
 Request original = chain.request();
 HttpUrl originalHttpUrl = original.url();

 HttpUrl url = originalHttpUrl.newBuilder()
 .addQueryParameter("api_key", API_KEY)
 .build();

 Request.Builder requestBuilder = original.newBuilder().url(url);
 Request request = requestBuilder.build();
 return chain.proceed(request);
 });
 return client;
 }
 ```

 ➡️ Intinya: **Interceptor** dipakai untuk menambahkan query parameter `api_key` ke **setiap request** secara otomatis.
 Contoh:

 * Request awal: `https://api.themoviedb.org/3/movie/popular?page=1`
 * Setelah interceptor → `https://api.themoviedb.org/3/movie/popular?page=1&api_key=xxxx`

 👉 Jadi kamu tidak perlu menambahkan API key manual di setiap pemanggilan.

 ---

 ### 🔧 `ApiInterface`

 ```java
 public interface ApiInterface {
@GET("movie/popular")
Single<MovieResponse> getMoviesByPage(
@Query("page") Integer page,
@Query("api_key") String apiKey
);
}
 ```

 * Retrofit akan membuat implementasi otomatis dari interface ini.
 * `@GET("movie/popular")` → endpoint TMDB.
 * `@Query("page")` → parameter `page`.
 * `@Query("api_key")` → API key.

 ⚠️ Tapi, karena interceptor **sudah otomatis menambahkan `api_key`**, sebenarnya parameter `@Query("api_key")` di sini **tidak perlu lagi**. Bisa dihapus untuk menghindari duplikasi.

 ---

 ### 📌 Contoh Pemanggilan

 ```java
 ApiClient apiClient = new ApiClient();
 apiClient.getApiInterface()
 .getMoviesByPage(1, API_KEY) // API_KEY ini redundant, bisa dihapus
 .subscribe(movieResponse -> {
 // sukses
 Log.d("API", "Total results: " + movieResponse.getTotalResults());
 }, throwable -> {
 // error
 throwable.printStackTrace();
 });
 ```

 Kalau dihapus param `api_key`, cukup:

 ```java
 @GET("movie/popular")
 Single<MovieResponse> getMoviesByPage(
 @Query("page") Integer page
 );
 ```

 ---

 ### ⚡ Kesimpulan

  * `ApiClient` adalah wrapper Retrofit + OkHttp + RxJava3.
  * Semua request otomatis ditambahkan `api_key` oleh Interceptor.
  * `getApiInterface()` buat singleton Retrofit instance.
  * `ApiInterface` mendefinisikan endpoint API.
  * **Sebaiknya hapus `@Query("api_key")` dari interface** karena sudah ditangani di interceptor.

 ---

 👉 Mau saya bikinkan versi **refactor lebih clean** (hapus duplikasi `api_key`, pakai singleton yang thread-safe) biar kodenya lebih rapih?

 */
