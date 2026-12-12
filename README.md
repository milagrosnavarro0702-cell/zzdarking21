# Proyect zzdarkking21

Mod cliente para **Minecraft Java 1.21.1**, **Fabric** y **Java 21**.

## Estado actual
- Estructura inicial Fabric.
- Menú con Right Shift.
- Configuración guardada en `config/hitboxplus.json`.
- Control de grosor y color de puntas en el menú.
- Centro de las líneas definido como blanco.
- Control del tamaño del cuadradito central reservado en la configuración.
- Validación básica de los metadatos y archivos JSON.
- Workflow de GitHub Actions preparado para compilar con Gradle 8.12.

## Importante
El renderizado personalizado de las líneas gruesas y del cuadradito azul cielo todavía está pendiente. El control de grosor y el tamaño del cuadradito ya se guardan, pero no deben considerarse funcionales en pantalla hasta que se implemente y pruebe el renderizador.

El workflow de GitHub no se ejecutará hasta subir este proyecto a la rama `main`. Este ZIP no contiene un JAR compilado.

## Compilación local en Windows
Ejecuta `build.bat`. El script descarga Gradle 8.12 si hace falta y ejecuta `clean build`.
