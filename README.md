En este proyecto hicimos **todos** los apartados que pide la rúbrica incluyendo sonidos al iniciar la app y al pulsar botones,
layouts(en la pantalla de login y workouts) para tablets que podrás visualizar si poner el móvil en modo horizontal.
Las CRUDs en modo administrador se hacen con un layout diferente a lo esperado aunque 100% funcional, unicamente
agregamos botones de funcionalidad a los layouts ya existentes que solo son visibles en el modo administrador.

El código incluye comprobaciones de formato de fecha aunque no usemos un calendario para seleccionarlo, por esta razón
damos la fecha como un campo funcional, incluimos mensaje de error en caso de no ingresar la fecha correctamente o en cualquier
caso que lleve a error.

Hicimos uso de bloques try-catch.

Utilizamos activities para el cambio de ventanas pero también usamos un fragment para mostrar la cabecera y reutilizar el código,
también reutilizamos los layouts del apartado cliente de modo que el entrenador solo tiene nuevas funciones.

aunque hemos nombrado identificadores y variables en castellano, hemos añadido esas palabras al diccionario del proyecto para evitar
los warnings, sin embargo, reconocemos que lo mejor es hacer el código en inglés.

En la parte de Registro tenemos comprobaciones de formato de correo electrónico y de nombre y apellido(solo letras). Debido a que se 
llegó a un acuerdo en clase de que el entrenador no podía registrarse no incluimos al entrenador en el registro

En el apartado de idioma hemos decidido incluir un tercer idioma, de modo que puedes cambiar entre:
**Euskera**, **Inglés** y **Castellano** debido al tiempo limitado no hemos podido comprobar que todas las traducciones 
sean completamente correctas.

Para iniciar sesión en modo cliente puedes usar las credenciales:

**mail:** alejandro@gmail.com
**password:** 1234

Al marcar los ejercicios como completado seguimos la explicación dada en clase sobre la rúbrica que al no ser posible completar el ejercicio 4 si no tienes completado el 1, 2 y 3 marcamos como completado todos los anteriores al ejercicio que estamos marcando como completado en ese momento

para que el modo claro/oscuro pueda visualizarse y se guarde hace falta presionar el botón de actualizar datos,
también para que el cambio de idioma sea persistente. Al ejecutar esta ación hace falta escribir la contraseña siempre

para iniciar sesión en modo Entrenador puedes usar las credenciales:

**mail:** carlos@gmail.com
**password:** password: 1234

la rúbrica especifica que en los ejercicios del workout muestres su descripción, no su título, por esa razón te puede
llevar a confusión si actualizas un dato en un ejercicio pero luego te muestra otro.

El proyecto tiene una estructura de carpetas en la que separa y ordena por secciones: activities, adapters, room... etc  

esperamos una puntuación máxima o cercana al 10
