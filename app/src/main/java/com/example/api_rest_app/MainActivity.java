package com.example.api_rest_app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    private TextView content_list_view;
    private EditText txCodigo, txDescripcion, txPrecio;
    private RequestQueue rq;

    @SuppressLint("MissingInflatedId")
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
        content_list_view = findViewById(R.id.content_list);
        content_list_view.setMovementMethod(new ScrollingMovementMethod());

        txCodigo = findViewById(R.id.textCodigo);
        txDescripcion = findViewById(R.id.textDescripcion);
        txPrecio = findViewById(R.id.textPrecio);

        String descripcion = txDescripcion.getText().toString().trim();
        String codigo = txCodigo.getText().toString().trim();
        String precio = txDescripcion.getText().toString().trim();
        rq = Volley.newRequestQueue(this);


    }
    public void Consultar(View v) {
        String codigo = txCodigo.getText().toString().trim();
        if (codigo.isEmpty()) {
            Toast.makeText(this, "Ingrese un código para consultar", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "http://192.168.104.77/servidor/consultar.php?codigo=" + codigo;

        JsonObjectRequest requerimiento = new JsonObjectRequest(Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.has("descripcion")) {
                                txDescripcion.setText(response.getString("descripcion"));
                                txPrecio.setText(response.getString("precio"));
                            } else {
                                Toast.makeText(MainActivity.this, "No se encontró el producto", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainActivity.this, "Error al consultar: " + error.toString(), Toast.LENGTH_SHORT).show();
                    }
                });

        rq.add(requerimiento);
    }

    public void Actualizar(View v) {
        String codigo = txCodigo.getText().toString().trim();
        if (codigo.isEmpty()) {
            Toast.makeText(this, "Ingrese un código para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "http://192.168.104.77/servidor/actualizar.php";
        JSONObject parametros = new JSONObject();
        try {
            parametros.put("codigo", codigo);
            parametros.put("descripcion", txDescripcion.getText().toString());
            parametros.put("precio", txPrecio.getText().toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest requerimiento = new JsonObjectRequest(Request.Method.POST,
                url,
                parametros,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getString("respuesta").equals("ok")) {
                                Toast.makeText(MainActivity.this, "Producto actualizado correctamente", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(MainActivity.this, "Error al actualizar", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainActivity.this, "Error: " + error.toString(), Toast.LENGTH_SHORT).show();
                    }
                });

        rq.add(requerimiento);
    }
    public void Delete(View v) {
        String codigo = txCodigo.getText().toString().trim();
        if (codigo.isEmpty()) {
            Toast.makeText(this, "Ingrese un código para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "http://192.168.104.77/servidor/eliminar.php?codigo=" + codigo;

        JsonObjectRequest requerimiento = new JsonObjectRequest(Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getString("respuesta").equals("ok")) {
                                Toast.makeText(MainActivity.this, "Producto eliminado correctamente", Toast.LENGTH_SHORT).show();
                                txCodigo.setText("");
                                txDescripcion.setText("");
                                txPrecio.setText("");
                            } else {
                                Toast.makeText(MainActivity.this, "No se pudo eliminar", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainActivity.this, "Error al eliminar: " + error.toString(), Toast.LENGTH_SHORT).show();
                    }
                });

        rq.add(requerimiento);
    }

    public void insert(View v){
        String url = "http://192.168.104.77/servidor/insertar.php";
        JSONObject parametros = new JSONObject();
        try{
            parametros.put("descripcion",txDescripcion.getText().toString());
            parametros.put("precio",txPrecio.getText().toString());
        }catch (JSONException e){
            e.printStackTrace();
        }

        JsonObjectRequest requerimieto=new JsonObjectRequest(Request.Method.POST,
                url,
                parametros,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.get("respuesta").toString().equals("ok")) {
                                Toast.makeText(MainActivity.this, "Los datos se ingresaron correctamente", Toast.LENGTH_SHORT).show();
                                txDescripcion.setText("");
                                txPrecio.setText("");
                            } else {
                                Toast.makeText(MainActivity.this, "Error al ingresar datos", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(MainActivity.this,"Error: "+error.toString(),Toast.LENGTH_SHORT).show();
                Log.d("Volley Error","Error de Volley: "+error.toString());
            }
        });
        rq.add(requerimieto);
    }

    public void Listar(View v) {
        content_list_view.setText("");

        String url = "http://192.168.104.77/servidor/listar.php";
        JsonArrayRequest requerimiento = new JsonArrayRequest(Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject objeto = response.getJSONObject(i);
                                content_list_view.append("Codigo: " + objeto.getString("codigo") + "\n");
                                content_list_view.append("Descripcion: " + objeto.getString("descripcion") + "\n");
                                content_list_view.append("Precio: " + objeto.getString("precio") + "\n");
                                content_list_view.append("_____________________________\n");
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        content_list_view.setText("Error en la conexión: " + error.toString());
                    }
                }
        );

        rq.add(requerimiento);

    }
}