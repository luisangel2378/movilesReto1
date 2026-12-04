package es.elorrieta.app.proyectoMoviles.activities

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
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.proyectoMoviles.R
import es.elorrieta.app.proyectoMoviles.utilities.AppSession
import es.elorrieta.app.proyectoMoviles.utilities.Verificaciones
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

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

        val nom = findViewById<EditText>(R.id.etNomPerf)
        val ape = findViewById<EditText>(R.id.etApePerf)
        val emaa = findViewById<EditText>(R.id.etEmailPerf)
        val pass = findViewById<EditText>(R.id.etpPassPerf)
        val passcon = findViewById<EditText>(R.id.etpPassConfPerf)
        val birthdate = findViewById<EditText>(R.id.etdPerf)
        val swi = findViewById<Switch>(R.id.switch1)
        val perbtn = findViewById<ImageButton>(R.id.ivFotoPerfil)
        val lvl = findViewById<TextView>(R.id.levelUserProfile)
        val appSes = application as AppSession
        nom.setText(appSes.usuActual?.firstName)
        ape.setText(appSes.usuActual?.lastName)
        emaa.setText(appSes.usuActual?.mail)
        birthdate.setText(appSes.usuActual?.birth)
        lvl.text = getString(R.string.nivel, appSes.usuActual?.lvl)
        val bitmap = BitmapFactory.decodeFile(appSes.usuActual?.img)
        if (bitmap != null) {
            perbtn.setImageBitmap(bitmap)
        } else {
            perbtn.setImageResource(R.drawable.perfil)
        }
        val opciones = listOf(getString(R.string.castellano), getString(R.string.english), getString(
            R.string.euskera))
        val codigosIdioma = listOf("es","en","eu")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opciones
        )
        val spinner: Spinner = findViewById(R.id.spinner)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        val idiomaActual = AppCompatDelegate.getApplicationLocales().toLanguageTags().take(2).ifEmpty { "es" }
        val posicionInicial = codigosIdioma.indexOf(idiomaActual).takeIf { it >= 0 } ?: 0
        spinner.setSelection(posicionInicial, false)

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val codigoElegido = codigosIdioma[position]
                val idiomaGuardado = AppCompatDelegate.getApplicationLocales().toLanguageTags().take(2).ifEmpty { "es" }

                if (codigoElegido != idiomaGuardado) {
                    AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(codigoElegido))
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        findViewById<Button>(R.id.btnAtrasPerf).setOnClickListener {
            finish()
        }
        var imageBitmap: Bitmap? = null
        val cameraLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ){result ->
            if (result.resultCode == RESULT_OK){
                val extras = result.data?.extras
                imageBitmap = extras?.get("data") as? Bitmap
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
                } catch (_: Exception) {
                    Toast.makeText(this, getString(R.string.no_tienes_c_mara), Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this,
                    getString(R.string.no_tienes_permisos_de_camara), Toast.LENGTH_SHORT).show()
            }
        }
        findViewById<ImageButton>(R.id.ivFotoPerfil).setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {

                val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                try {
                    cameraLauncher.launch(intent)
                } catch (_: Exception) {
                    Toast.makeText(this, getString(R.string.no_tienes_c_mara), Toast.LENGTH_SHORT).show()
                }
            } else {
                cameraPermission.launch(Manifest.permission.CAMERA)
            }
        }

        val btnActualizarPerfil = findViewById<Button>(R.id.btnActuPerf)
        btnActualizarPerfil.setOnClickListener {

            val pass1 = pass.text.toString()
            val pass2 = passcon.text.toString()
            val nombre = nom.text.toString()
            val apellido = ape.text.toString()
            val correo = emaa.text.toString()
            val fecha = birthdate.text.toString()
            val tema = if (swi.isChecked) "oscuro" else "claro"
            val idioma = codigosIdioma[spinner.selectedItemPosition]
            val bmp = imageBitmap
            val verif = Verificaciones()

            if (nombre.isBlank() || apellido.isBlank() || correo.isBlank() || fecha.isBlank() || pass1.isBlank() || pass2.isBlank()) {
                Toast.makeText(this, getString(R.string.rellena_todos_los_campos), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else if(!verif.verFecha(fecha)){
                Toast.makeText(this, getString(R.string.el_formato_de_fecha_debe_ser_aaaa_mm_dd), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else if(!verif.verMail(correo)){
                Toast.makeText(this, getString(R.string.debe_ingresar_un_mail_v_lido), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else if(!verif.verText(nombre) || !verif.verText(apellido)){
                Toast.makeText(this, getString(R.string.solo_debe_introducir_letras), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else if (pass1 != pass2) {
                Toast.makeText(this, getString(R.string.contrasena_no_coincide), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usu = appSes.usuActual ?: return@setOnClickListener

            lifecycleScope.launch {
                val ok = withContext(Dispatchers.IO) {
                    var ruta = usu.img
                    if (bmp != null) {
                        val archivo = File(filesDir,
                            getString(R.string.foto_jpg, System.currentTimeMillis()))
                        FileOutputStream(archivo).use {
                            bmp.compress(Bitmap.CompressFormat.JPEG, 90, it)
                        }
                        ruta = archivo.absolutePath
                    }
                    val db = appSes.db

                    val existe = db.getClienteDao().existeCliente(correo)
                    if (existe != null && correo != usu.mail) {
                        return@withContext false
                    }

                    db.getClienteDao().updateProfile(usu.id, nombre, apellido, fecha, pass2, correo, ruta, tema, idioma)

                    usu.firstName = nombre
                    usu.lastName = apellido
                    usu.mail = correo
                    usu.birth = fecha
                    usu.img = ruta
                    usu.idiom = idioma
                    true
                }

                if (!ok) {
                    Toast.makeText(this@Perfil, getString(R.string.el_correo_ya_est_registrado), Toast.LENGTH_SHORT).show()
                    return@launch
                }

                Toast.makeText(this@Perfil, getString(R.string.se_ha_actualizado_correctamente), Toast.LENGTH_SHORT).show()
                AppCompatDelegate.setDefaultNightMode(
                    if (swi.isChecked) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
                )
                val idiomaActivo = AppCompatDelegate.getApplicationLocales().toLanguageTags().take(2).ifEmpty { "es" }
                if (idioma != idiomaActivo) {
                    AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(idioma))
                }
            }
        }
    }
}