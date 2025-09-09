package com.example.java.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

import kotlinx.serialization.Serializable;


public class Result {
    @SerializedName("page")
    @Expose
    private Integer page;
    @SerializedName("total_pages")
    @Expose
    private Integer totalPages;
    @SerializedName("total_results")
    @Expose
    private Integer totalResults;
    @SerializedName("results")
    @Expose
    private List<Movie> results = null;

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Integer getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(Integer totalResults) {
        this.totalResults = totalResults;
    }

    public List<Movie> getResults() {
        return results;
    }

    public void setResults(List<Movie> results) {
        this.results = results;
    }

    public Result() {
    }

    /**

     Oke, saya jelaskan ya 👇

     Kode yang kamu tulis itu biasanya ada di **Gson** (library untuk JSON di Java).
     Contohnya:

     ```java
     @SerializedName("page")
     @Expose
     private Integer page;
     ```

     🔎 Fungsi anotasi:

     1. **@SerializedName("page")**

      * Menentukan nama field JSON yang harus dipetakan ke variabel Java.
      * Misalnya JSON:

     ```json
     { "page": 5 }
     ```

     akan otomatis diisi ke variabel `page` di Java.
      * Kalau nama field JSON beda dengan variabel, ini penting banget.

     ```java
     @SerializedName("total_pages")
     private Integer totalPages;
     ```

     2. **@Expose**

      * Digunakan kalau kamu ingin **mengontrol field mana yang di-serialize / deserialize** saat konversi JSON ↔ Java object.
      * Tapi efeknya baru muncul **kalau Gson dibuat dengan pengaturan `excludeFieldsWithoutExposeAnnotation()`**.
     Contoh:

     ```java
     Gson gson = new GsonBuilder()
     .excludeFieldsWithoutExposeAnnotation()
     .create();
     ```
      * Artinya: hanya field yang ada `@Expose` yang akan diproses.
      * Kalau tidak pakai `.excludeFieldsWithoutExposeAnnotation()`, anotasi `@Expose` sebenarnya **tidak ada efeknya**.

     ⚡ Singkatnya:

      * `@SerializedName` → mapping nama JSON ke variabel Java.
      * `@Expose` → filter, dipakai kalau kamu ingin hanya field tertentu yang diproses Gson (serialize/deserialize).

     ---

     Mau saya bikinkan contoh **praktis** JSON parse dengan/ tanpa `@Expose`, biar kelihatan perbedaan hasilnya?


     */
}
