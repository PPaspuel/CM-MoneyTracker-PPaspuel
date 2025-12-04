package com.example.application_moneytracker_t01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtId, txtImporte, txtCategoria, txtDescripcion, txtFecha, txtMetodoPago;
    Spinner spnItems;
    BDOperaciones dbOperaciones;
    Transacciones transacciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtId = findViewById(R.id.txtId);
        spnItems = findViewById(R.id.spnItems);
        txtImporte = findViewById(R.id.txtImporte);
        txtCategoria = findViewById(R.id.txtCategoria);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        txtFecha = findViewById(R.id.txtFecha);
        txtMetodoPago = findViewById(R.id.txtMetodoPago);

        dbOperaciones = new BDOperaciones(this, "operacion.db", null, 2);
        transacciones = new Transacciones(dbOperaciones);
    }

    //Boton Create (Registrar)
    public void btnCreate_onClick(View v){
        int id = Integer.parseInt(txtId.getText().toString());
        double importe = Double.parseDouble(txtImporte.getText().toString());
        String tipo = spnItems.getSelectedItem().toString();
        String categoria = txtCategoria.getText().toString();
        String descripcion = txtDescripcion.getText().toString();
        String fecha = txtFecha.getText().toString();
        String metodoPago = txtMetodoPago.getText().toString();

        transacciones.Create(id,tipo,importe,categoria,descripcion,fecha,metodoPago);
        Toast.makeText(this, "Datos Creados OK", Toast.LENGTH_SHORT).show();
    }

    //Boton Read (Leer)
    public void btnRead_onClick(View v){
        int id = Integer.parseInt(txtId.getText().toString());
        Transaccion result = transacciones.ReadById(id);

        if( result != null)
        {
            // Seleccionar el valor en el Spinner
            if(result.tipo.equals("Crédito"))
                spnItems.setSelection(0);
            else
                spnItems.setSelection(1);
            txtImporte.setText(String.valueOf(result.importe));
            txtCategoria.setText(result.categoria);
            txtDescripcion.setText(result.descripcion);
            txtFecha.setText(result.fecha);
            txtMetodoPago.setText(result.metodoPago);
        }else
            Toast.makeText(this, "DATOS NO ENCONTRADOS", Toast.LENGTH_SHORT).show();
    }

    //Boton Update (Modificar)
    public void btnUpdate_onClick(View v){
        int id = Integer.parseInt(txtId.getText().toString());
        double importe = Double.parseDouble(txtImporte.getText().toString());
        String tipo = spnItems.getSelectedItem().toString();
        String categoria = txtCategoria.getText().toString();
        String descripcion = txtDescripcion.getText().toString();
        String fecha = txtFecha.getText().toString();
        String metodoPago = txtMetodoPago.getText().toString();

        int result = transacciones.Update(id,tipo,importe,categoria,descripcion,fecha,metodoPago);
        if( result > 0)
        {
            Toast.makeText(this, "Datos Actualizados OK", Toast.LENGTH_SHORT).show();
        }else
            Toast.makeText(this, "ERROR AL GUARDAR DATOS", Toast.LENGTH_SHORT).show();
    }

    public void btnSiguiente_onClick(View v)
    {
        Intent intent = new Intent(this, Activity2.class);
        startActivity(intent);
    }



    public void btnDelete_onClick(View v){
        int id = Integer.parseInt(txtId.getText().toString());
        int result = transacciones.Delete(id);

        if( result > 0)
        {
            Toast.makeText(this, "Datos Borrados OK", Toast.LENGTH_SHORT).show();
            txtId.setText("");
            spnItems.setSelection(0);
            txtImporte.setText("");
            txtCategoria.setText("");
            txtDescripcion.setText("");
            txtFecha.setText("");
            txtMetodoPago.setText("");
        }else
            Toast.makeText(this, "ERROR AL BORRAR DATOS", Toast.LENGTH_SHORT).show();
    }
}