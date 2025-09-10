package com.example.java.utils;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class GridSpace extends RecyclerView.ItemDecoration {

    private int spanCount;
    private int spacing;
    private boolean includeEdge;

    public GridSpace(int spanCount, int spacing, boolean includeEdge) {
        this.spanCount = spanCount;
        this.spacing = spacing;
        this.includeEdge = includeEdge;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        int positin = parent.getChildAdapterPosition(view); // item position
        int column = positin % spanCount; // item column

        if(includeEdge){
            outRect.left = spacing - column * spacing / spanCount; // spacing - column * ((1f / spanCount) * spacing)
            outRect.right = (column + 1) * spacing / spanCount; // (column + 1) * ((1f / spanCount) * spacing)

            if(positin < spanCount){ // top edge
                outRect.top = spacing;
            }
            outRect.bottom = spacing; // item bottom
        }else{
            outRect.left = column * spacing /  spanCount; // column * ((1f / spanCount) * spacing)
            outRect.right = spacing - (column + 1) * spacing / spanCount; // spacing - (column + 1) * ((1f /  spanCount) * spacing)
            if(positin >= spanCount){
                outRect.top = spacing; // item top
            }
        }
    }
}

/**
 Oke, saya jelaskan baris per baris ya 👇

 Kode kamu ini adalah **custom `ItemDecoration` untuk RecyclerView** supaya grid punya jarak antar item (spacing). Biasanya dipakai bersama `GridLayoutManager`.

 ---

 ### 📌 Struktur Kelas

 ```java
 public class GridSpace extends RecyclerView.ItemDecoration {
 private int spanCount;    // jumlah kolom
 private int spacing;      // jarak (px)
 private boolean includeEdge; // apakah kasih padding di tepi (edge) luar grid
 ```

 * `spanCount` → jumlah kolom di grid (misalnya 2 untuk 2 kolom).
 * `spacing` → jarak antar item (misalnya 16dp).
 * `includeEdge` → kalau `true`, ada jarak juga di sisi kiri/kanan paling luar grid.

 ---

 ### 📌 Konstruktor

 ```java
 public GridSpace(int spanCount, int spacing, boolean includeEdge) {
 this.spanCount = spanCount;
 this.spacing = spacing;
 this.includeEdge = includeEdge;
 }
 ```

 → Supaya kita bisa atur parameter saat dipakai:

 ```java
 recyclerView.addItemDecoration(new GridSpace(2, 16, true));
 ```

 Berarti grid 2 kolom, spacing 16px, dengan jarak di tepi.

 ---

 ### 📌 Fungsi Utama: `getItemOffsets`

 Method ini dipanggil untuk **set padding tiap item** (`outRect` adalah padding di sekitar item).

 ```java
 int positin = parent.getChildAdapterPosition(view); // posisi item
 int column = positin % spanCount; // hitung kolom berdasarkan posisinya
 ```

 * Misal ada 2 kolom:

 * item 0 → column 0
 * item 1 → column 1
 * item 2 → column 0
 * dst.

 ---

 #### ✅ Kalau `includeEdge == true`

 ```java
 outRect.left = spacing - column * spacing / spanCount;
 outRect.right = (column + 1) * spacing / spanCount;

 if (positin < spanCount) { // baris pertama
 outRect.top = spacing;
 }
 outRect.bottom = spacing;
 ```

 * Ada jarak di kiri/kanan grid (tepi ikut dikasih spacing).
 * Baris pertama juga dikasih `top` spacing.
 * Semua item dikasih `bottom` spacing.

 ---

 #### ✅ Kalau `includeEdge == false`

 ```java
 outRect.left = column * spacing / spanCount;
 outRect.right = spacing - (column + 1) * spacing / spanCount;

 if (positin >= spanCount) { // selain baris pertama
 outRect.top = spacing;
 }
 ```

 * Tepi grid **tidak dikasih jarak**.
 * Jadi spacing hanya di antara item, bukan di sisi luar.
 * Hanya baris ke-2 dst yang dapat `top` spacing.

 ---

 ### 📌 Contoh Visual (spanCount = 2, spacing = 16)

 #### `includeEdge = true`

 ```
 |16px| item |16px| item |16px|
 |16px| item |16px| item |16px|
 ```

 #### `includeEdge = false`

 ```
 | item |16px| item |
 | item |16px| item |
 ```

 ---

 ### ⚡ Kesimpulan

 * Class ini dipakai untuk **mengatur jarak antar item di RecyclerView dengan GridLayoutManager**.
 * Bisa pilih apakah pinggir grid ikut dikasih jarak (`includeEdge = true`) atau hanya jarak antar item (`includeEdge = false`).
 * `outRect` adalah padding di sisi **left, right, top, bottom** untuk tiap item.

 ---

 👉 Mau saya bikinkan **contoh RecyclerView adapter + GridLayoutManager** yang langsung pakai `GridSpace`, biar kamu bisa lihat hasilnya waktu jalan?

 */
