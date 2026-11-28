# TP-INTEGRADOR-POO-GUITIAN-GABRIEL
<p align="center">
  <img src="https://img.icons8.com/ios/50/000000/university.png" alt="University" width="60"/>
</p>
<p align="center">
  <strong>Sistema de Gestión Académica Universitaria</strong><br>
  Proyecto Integrador Programación Orientada a Objetos
</p>

## 📖 Descripción
Aplicación de escritorio construida con **Java Swing** que implementa un sistema completo de gestión académica universitaria. El proyecto demuestra la aplicación de patrones de diseño fundamentales en la resolución de problemas reales de un entorno universitario.

## ✨ Características Principales
| Característica | Descripción |
| :--- | :--- |
| 👨‍🎓 **Gestión de Alumnos** | Registro y validación de estudiantes con DNI y legajo |
| 🎓 **Planes de Estudios** | Alta de carreras usando patrón **Builder** |
| 📋 **Inscripción a Carreras** | Prevención de matrícula doble por estudiante |
| 📚 **Inscripción a Materias** | Validación de correlativas y condiciones de ingreso |
| 📊 **Gestión de Cursadas** | Seguimiento completo usando **patrón State** (7 estados) |
| 🎓 **Verificación de Graduación** | Evaluación de requisitos completos para título |

## 🏗️ Arquitectura y Patrones de Diseño
El proyecto aplica los siguientes patrones de manera intentional:

| Patrón | Aplicación |
| :--- | :--- |
| **MVC** | Separación clara entre modelo, vista y controlador |
| **State** | 7 clases de estado para transiciones de cursada |
| **Strategy** | 5 condiciones de inscripción (A, B, C, D, E) |
| **Builder** | Construcción flexible de planes de estudios |
| **CardLayout** | Navegación entre 6 vistas en la ventana principal |

## 📂 Estructura del Proyecto
```
src/
├── model/              → Entidades + patrones (Alumno, Carrera, Materia, Cursada, Estado/Strategy/Builder)
├── service/            → Implementación de SistemaAcademico + excepciones personalizadas
├── ui/view/            → Formularios Swing (.form) y clase AppUi (punto de entrada)
└── ui/controller/      → Controladores MVC que conectan vistas con el servicio
```

## 🛠️ Tecnologías Utilizadas
- **Java 17+** (o JDK 8+ compatible)
- **Swing** - Interfaz gráfica desktop
- **IntelliJ IDEA** con UI Designer (archivos `.form` visuales)
- Sin herramienta de build externa (Maven/Gradle - proyecto nativo IntelliJ)

## ⚡ Cómo Ejecutar
1. **Abrir en IntelliJ IDEA**
2. **Configurar JDK** en el proyecto
3. **Compilar**: `Build → Build Project` (`Ctrl+F9`)
4. **Ejecutar**: `AppUi.java` como clase main o clic derecho → `Run 'AppUi.main()'`
5. La ventana principal aparecerá con 6 pestañas de navegación

## 🚀 Próximos Pasos / Mejoras
- [ ] Agregar persistencia (base de datos H2/SQLite)
- [ ] Implementar tests unitarios con JUnit 5
- [ ] Agregar validación de entrada de datos más robusta

## 👨‍💻 Autor
Proyecto desarrollado como **TP Integrador** -
Enfocado en la aplicación práctica de patrones de diseño OOP

---

<p align="center">
  <sub>Hecho con ☕ y patrones de diseño en Java Swing</sub>
</p>