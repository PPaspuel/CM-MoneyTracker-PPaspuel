package com.example.application_moneytracker_t01;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Categorias {
    private BDOperaciones _operacion;

    public Categorias(BDOperaciones operacion)
    {
        _operacion = operacion;
    }

    // CRUD

    // CREATE
    public Categoria Create (int id, String nombre, String tipo, String icono)
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();

        ContentValues record = new ContentValues();
        record.put("id", id);
        record.put("nombre",nombre);
        record.put("tipo", tipo);
        record.put("icono", icono);

        db.insert("categorias",null, record);
        db.close();

        Categoria result = new Categoria();
        result.Id = id;
        result.nombre = nombre;
        result.tipo = tipo;
        result.icono = icono;
        return result;
    }

    // READ
    public Categoria[] ReadAll()
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, nombre, tipo, icono FROM categorias ORDER BY id",null);
        if(cursor.getCount()>0)
        {
            Categoria[] resultArray = new Categoria[cursor.getCount()];
            int  i = 0;
            while (cursor.moveToNext())
            {
                Categoria result = new Categoria();
                result.Id = cursor.getInt(0);
                result.nombre = cursor.getString(1);
                result.tipo = cursor.getString(2);
                result.icono = cursor.getString(3);
                resultArray[i++] = result;
            }
            return resultArray;
        }else
            return null;
    }

    public Categoria ReadById(int id)
    {
        SQLiteDatabase db = _operacion.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, nombre, tipo, icono FROM categorias WHERE id="+id,null);
        if( cursor.getCount() > 0 && cursor.moveToFirst())
        {
            Categoria result = new Categoria();
            result.Id = cursor.getInt(0);
            result.nombre = cursor.getString(1);
            result.tipo = cursor.getString(2);
            result.icono = cursor.getString(3);
            return result;
        }else
            return null;
    }

    //UPDATE
    public int Update(int id, String nombre, String tipo, String icono)
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();

        ContentValues record = new ContentValues();
        record.put("id", id);
        record.put("nombre",nombre);
        record.put("tipo", tipo);
        record.put("icono", icono);

        int result = db.update("categorias", record, "id="+id, null);
        db.close();

        return result;
    }

    //DELETE
    public int Delete(int id)
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();
        int result = db.delete("categorias", "id="+id, null);
        db.close();

        return result;
    }
}
