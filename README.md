# Focus App — Gestión de sesiones
Evidencia GA7-220501096-AA2-EV01 — Jefferson Delgado

Módulo Java 21 con Swing y SQLite JDBC. Permite registrar, consultar, actualizar y eliminar sesiones. La base local se crea automáticamente. No incluye aún temporizador ni bloqueo Android. Los campos actividad, minutos y fecha son una propuesta basada en el gestor de sesiones del diagrama de despliegue previo.

## Ejecutar
Instalar JDK 21 y Maven. Abrir pom.xml en IntelliJ IDEA o ejecutar desde esta carpeta:

    mvn compile exec:java -Dexec.mainClass=com.focusapp.Main

## Pruebas
    mvn test-compile exec:java -Dexec.mainClass=com.focusapp.PruebaCRUD -Dexec.classpathScope=test

La prueba utiliza una base temporal. Para prueba manual, registrar una sesión, seleccionarla, modificarla, consultar, cerrar y reabrir para verificar persistencia y eliminarla. Probar también duración cero y actividad vacía.

## Arquitectura
Main: interfaz gráfica. Sesion: modelo y validación. SesionDAO: operaciones CRUD mediante PreparedStatement. ConexionBD: conexión JDBC y creación de tabla. Se usan clases PascalCase, métodos y variables camelCase y paquete en minúsculas.

## Publicación
Crear un repositorio vacío en GitHub. Desde esta carpeta ejecutar git remote add origin URL_REAL y git push -u origin main. Sustituir el contenido de EnlaceRepositorio.txt por la URL real antes de entregar.
