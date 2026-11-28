TP-INTEGRADOR-POO-GUITIAN-GABRIEL
Descripción general
Sistema de gestión académica universitaria desarrollado en Java Swing como proyecto integrador de Programación Orientada a Objetos. Aplica patrones de diseño fundamentales para la gestión de estudiantes, carreras, inscripciones y seguimiento de cursadas.
Características principales
- ✅ Registro y gestión de alumnos (con validación de DNI/legajo)
- ✅ Alta de carreras y planes de estudios (patrón Builder)
- ✅ Inscripción a carreras (prevención de matrícula doble)
- ✅ Inscripción a materias con validación de correlaciones y condiciones de ingreso
- ✅ Gestión completa de cursadas usando patrón State (7 estados: inscripto → parcial → final → aprobado/promocionado/desaprobado)
- ✅ Verificación de requisitos de graduación
- ✅ Múltiples condiciones de inscripción usando patrón Strategy (5 estrategias A-E)
Arquitectura y patrones de diseño
Patrón
MVC
State
Strategy
Builder
CardLayout
Estructura del proyecto
src/
├── model/          → Entidades (Alumno, Carrera, Materia) + patrones
├── service/        → Implementación de SistemaAcademico + excepciones
├── ui/view/        → Formularios Swing (.form) y clase AppUi (main)
└── ui/controller/  → Controladores que conectan vistas con el servicio
Tecnologías utilizadas
- Java 17+ (o JDK 8+ compatible)
- Swing para la interfaz gráfica
- IntelliJ IDEA con UI Designer (archivos .form)
- Sin herramienta de build externa (Maven/Gradle)
Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA
2. Ensurar que tenga JDK configurado
3. Compilar: Build → Build Project o Ctrl+F9
4. Ejecutar: AppUi.java (clase main) o hacer clic derecho → Run 'AppUi.main()'
5. La ventana principal aparecerá con 6 pestañas de navegación
Próximos pasos / Mejoras sugeridas
- Agregar persistencia (base de datos H2/SQLite)
- Implementar tests unitarios con JUnit
- Agregar validación de entrada de datos más robusta
- Internacionalización de la UI
- Dockerización para despliegue
Autor
Proyecto desarrollado como TP Integrador - Patrones de Diseño OOP
