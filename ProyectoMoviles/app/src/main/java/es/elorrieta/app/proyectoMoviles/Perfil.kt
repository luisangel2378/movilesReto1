package es.elorrieta.app.ProyectoMoviles

import android.Manifest
import android.graphics.Bitmap
import android.provider.MediaStore
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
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
import androidx.core.content.ContextCompat
import androidx.core.os.LocaleListCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class Perfil : AppCompatActivity() {
    @SuppressLint("UseSwitchCompatOrMaterialCode", "UseKtx")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Variables importantes
        val nom = findViewById<EditText>(R.id.etNomPerf)
        val ape = findViewById<EditText>(R.id.etApePerf)
        val emaa = findViewById<EditText>(R.id.etEmailPerf)
        val pass = findViewById<EditText>(R.id.etpPassPerf)
        val passcon = findViewById<EditText>(R.id.etpPassConfPerf)
        val birthdate = findViewById<EditText>(R.id.etdPerf)
        val swi = findViewById<Switch>(R.id.switch1)
        val perbtn = findViewById<ImageButton>(R.id.ivFotoPerfil)
        // Fin de las variables importantes

        val appSes = application as AppSession
        nom.setText(appSes.usuActual?.firstName)
        ape.setText(appSes.usuActual?.lastName)
        emaa.setText(appSes.usuActual?.mail)
        birthdate.setText(appSes.usuActual?.birth)
        val bitmap = BitmapFactory.decodeFile(appSes.usuActual?.img)
        if (bitmap != null) {
            perbtn.setImageBitmap(bitmap)
        } else {
            perbtn.setImageResource(R.drawable.perfil)
        }

        /*rellenar spinner con los idiomas*/
        val opciones = listOf(getString(R.string.castellano), getString(R.string.english), getString(R.string.euskera))
        val codigosIdioma = listOf("es","en","eu")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opciones
        )
        val spinner: Spinner = findViewById(R.id.spinner)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        // Selecciona en el Spinner el idioma activo actualmente
        val idiomaActual = AppCompatDelegate.getApplicationLocales().toLanguageTags().take(2).ifEmpty { "es" }
        val posicionInicial = codigosIdioma.indexOf(idiomaActual).takeIf { it >= 0 } ?: 0
        spinner.setSelection(posicionInicial, false)

        // Aplica el idioma nuevo al elegir otra opción
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val codigoElegido = codigosIdioma[position]
                val idiomaGuardado = AppCompatDelegate.getApplicationLocales().toLanguageTags().take(2).ifEmpty { "es" }

                if (codigoElegido != idiomaGuardado) {
                    val appLocale = LocaleListCompat.forLanguageTags(codigoElegido)
                    AppCompatDelegate.setApplicationLocales(appLocale)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        // Salir
        findViewById<Button>(R.id.btnAtrasPerf).setOnClickListener {
            finish()
        }
        // Logica de la camara
        val cameraLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ){result ->
            if (result.resultCode == RESULT_OK){
                val extras = result.data?.extras
                val imageBitmap = extras?.get("data") as? Bitmap
                findViewById<ImageButton>(R.id.ivFotoPerfil).setImageBitmap(imageBitmap)
            }
        }
        val cameraPermission = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                try {
                    cameraLauncher.launch(intent)
                } catch (e: Exception) {
                    Toast.makeText(this, getString(R.string.no_tienes_c_mara), Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this,
                    getString(R.string.no_tienes_permisos_de_camara), Toast.LENGTH_SHORT).show()
            }
        }
        // Boton de la camara
        findViewById<ImageButton>(R.id.ivFotoPerfil).setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {

                val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                try {
                    cameraLauncher.launch(intent)
                } catch (e: Exception) {
                    Toast.makeText(this, getString(R.string.no_tienes_c_mara), Toast.LENGTH_SHORT).show()
                }
            } else {
                cameraPermission.launch(Manifest.permission.CAMERA)
            }
        }

        val btn = findViewById<Button>(R.id.btnActuPerf)
        btn.setOnClickListener {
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