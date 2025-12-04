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

public class Activity2 extends AppCompatActivity {

    EditText txtID, txtName;
    Spinner spnTipo, spnIcon;

    BDOperaciones dbOperaciones;

    Categorias categorias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtID = findViewById(R.id.txtID);
        txtName = findViewById(R.id.txtName);
        spnTipo = findViewById(R.id.spnTipo);
        spnIcon = findViewById(R.id.spnIcon);

        dbOperaciones = new BDOperaciones(this, "operacion.db", null, 2);
        categorias = new Categorias(dbOperaciones);
    }

    //Boton Create (Registrar)
    public void btnRegistrar_onClick(View v){
        int id = Integer.parseInt(txtID.getText().toString());
        String nombre = txtName.getText().toString();
        String tipo = spnTipo.getSelectedItem().toString();

        // Obtener solo el emoji (primer carácter)
        String iconoCompleto = spnIcon.getSelectedItem().toString();
        int cp = iconoCompleto.codePointAt(0);
        String icono = new String(Character.toChars(cp));

        categorias.Create(id, nombre,tipo, icono);
        Toast.makeText(this, "Datos Creados OK", Toast.LENGTH_SHORT).show();
    }

    //Boton Read (Leer)
    public void btnLeer_onClick(View v){
        int id = Integer.parseInt(txtID.getText().toString());
        Categoria result = categorias.ReadById(id);

        if( result != null)
        {
            txtName.setText(result.nombre);

            if(result.tipo != null && result.tipo.equals("Crédito"))
                spnTipo.setSelection(0);
            else
                spnTipo.setSelection(1);

            // Seleccionar ícono
            if(result.icono != null)
                seleccionarIcono(result.icono);

        }else
            Toast.makeText(this, "DATOS NO ENCONTRADOS", Toast.LENGTH_SHORT).show();
    }

    private void seleccionarIcono(String icono) {
        for(int i = 0; i < spnIcon.getCount(); i++) {
            String item = spnIcon.getItemAtPosition(i).toString();
            if(item.startsWith(icono)) {
                spnIcon.setSelection(i);
                break;
            }
        }
    }

    //Boton Update (Actualizar)
    public void btnActualizar_onClick(View v){
        int id = Integer.parseInt(txtID.getText().toString());
        String nombre = txtName.getText().toString();
        String tipo = spnTipo.getSelectedItem().toString();

        // Obtener solo el emoji
        String iconoCompleto = spnIcon.getSelectedItem().toString();
        int cp = iconoCompleto.codePointAt(0);
        String icono = new String(Character.toChars(cp));

        int result = categorias.Update(id, nombre, tipo,icono);
        if( result > 0)
        {
            Toast.makeText(this, "Datos Actualizados OK", Toast.LENGTH_SHORT).show();
        }else
            Toast.makeText(this, "ERROR AL GUARDAR DATOS", Toast.LENGTH_SHORT).show();
    }

    public void btnEliminar_onClick(View v){
        int id = Integer.parseInt(txtID.getText().toString());
        int result = categorias.Delete(id);

        if( result > 0)
        {
            Toast.makeText(this, "Datos Borrados OK", Toast.LENGTH_SHORT).show();
            txtID.setText("");
            txtName.setText("");
            spnTipo.setSelection(0);
            spnIcon.setSelection(0);
        }else
            Toast.makeText(this, "ERROR AL BORRAR DATOS", Toast.LENGTH_SHORT).show();
    }


}