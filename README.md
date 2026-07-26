# Sistema de gestión de vehículos - JavaFX

Proyecto Java con Ant y estructura MVC. Muestra una lista polimórfica de `Vehiculo` que contiene objetos `Automovil` y `Motocicleta` en un mismo `TableView`.

## Ejecutar desde consola

1. Instala un JDK 17 o superior y el SDK de JavaFX (por ejemplo, `javafx-sdk-21`).
2. Desde esta carpeta, ejecuta:

```powershell
ant -Djavafx.sdk.path="C:\ruta\a\javafx-sdk-21" run
```

## Ejecutar desde Apache NetBeans

1. En NetBeans usa **File > Open Project** y selecciona la carpeta `SistemaGestionVehiculosJavaFX` (no la carpeta `src`). NetBeans la reconocerá como proyecto Java con Ant.
2. En **Properties > Run**, agrega a las VM Options:

```text
--module-path "C:\ruta\a\javafx-sdk-21\lib" --add-modules javafx.controls
```

3. En **Properties > Build > Compiling**, agrega a las opciones del compilador:

```text
--module-path "C:\ruta\a\javafx-sdk-21\lib" --add-modules javafx.controls
```

4. Ejecuta `app.Main`.

## Pilares de POO demostrados

- **Clases y objetos:** `Vehiculo`, `Automovil` y `Motocicleta`; JavaFX crea `Stage`, `Scene`, `TableView`, `Button`, etc.
- **Encapsulación:** atributos privados y getters/setters; `PropertyValueFactory` consume los getters.
- **Acceso:** `public`, `private`, `protected` y default están ejemplificados.
- **Herencia y polimorfismo:** ambas subclases caben en `ObservableList<Vehiculo>` y sobrescriben `mostrarTipo()` y `getInfo()`.
- **Abstracción:** `Vehiculo` y `VistaBase` definen contratos obligatorios.
- **Interfaz:** `VehiculoController` implementa `Accionable`, usado por `setOnAction`.
