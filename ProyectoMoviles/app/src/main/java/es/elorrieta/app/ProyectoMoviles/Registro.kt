package es.elorrieta.app.ProyectoMoviles

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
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
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import es.elorrieta.app.ProyectoMoviles.room.Verificaciones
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
            getString(R.string.gimnasiodb)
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
                val imageBitmap = extras?.get("data") as? Bitmap
                findViewById<ImageButton>(R.id.btnFotoPerf).setImageBitmap(imageBitmap)
                fotoBitmap = imageBitmap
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

        findViewById<ImageButton>(R.id.btnFotoPerf).setOnClickListener {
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

        findViewById<Button>(R.id.btnRegistro).setOnClickListener {
            val firstName = etNombre.text.toString().trim()
            val lastName = etApellidos.text.toString().trim()
            val birth = etFechaNac.text.toString().trim()
            val mail = etMail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            val typeUser = getString(R.string.cliente)

            if (firstName.isEmpty() || lastName.isEmpty() || birth.isEmpty() || mail.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this,
                    getString(R.string.rellena_todos_los_campos), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val verif = Verificaciones()
            if(!verif.verFecha(birth)){
                Toast.makeText(this,
                    getString(R.string.el_formato_de_fecha_debe_ser_aaaa_mm_dd), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(!verif.verText(firstName)|| !verif.verText(lastName)){
                Toast.makeText(this,
                    getString(R.string.solo_debe_introducir_letras), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(!verif.verMail(mail)){
                Toast.makeText(this,
                    getString(R.string.debe_ingresar_un_mail_v_lido), Toast.LENGTH_SHORT).show()
            }

            lifecycleScope.launch {
                val existe = withContext(Dispatchers.IO) {
                    db.getClienteDao().existeCliente(mail)
                }

                if (existe != null) {
                    Toast.makeText(this@Registro,
                        getString(R.string.error_el_usuario_ya_existe), Toast.LENGTH_SHORT)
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
                            typeUser = typeUser,
                            theme = "claro",
                            idiom = "es",
                            lvl = 0
                        )
                    }
                    Toast.makeText(this@Registro,
                        getString(R.string.registro_completado), Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
    private fun existeCamara(): Boolean {
        return packageManager
            .hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)
    }

}