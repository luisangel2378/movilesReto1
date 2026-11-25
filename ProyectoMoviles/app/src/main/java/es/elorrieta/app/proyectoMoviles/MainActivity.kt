package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.ProyectoMoviles.room.entity.Client
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio
import kotlin.collections.get
import kotlin.text.toInt

class MainActivity : AppCompatActivity() {
    private lateinit var db: RoomDB
    private lateinit var workoutIds: List<Long>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val prefsApp = getSharedPreferences("ConfiguracionApp", MODE_PRIVATE)
        if (prefsApp.getBoolean("modo_oscuro", false)) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        val db = RoomDB(this)
        lifecycleScope.launch(Dispatchers.IO) {
            val workouts = listOf(
                Workout(name = "Full Body", level = 1, video = "video1.mp4"),
                Workout(name = "Upper Body", level = 2, video = "video2.mp4"),
                Workout(name = "Leg Day", level = 3, video = "video3.mp4"),
                Workout(name = "Cardio", level = 1, video = "video4.mp4"),
                Workout(name = "Core Training", level = 2, video = "video5.mp4"),
                Workout(name = "HIIT Training", level = 3, video = "video6.mp4"),
                Workout(name = "Fat Burning", level = 2, video = "video7.mp4"),
                Workout(name = "Strength Training", level = 3, video = "video8.mp4"),
                Workout(name = "Beginner Fitness", level = 1, video = null),
                Workout(name = "Stretching", level = 1, video = "video10.mp4")
            )
            workoutIds = db.getWorkoutDao().insertWorkouts(workouts)
            val lstEjercicios = listOf(

                // FULL BODY (0)
                Ejercicio(
                    name = "Jumping Jacks", desc = "Saltos abriendo y cerrando piernas y brazos.",
                    time = 30, wID = workoutIds[0].toInt()
                ),
                Ejercicio(
                    name = "Push Ups",desc = "Flexiones para trabajar pecho, hombros y tríceps.",
                    time = 45, wID = workoutIds[0].toInt()
                ),
                Ejercicio(
                    name = "Squats", desc = "Sentadillas para fortalecer piernas y glúteos.",
                    time = 45, wID = workoutIds[0].toInt()
                ),
                Ejercicio(
                    name = "Mountain Climbers", desc = "Escaladores para trabajar abdomen y resistencia.",
                    time = 30, wID = workoutIds[0].toInt()
                ),
                Ejercicio(
                    name = "Burpees", desc = "Ejercicio completo que combina fuerza y cardio.",
                    time = 45, wID = workoutIds[0].toInt()
                ),

                // UPPER BODY (1)
                Ejercicio(
                    name = "Push Ups", desc = "Flexiones tradicionales para trabajar el pecho.",
                    time = 45, wID = workoutIds[1].toInt()
                ),
                Ejercicio(
                    name = "Tricep Dips", desc = "Fondos para fortalecer los tríceps.",
                    time = 40, wID = workoutIds[1].toInt()
                ),
                Ejercicio(
                    name = "Arm Circles", desc = "Movimientos circulares para activar los hombros.",
                    time = 30, wID = workoutIds[1].toInt()
                ),
                Ejercicio(
                    name = "Plank Shoulder Taps", desc = "Toques alternos de hombro desde posición de plancha.",
                    time = 40, wID = workoutIds[1].toInt()
                ),
                Ejercicio(
                    name = "Pike Push Ups", desc = "Flexiones inclinadas para trabajar los hombros.",
                    time = 40, wID = workoutIds[1].toInt()
                ),

                // LEG DAY (2)
                Ejercicio(
                    name = "Squats", desc = "Sentadillas para fortalecer cuádriceps y glúteos.",
                    time = 45, wID = workoutIds[2].toInt()
                ),
                Ejercicio(
                    name = "Lunges", desc = "Zancadas alternas para trabajar las piernas.",
                    time = 40, wID = workoutIds[2].toInt()
                ),
                Ejercicio(
                    name = "Glute Bridges", desc = "Elevaciones de cadera para fortalecer glúteos.",
                    time = 45, wID = workoutIds[2].toInt()),
                Ejercicio(
                    name = "Calf Raises", desc = "Elevaciones de talones para trabajar los gemelos.",
                    time = 40, wID = workoutIds[2].toInt()),
                Ejercicio(
                    name = "Wall Sit", desc = "Sentadilla isométrica apoyado contra una pared.",
                    time = 45, wID = workoutIds[2].toInt()),

                // CARDIO (3)
                Ejercicio(
                    name = "High Knees", desc = "Carrera en el sitio elevando las rodillas.",
                    time = 30, wID = workoutIds[3].toInt()
                ),
                Ejercicio(
                    name = "Jumping Jacks", desc = "Saltos coordinados para aumentar las pulsaciones.",
                    time = 40, wID = workoutIds[3].toInt()
                ),
                Ejercicio(
                    name = "Butt Kicks", desc = "Carrera en el sitio llevando los talones hacia los glúteos.",
                    time = 30, wID = workoutIds[3].toInt()
                ),
                Ejercicio(
                    name = "Mountain Climbers", desc = "Escaladores para mejorar la resistencia cardiovascular.",
                    time = 40, wID = workoutIds[3].toInt()
                ),
                Ejercicio(
                    name = "Skaters", desc = "Saltos laterales simulando el movimiento de un patinador.",
                    time = 40, wID = workoutIds[3].toInt()
                ),

                // CORE TRAINING (4)
                Ejercicio(
                    name = "Plank", desc = "Plancha abdominal para fortalecer el core.",
                    time = 45, wID = workoutIds[4].toInt()
                ),
                Ejercicio(
                    name = "Crunches", desc = "Abdominales cortos para trabajar el recto abdominal.",
                    time = 40, wID = workoutIds[4].toInt()
                ),
                Ejercicio(
                    name = "Russian Twists", desc = "Giros de tronco para trabajar los oblicuos.",
                    time = 40, wID = workoutIds[4].toInt()
                ),
                Ejercicio(
                    name = "Leg Raises", desc = "Elevaciones de piernas para trabajar el abdomen inferior.",
                    time = 40, wID = workoutIds[4].toInt()
                ),
                Ejercicio(
                    name = "Bicycle Crunches", desc = "Abdominales alternos llevando codo y rodilla contrarios.",
                    time = 45, wID = workoutIds[4].toInt()
                ),

                // HIIT TRAINING (5)
                Ejercicio(
                    name = "Burpees", desc = "Ejercicio explosivo de cuerpo completo.",
                    time = 30, wID = workoutIds[5].toInt()
                ),
                Ejercicio(
                    name = "Jump Squats", desc = "Sentadillas con salto para trabajar potencia.",
                    time = 30, wID = workoutIds[5].toInt()
                ),
                Ejercicio(
                    name = "Mountain Climbers", desc = "Escaladores a ritmo rápido.",
                    time = 30, wID = workoutIds[5].toInt()
                ),
                Ejercicio(
                    name = "High Knees", desc = "Carrera rápida elevando las rodillas.",
                    time = 30, wID = workoutIds[5].toInt()
                ),
                Ejercicio(
                    name = "Push Ups", desc = "Flexiones para trabajar fuerza del tren superior.",
                    time = 30, wID = workoutIds[5].toInt()
                ),

                // FAT BURNING (6)
                Ejercicio(
                    name = "Jumping Jacks", desc = "Saltos para activar el sistema cardiovascular.",
                    time = 45, wID = workoutIds[6].toInt()
                ),
                Ejercicio(
                    name = "Squat Pulses", desc = "Pequeñas flexiones repetidas en posición de sentadilla.",
                    time = 40, wID = workoutIds[6].toInt()
                ),
                Ejercicio(
                    name = "Skaters", desc = "Saltos laterales para trabajar piernas y resistencia.",
                    time = 40, wID = workoutIds[6].toInt()
                ),
                Ejercicio(
                    name = "Mountain Climbers", desc = "Escaladores para elevar las pulsaciones.",
                    time = 45, wID = workoutIds[6].toInt()
                ),
                Ejercicio(
                    name = "Burpees", desc = "Movimiento completo de fuerza y resistencia.",
                    time = 40, wID = workoutIds[6].toInt()
                ),

                // STRENGTH TRAINING (7)
                Ejercicio(
                    name = "Push Ups", desc = "Flexiones controladas para desarrollar fuerza.",
                    time = 45, wID = workoutIds[7].toInt()
                ),
                Ejercicio(
                    name = "Squats", desc = "Sentadillas para desarrollar fuerza en piernas.",
                    time = 50, wID = workoutIds[7].toInt()
                ),
                Ejercicio(
                    name = "Lunges", desc = "Zancadas para fortalecer cada pierna.",
                    time = 45, wID = workoutIds[7].toInt()
                ),
                Ejercicio(
                    name = "Plank", desc = "Plancha isométrica para fortalecer el abdomen.",
                    time = 60, wID = workoutIds[7].toInt()
                ),
                Ejercicio(
                    name = "Pike Push Ups", desc = "Flexiones inclinadas para desarrollar fuerza en hombros.",
                    time = 40, wID = workoutIds[7].toInt()
                ),

                // BEGINNER FITNESS (8)
                Ejercicio(
                    name = "Marching in Place", desc = "Marcha suave en el sitio para comenzar a moverse.",
                    time = 30, wID = workoutIds[8].toInt()
                ),
                Ejercicio(
                    name = "Bodyweight Squats", desc = "Sentadillas básicas utilizando el peso corporal.",
                    time = 30, wID = workoutIds[8].toInt()
                ),
                Ejercicio(
                    name = "Wall Push Ups", desc = "Flexiones contra la pared para principiantes.",
                    time = 30, wID = workoutIds[8].toInt()
                ),
                Ejercicio(
                    name = "Standing Knee Raises", desc = "Elevaciones alternas de rodillas de pie.",
                    time = 30, wID = workoutIds[8].toInt()
                ),
                Ejercicio(
                    name = "Standing Side Bends", desc = "Inclinaciones laterales del tronco.",
                    time = 30, wID = workoutIds[8].toInt()
                ),

                // STRETCHING (9)
                Ejercicio(
                    name = "Neck Stretch", desc = "Estiramiento suave de los músculos del cuello.",
                    time = 30, wID = workoutIds[9].toInt()
                ),
                Ejercicio(
                    name = "Shoulder Stretch", desc = "Estiramiento de hombros cruzando el brazo.",
                    time = 30, wID = workoutIds[9].toInt()
                ),
                Ejercicio(
                    name = "Hamstring Stretch", desc = "Estiramiento de la parte posterior de los muslos.",
                    time = 40, wID = workoutIds[9].toInt()
                ),
                Ejercicio(
                    name = "Quadriceps Stretch", desc = "Estiramiento de los cuádriceps.",
                    time = 30, wID = workoutIds[9].toInt()
                ),
                Ejercicio(
                    name = "Child's Pose", desc = "Postura de descanso para estirar espalda y caderas.",
                    time = 45, wID = workoutIds[9].toInt()
                )
            )
            db.getEjercicioDao().insertEjercicios(lstEjercicios)
            val lstClients = listOf(
                Client(
                    firstName = "Carlos",
                    lastName = "Garcia",
                    birth = "1998-05-12",
                    mail = "carlos@gmail.com",
                    pass = "1234",
                    img = "carlos.jpg",
                    typeUser = "admin"
                ),
                Client(
                    firstName = "Laura",
                    lastName = "Martinez",
                    birth = "2000-08-23",
                    mail = "laura@gmail.com",
                    pass = "1234",
                    img = "laura.jpg",
                    typeUser = "client"
                ),
                Client(
                    firstName = "Daniel",
                    lastName = "Lopez",
                    birth = "1995-02-17",
                    mail = "daniel@gmail.com",
                    pass = "1234",
                    img = "daniel.jpg",
                    typeUser = "client"
                ),
                Client(
                    firstName = "Sara",
                    lastName = "Fernandez",
                    birth = "2002-11-04",
                    mail = "sara@gmail.com",
                    pass = "1234",
                    img = "sara.jpg",
                    typeUser = "client"
                ),
                Client(
                    firstName = "Alejandro",
                    lastName = "Sanchez",
                    birth = "1999-07-30",
                    mail = "alejandro@gmail.com",
                    pass = "1234",
                    img = "alejandro.jpg",
                    typeUser = "client"
                )
            )
            db.getClienteDao().insertClientes(lstClients)


        }


