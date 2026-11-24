package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val intent = Intent(this, Login::class.java)
        startActivity(intent)

        val db = RoomDB(this)
        lifecycleScope.launch(Dispatchers.IO) {
            val dao = db.getWorkoutDao()

            if (dao.getWorkoutCount() == 0) {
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
                db.getWorkoutDao().insertWorkouts(workouts)


            }
        }

    }
}