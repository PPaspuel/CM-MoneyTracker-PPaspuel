package com.example.application_moneytracker_t01;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Transacciones {
    private BDOperaciones _operacion;
    public Transacciones(BDOperaciones operacion)
    {
        _operacion = operacion;
    }

    // CRUD

    // CREATE
    public Transaccion Create (int id, String tipo, double importe, String categoria, String descripcion, String fecha, String metodoPago)
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();

        ContentValues record = new ContentValues();
        record.put("id", id);
        record.put("tipo", tipo);
        record.put("importe",importe);
        record.put("categoria", categoria);
        record.put("descripcion", descripcion);
        record.put("fecha", fecha);
        record.put("metodoPago", metodoPago);

        db.insert("transacciones",null, record);
        db.close();

        Transaccion result = new Transaccion();
        result.Id = id;
        result.tipo = tipo;
        result.importe = importe;
        result.categoria = categoria;
        result.descripcion = descripcion;
        result.fecha = fecha;
        result.metodoPago = metodoPago;
        return result;
    }

    // READ
    public Transaccion[] ReadAll()
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, tipo, importe, categoria, descripcion, fecha, metodoPago FROM transacciones ORDER BY id",null);
        if(cursor.getCount()>0)
        {
            Transaccion[] resultArray = new Transaccion[cursor.getCount()];
            int  i = 0;
            while (cursor.moveToNext())
            {
                Transaccion result = new Transaccion();
                result.Id = cursor.getInt(0);
                result.tipo = cursor.getString(1);
                result.importe = cursor.getDouble(2);
                result.categoria = cursor.getString(3);
                result.descripcion = cursor.getString(4);
                result.fecha = cursor.getString(5);
                result.metodoPago = cursor.getString(6);
                resultArray[i++] = result;
            }
            return resultArray;
        }else
            return null;
    }

    public Transaccion ReadById(int id)
    {
        SQLiteDatabase db = _operacion.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, tipo, importe, categoria, descripcion, fecha, metodoPago FROM transacciones WHERE id="+id,null);
        if( cursor.getCount() > 0 && cursor.moveToFirst())
        {
            Transaccion result = new Transaccion();
            result.Id = cursor.getInt(0);
            result.tipo = cursor.getString(1);
            result.importe = cursor.getDouble(2);
            result.categoria = cursor.getString(3);
            result.descripcion = cursor.getString(4);
            result.fecha = cursor.getString(5);
            result.metodoPago = cursor.getString(6);
            return result;
        }else
            return null;
    }

    //UPDATE
    public int Update(int id, String tipo, double importe, String categoria, String descripcion, String fecha, String metodoPago)
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();

        ContentValues record = new ContentValues();
        record.put("id", id);
        record.put("tipo", tipo);
        record.put("importe",importe);
        record.put("categoria", categoria);
        record.put("descripcion", descripcion);
        record.put("fecha", fecha);
        record.put("metodoPago", metodoPago);

        int result = db.update("transacciones", record, "id="+id, null);
        db.close();

        return result;
    }

    //DELETE
    public int Delete(int id)
    {
        SQLiteDatabase db = _operacion.getWritableDatabase();
        int result = db.delete("transacciones", "id="+id, null);
        db.close();

        return result;
    }
}