        // La animacion guapa de la intro va aqui, para que sepan
        val bg = findViewById<ImageView>(R.id.ivBackgroundLogo)

        bg.animate()
            .scaleX(.3f)
            .scaleY(.3f)
            .setDuration(2000L)
            .withEndAction {
                val intent = Intent(this, Login::class.java)
                startActivity(intent)
                finish()
            }
            .start()

    }

    private suspend fun comprobarBaseDatos() {
        var workoutExiste = db.getWorkoutDao().getWorkoutCount() > 0
        var ejercicioExiste = db.getEjercicioDao().getEjercicioCount() > 0
        var clientExiste = db.getClienteDao().getClientCount() > 0

        if (!workoutExiste) {
            insertarWorkouts()
        }
    }

    private fun insertarWorkouts() {

            val workouts = listOf(
                Workout(name = "Full Body", level = 1, video = "video1.mp4"),
                Workout(name = "Upper Body", level = 2, video = "video2.mp4"),
                Workout(name = "Leg Day", level = 3, video = "video3.mp4"),
                Workout(name = "Cardio", level = 1, video = "video4.mp4"),
                Workout(name = "Core Training", level = 2, video = "video5.mp4"),
                Workout(name = "HIIT Training", level = 3, video = "video6.mp4"),
                Workout(name = "Fat Burning", level = 2, video = "video7.mp4"),
                Workout(name = "Strength Training", level = 3, video = "video8.mp4"),
                Workout(name = "Beginner Fitness", level = 1, video = null),
                Workout(name = "Stretching", level = 1, video = "video10.mp4")
            )
        lifecycleScope.launch(Dispatchers.IO) {
            workoutIds = db.getWorkoutDao().insertWorkouts(workouts)
        }
        }
    private suspend fun insertarEjercicios() {

        val lstEjercicios = listOf(

            // FULL BODY (0)
            Ejercicio(
                name = "Jumping Jacks", desc = "Saltos abriendo y cerrando piernas y brazos.",
                time = 30, wID = workoutIds[0].toInt()
            ),
            Ejercicio(
                name = "Push Ups",desc = "Flexiones para trabajar pecho, hombros y tríceps.",
                time = 45, wID = workoutIds[0].toInt()
            ),
            Ejercicio(
                name = "Squats", desc = "Sentadillas para fortalecer piernas y glúteos.",
                time = 45, wID = workoutIds[0].toInt()
            ),
            Ejercicio(
                name = "Mountain Climbers", desc = "Escaladores para trabajar abdomen y resistencia.",
                time = 30, wID = workoutIds[0].toInt()
            ),
            Ejercicio(
                name = "Burpees", desc = "Ejercicio completo que combina fuerza y cardio.",
                time = 45, wID = workoutIds[0].toInt()
            ),

            // UPPER BODY (1)
            Ejercicio(
                name = "Push Ups", desc = "Flexiones tradicionales para trabajar el pecho.",
                time = 45, wID = workoutIds[1].toInt()
            ),
            Ejercicio(
                name = "Tricep Dips", desc = "Fondos para fortalecer los tríceps.",
                time = 40, wID = workoutIds[1].toInt()
            ),
            Ejercicio(
                name = "Arm Circles", desc = "Movimientos circulares para activar los hombros.",
                time = 30, wID = workoutIds[1].toInt()
            ),
            Ejercicio(
                name = "Plank Shoulder Taps", desc = "Toques alternos de hombro desde posición de plancha.",
                time = 40, wID = workoutIds[1].toInt()
            ),
            Ejercicio(
                name = "Pike Push Ups", desc = "Flexiones inclinadas para trabajar los hombros.",
                time = 40, wID = workoutIds[1].toInt()
            ),

            // LEG DAY (2)
            Ejercicio(
                name = "Squats", desc = "Sentadillas para fortalecer cuádriceps y glúteos.",
                time = 45, wID = workoutIds[2].toInt()
            ),
            Ejercicio(
                name = "Lunges", desc = "Zancadas alternas para trabajar las piernas.",
                time = 40, wID = workoutIds[2].toInt()
            ),
            Ejercicio(
                name = "Glute Bridges", desc = "Elevaciones de cadera para fortalecer glúteos.",
                time = 45, wID = workoutIds[2].toInt()),
            Ejercicio(
                name = "Calf Raises", desc = "Elevaciones de talones para trabajar los gemelos.",
                time = 40, wID = workoutIds[2].toInt()),
            Ejercicio(
                name = "Wall Sit", desc = "Sentadilla isométrica apoyado contra una pared.",
                time = 45, wID = workoutIds[2].toInt()),

            // CARDIO (3)
            Ejercicio(
                name = "High Knees", desc = "Carrera en el sitio elevando las rodillas.",
                time = 30, wID = workoutIds[3].toInt()
            ),
            Ejercicio(
                name = "Jumping Jacks", desc = "Saltos coordinados para aumentar las pulsaciones.",
                time = 40, wID = workoutIds[3].toInt()
            ),
            Ejercicio(
                name = "Butt Kicks", desc = "Carrera en el sitio llevando los talones hacia los glúteos.",
                time = 30, wID = workoutIds[3].toInt()
            ),
            Ejercicio(
                name = "Mountain Climbers", desc = "Escaladores para mejorar la resistencia cardiovascular.",
                time = 40, wID = workoutIds[3].toInt()
            ),
            Ejercicio(
                name = "Skaters", desc = "Saltos laterales simulando el movimiento de un patinador.",
                time = 40, wID = workoutIds[3].toInt()
            ),

            // CORE TRAINING (4)
            Ejercicio(
                name = "Plank", desc = "Plancha abdominal para fortalecer el core.",
                time = 45, wID = workoutIds[4].toInt()
            ),
            Ejercicio(
                name = "Crunches", desc = "Abdominales cortos para trabajar el recto abdominal.",
                time = 40, wID = workoutIds[4].toInt()
            ),
            Ejercicio(
                name = "Russian Twists", desc = "Giros de tronco para trabajar los oblicuos.",
                time = 40, wID = workoutIds[4].toInt()
            ),
            Ejercicio(
                name = "Leg Raises", desc = "Elevaciones de piernas para trabajar el abdomen inferior.",
                time = 40, wID = workoutIds[4].toInt()
            ),
            Ejercicio(
                name = "Bicycle Crunches", desc = "Abdominales alternos llevando codo y rodilla contrarios.",
                time = 45, wID = workoutIds[4].toInt()
            ),

            // HIIT TRAINING (5)
            Ejercicio(
                name = "Burpees", desc = "Ejercicio explosivo de cuerpo completo.",
                time = 30, wID = workoutIds[5].toInt()
            ),
            Ejercicio(
                name = "Jump Squats", desc = "Sentadillas con salto para trabajar potencia.",
                time = 30, wID = workoutIds[5].toInt()
            ),
            Ejercicio(
                name = "Mountain Climbers", desc = "Escaladores a ritmo rápido.",
                time = 30, wID = workoutIds[5].toInt()
            ),
            Ejercicio(
                name = "High Knees", desc = "Carrera rápida elevando las rodillas.",
                time = 30, wID = workoutIds[5].toInt()
            ),
            Ejercicio(
                name = "Push Ups", desc = "Flexiones para trabajar fuerza del tren superior.",
                time = 30, wID = workoutIds[5].toInt()
            ),

            // FAT BURNING (6)
            Ejercicio(
                name = "Jumping Jacks", desc = "Saltos para activar el sistema cardiovascular.",
                time = 45, wID = workoutIds[6].toInt()
            ),
            Ejercicio(
                name = "Squat Pulses", desc = "Pequeñas flexiones repetidas en posición de sentadilla.",
                time = 40, wID = workoutIds[6].toInt()
            ),
            Ejercicio(
                name = "Skaters", desc = "Saltos laterales para trabajar piernas y resistencia.",
                time = 40, wID = workoutIds[6].toInt()
            ),
            Ejercicio(
                name = "Mountain Climbers", desc = "Escaladores para elevar las pulsaciones.",
                time = 45, wID = workoutIds[6].toInt()
            ),
            Ejercicio(
                name = "Burpees", desc = "Movimiento completo de fuerza y resistencia.",
                time = 40, wID = workoutIds[6].toInt()
            ),

            // STRENGTH TRAINING (7)
            Ejercicio(
                name = "Push Ups", desc = "Flexiones controladas para desarrollar fuerza.",
                time = 45, wID = workoutIds[7].toInt()
            ),
            Ejercicio(
                name = "Squats", desc = "Sentadillas para desarrollar fuerza en piernas.",
                time = 50, wID = workoutIds[7].toInt()
            ),
            Ejercicio(
                name = "Lunges", desc = "Zancadas para fortalecer cada pierna.",
                time = 45, wID = workoutIds[7].toInt()
            ),
            Ejercicio(
                name = "Plank", desc = "Plancha isométrica para fortalecer el abdomen.",
                time = 60, wID = workoutIds[7].toInt()
            ),
            Ejercicio(
                name = "Pike Push Ups", desc = "Flexiones inclinadas para desarrollar fuerza en hombros.",
                time = 40, wID = workoutIds[7].toInt()
            ),

            // BEGINNER FITNESS (8)
            Ejercicio(
                name = "Marching in Place", desc = "Marcha suave en el sitio para comenzar a moverse.",
                time = 30, wID = workoutIds[8].toInt()
            ),
            Ejercicio(
                name = "Bodyweight Squats", desc = "Sentadillas básicas utilizando el peso corporal.",
                time = 30, wID = workoutIds[8].toInt()
            ),
            Ejercicio(
                name = "Wall Push Ups", desc = "Flexiones contra la pared para principiantes.",
                time = 30, wID = workoutIds[8].toInt()
            ),
            Ejercicio(
                name = "Standing Knee Raises", desc = "Elevaciones alternas de rodillas de pie.",
                time = 30, wID = workoutIds[8].toInt()
            ),
            Ejercicio(
                name = "Standing Side Bends", desc = "Inclinaciones laterales del tronco.",
                time = 30, wID = workoutIds[8].toInt()
            ),

            // STRETCHING (9)
            Ejercicio(
                name = "Neck Stretch", desc = "Estiramiento suave de los músculos del cuello.",
                time = 30, wID = workoutIds[9].toInt()
            ),
            Ejercicio(
                name = "Shoulder Stretch", desc = "Estiramiento de hombros cruzando el brazo.",
                time = 30, wID = workoutIds[9].toInt()
            ),
            Ejercicio(
                name = "Hamstring Stretch", desc = "Estiramiento de la parte posterior de los muslos.",
                time = 40, wID = workoutIds[9].toInt()
            ),
            Ejercicio(
                name = "Quadriceps Stretch", desc = "Estiramiento de los cuádriceps.",
                time = 30, wID = workoutIds[9].toInt()
            ),
            Ejercicio(
                name = "Child's Pose", desc = "Postura de descanso para estirar espalda y caderas.",
                time = 45, wID = workoutIds[9].toInt()
            )
        )

        db.getEjercicioDao().insertEjercicios(lstEjercicios)

    }
    }


