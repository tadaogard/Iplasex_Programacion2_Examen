# Medidores App - Taller 4 Examen Final

**Programación II**

---

## 1. Introducción

Este proyecto presenta el desarrollo de una aplicación Android para el registro de lecturas de medidores de servicios básicos (agua, luz y gas). La aplicación fue desarrollada utilizando:

- **Kotlin** con Jetpack Compose para la interfaz de usuario
- **Room** para la persistencia de datos en SQLite
- **Programación Orientada a Objetos** para la estructura del código

---

## 2. Requerimientos del Proyecto

La empresa necesitaba una aplicación que permitiera a los usuarios registrar las lecturas de los medidores de agua, luz y gas en sus hogares.

### Requerimientos funcionales:
- Registrar el tipo de gasto (agua, luz o gas)
- Registrar el valor indicado por el medidor
- Registrar la fecha de la lectura
- Mostrar listado de mediciones registradas
- Mostrar formulario para ingresar nuevos registros
- Persistencia de datos con SQLite (Room)
- Soporte para inglés y español

---

## 3. Arquitectura de la Solución

### 3.1 Patrón de Arquitectura

Se utilizó el patrón **MVVM** (Model-View-ViewModel) junto con **Repository Pattern**:

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│    View     │────▶│  ViewModel  │────▶│ Repository  │
│  (Compose)  │     │ (StateFlow) │     │   (Data)    │
└─────────────┘     └─────────────┘     └─────────────┘
                                                  │
                                                  ▼
                                          ┌─────────────┐
                                          │    Room     │
                                          │  (SQLite)   │
                                          └─────────────┘
```

### 3.2 Estructura de Paquetes

```
app/src/main/java/com/medidores/app/
├── data/
│   ├── local/           # Room (Entity, DAO, Database)
│   └── repository/     # Repositorio y modelos de dominio
├── viewmodel/          # ViewModel con estado
├── ui/
│   ├── screens/        # Pantallas Compose
│   └── theme/          # Tema y colores
└── navigation/         # Componente de navegación
```

---

## 4. Tecnologías Utilizadas

| Tecnología | Uso en el proyecto |
|------------|-------------------|
| **Kotlin** | Lenguaje principal de programación |
| **Jetpack Compose** | Interfaces de usuario modernas |
| **Room** | Persistencia de datos SQLite |
| **Navigation Compose** | Navegación entre pantallas |
| **ViewModel + StateFlow** | Gestión de estado reactivo |
| **Corrutinas** | Operaciones asincrónicas |
| **Material 3** | Componentes de UI |

---

## 5. Pantallas de la Aplicación

### 5.1 Pantalla de Listado (ListScreen)
- Muestra las lecturas registradas en un **LazyColumn**
- Cada elemento muestra: icono del tipo, valor y fecha
- **FAB** para navegar al formulario de registro

### 5.2 Pantalla de Formulario (FormScreen)
- Selector de tipo de medidor (agua, luz, gas) con iconos
- Campo de texto para el valor del medidor
- Selector de fecha con **DatePicker**
- Validación de campos obligatorios
- Botones para guardar y cancelar

---

## 6. Funcionalidades Implementadas

- [x] Registro de lecturas de medidores (agua, luz, gas)
- [x] Visualización de lista con LazyColumn
- [x] Formulario para agregar nuevas lecturas
- [x] Selección de tipo con iconos representativos
- [x] Selector de fecha con DatePicker
- [x] Validación de campos del formulario
- [x] Persistencia de datos con Room
- [x] Navegación entre pantallas
- [x] Soporte para inglés y español
- [x] Manejo de estado con ViewModel y StateFlow
- [x] Operaciones asincrónicas con corrutinas

---

## 7. Recursos

### 7.1 Textos (i18n)
- `res/values/strings.xml` - Textos en inglés
- `res/values-es/strings.xml` - Textos en español

### 7.2 Drawables
- `ic_water_drop.xml` - Icono de agua
- `ic_electricity.xml` - Icono de luz
- `ic_gas.xml` - Icono de gas

---

## 8. Construcción del Proyecto

### Requisitos previos:
- Android SDK 34+
- Java 17
- Gradle 8.2

### Compilar el proyecto:

```bash
# En Windows
.\gradlew.bat assembleDebug

# En Linux/Mac
./gradlew assembleDebug
```

### APK generado:
`app/build/outputs/apk/debug/app-debug.apk`

---

## 9. Documentación del Código

El código incluye documentación KDoc en las clases principales:

- **Entity** (`MeterReadingEntity.kt`) - Descripción de campos
- **DAO** (`MeterReadingDao.kt`) - Métodos de acceso a datos
- **Database** (`MeterDatabase.kt`) - Configuración de Room
- **Repository** (`MeterReadingRepository.kt`) - Abstracción de datos
- **ViewModel** (`MeterViewModel.kt`) - Lógica de presentación
- **Screens** (`ListScreen.kt`, `FormScreen.kt`) - Interfaces de usuario

---

*Desarrollado como parte del Taller 4 - Examen Final de Programación II*