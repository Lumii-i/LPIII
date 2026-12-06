# Laboratorio 10 - Java Swing Avanzado

- AppProducto: binding de datos manual (Producto).
- AppTemperaturas: gráfico de líneas con Graphics2D.
- AppSonidos: efectos de sonido. Requiere aplausos.wav, campana.wav y explosion.wav en la carpeta desde donde se ejecuta.
- mvc_contactos/: agenda MVC con SQLite. Requiere sqlite-jdbc (.jar) en el classpath. Ejecutar App.

Compilar: javac *.java
Ejecutar: java AppProducto (o AppTemperaturas, AppSonidos)
MVC: cd mvc_contactos && javac *.java && java -cp .:sqlite-jdbc.jar App
