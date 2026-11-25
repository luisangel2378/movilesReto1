package es.elorrieta.app.ProyectoMoviles

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        val switchTema = findViewById<Switch>(R.id.switch1)
        val prefsApp = getSharedPreferences("ConfiguracionApp", MODE_PRIVATE)

        switchTema.isChecked = prefsApp.getBoolean("modo_oscuro", false)

        switchTema.setOnCheckedChangeListener { _, isChecked ->
            prefsApp.edit().putBoolean("modo_oscuro", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        val opciones = listOf("Castellano", "Inglés")
        val codigosIdioma = listOf("es", "en")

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

        findViewById<Button>(R.id.btnAtrasPerf).setOnClickListener {
            finish()
        }

    }
}