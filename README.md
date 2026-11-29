# Calculadora básica y científica (Android · Kotlin)

Actividad 1 · Trimestre 1 · Programación Multimedia y Dispositivos Móviles (DAM2)
Autor: Fabio Cerrato

Calculadora para Android que cambia de interfaz al girar el dispositivo:

- **Vertical:** calculadora básica (suma, resta, multiplicación, división, porcentaje, cambio de signo, decimales, borrar y AC).
- **Horizontal:** calculadora científica. Añade seno, coseno y tangente (en grados o radianes), ln, log, 10ˣ, x², xʸ, √, x!, 1/x, |x|, π y e.

## Cómo está hecha

- **Cualificación de recursos:** hay dos layouts con el mismo nombre, `layout/activity_main.xml` (vertical) y `layout-land/activity_main.xml` (horizontal). El sistema elige uno u otro según la orientación.
- **View Binding:** está activado en `build.gradle.kts`, y se usa una variable `binding` de tipo `ActivityMainBinding`.
- **Null safety:** los botones científicos solo existen en el layout horizontal, por eso en `ActivityMainBinding` son nulos y se usan con `?.` (por ejemplo `binding.btnSin?.setOnClickListener(this)`).
- **Gestión de eventos:** `MainActivity` implementa `View.OnClickListener`. Los escuchadores se asignan en `onStart()` y en `onClick()` un `when` comprueba qué botón se ha pulsado. Los botones numéricos comparten una única rama que lee el texto del botón.
- **Lógica separada:** la clase `Calculadora` guarda el estado y hace los cálculos. La Activity solo gestiona la interfaz.
- **El estado se mantiene al girar:** al girar el móvil la Activity se vuelve a crear. El estado se guarda en `onSaveInstanceState()` y se recupera en `onCreate()`, así no se pierde lo que estabas calculando.
- **Internacionalización:** todos los textos están en `strings.xml`, con traducción al inglés en `values-en`.
- **Control de errores:** muestra "Error" al dividir entre 0, con raíces de negativos, logaritmos de 0 o negativos, tan(90°) o factoriales que no son válidos.
