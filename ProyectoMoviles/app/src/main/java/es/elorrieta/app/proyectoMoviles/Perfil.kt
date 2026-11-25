package es.elorrieta.app.ProyectoMoviles

import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class Perfil : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        /*rellenar spinner con los idiomas*/
        val opciones = listOf("Castellano", "English", "Euskera")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opciones
        )
        val spinner: Spinner = findViewById(R.id.spinner)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        findViewById<Button>(R.id.btnAtrasPerf).setOnClickListener {
            finish()
        }

        val cameraLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ){result ->
            if (result.resultCode == RESULT_OK){
                val extras = result.data?.extras
                val imageBitmap = extras?.get("data") as Bitmap
                findViewById<ImageButton>(R.id.btnFotoPerf).setImageBitmap(imageBitmap)
                /*falta guardar la imagen en memoria para el usuario*/
            }
        }
        findViewById<ImageButton>(R.id.ivFotoPerfil).setOnClickListener {
            val intent = android.content.Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            cameraLauncher.launch(intent)
        }

        val btn = findViewById<Button>(R.id.btnActuPerf)
        btn.setOnClickListener {
            val nom = findViewById<EditText>(R.id.etNomPerf)
            val ape = findViewById<EditText>(R.id.etApePerf)
            val emaa = findViewById<EditText>(R.id.etEmailPerf)
            val pass = findViewById<EditText>(R.id.etpPassPerf)
            val passcon = findViewById<EditText>(R.id.etpPassConfPerf)
            val birthdate = findViewById<EditText>(R.id.etdPerf)
            val swi = findViewById<Switch>(R.id.switch1)

            if (!pass.text.equals(passcon.text)){
                Toast.makeText(this, getString(R.string.contrasena_no_coincide), Toast.LENGTH_SHORT).show()
            }

            // En el tema falta plasmarlo a ROOM
            if (swi.isChecked){
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}