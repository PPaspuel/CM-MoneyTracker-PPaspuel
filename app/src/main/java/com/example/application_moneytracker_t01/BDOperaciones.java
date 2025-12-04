package com.example.application_moneytracker_t01;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Switch;

import androidx.annotation.Nullable;
public class BDOperaciones extends SQLiteOpenHelper {
        public BDOperaciones(@Nullable Context context, @Nullable String dataBaseFileName, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
            super(context, dataBaseFileName, factory, version);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {

            db.execSQL("CREATE TABLE IF NOT EXISTS transacciones (id INT PRIMARY KEY, tipo TEXT(20),importe REAL,categoria TEXT(30), descripcion TEXT(50),fecha TEXT(15),metodoPago TEXT(20))");
            db.execSQL("CREATE TABLE IF NOT EXISTS categorias (id INT PRIMARY KEY, nombre TEXT(30),tipo TEXT(20),icono TEXT(5))");
        }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        
    }

}
