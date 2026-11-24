package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Registro : AppCompatActivity() {

    private var fotoBitmap: Bitmap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = Room.databaseBuilder(
            applicationContext,
            RoomDB::class.java,
            "GimnasioDB"
        ).build()

        val etNombre = findViewById<EditText>(R.id.etNom)
        val etApellidos = findViewById<EditText>(R.id.etApe)
        val etFechaNac = findViewById<EditText>(R.id.etFecNac)
        val etMail = findViewById<EditText>(R.id.etMail)
        val etPass = findViewById<EditText>(R.id.etPassword)


        findViewById<Button>(R.id.btnAtrasReg).setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }

        val cameraLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ){result ->
            if (result.resultCode == RESULT_OK){
                val extras = result.data?.extras
                val imageBitmap = extras?.get("data") as Bitmap
                findViewById<ImageButton>(R.id.btnFotoPerf).setImageBitmap(imageBitmap)


                fotoBitmap = imageBitmap
            }
        }
        findViewById<ImageButton>(R.id.btnFotoPerf).setOnClickListener {
            val intent = android.content.Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            cameraLauncher.launch(intent)
        }

        findViewById<Button>(R.id.btnRegistro).setOnClickListener {
            val firstName = etNombre.text.toString().trim()
            val lastName = etApellidos.text.toString().trim()
            val birth = etFechaNac.text.toString().trim()
            val mail = etMail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            val typeUser = "cliente"

            if (firstName.isEmpty() || lastName.isEmpty() || birth.isEmpty() || mail.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val existe = withContext(Dispatchers.IO) {
                    db.getClienteDao().existeCliente(mail)
                }

                if (existe != null) {
                    Toast.makeText(this@Registro, "Error: El usuario ya existe", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    withContext(Dispatchers.IO) {
                        var rutaImagen = ""
                        if (fotoBitmap != null) {
                            val archivo = java.io.File(filesDir, "foto_${System.currentTimeMillis()}.jpg")
                            java.io.FileOutputStream(archivo).use {
                                fotoBitmap!!.compress(Bitmap.CompressFormat.JPEG, 90, it)
                            }
                            rutaImagen = archivo.absolutePath
                        }
                        db.getClienteDao().register(
                            firstName = firstName,
                            lastName = lastName,
                            birth = birth,
                            mail = mail,
                            pass = pass,
                            img = rutaImagen,
                            typeUser = typeUser
                        )
                    }
                    Toast.makeText(this@Registro, "Registro completado", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}