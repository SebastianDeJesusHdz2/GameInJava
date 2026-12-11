# Hikari Rebellion

Juego de plataformas en Java realizado como **actividad académica para la materia de Programación Orientada a Objetos**. El ejercicio usa clases de Java para organizar estados del juego, personajes, colisiones, animaciones e interfaz.

## Jugar en Windows

Descarga [HikariRebellion.exe](https://media.githubusercontent.com/media/SebastianDeJesusHdz2/GameInJava/master/dist/HikariRebellion.exe) y ábrelo en Windows de 64 bits. El ejecutable incluye Java, música, imágenes y mapas. La primera ventana aparece después de que el programa prepare sus archivos temporales.

| Acción | Teclas |
|---|---|
| Seleccionar en el menú | ↑ / ↓ y Enter |
| Moverse | A / D o ← / → |
| Saltar | W, ↑ o Espacio |
| Golpear | R |
| Activar o silenciar música | M |
| Pausar o continuar | Esc |
| Volver a la selección de niveles | Q |

Cada nivel empieza con tres vidas. R ejecuta un golpe en la dirección del personaje. En el tercer nivel, llega a la salida antes de que te alcance el jefe.

## Créditos y licencias

La pantalla **Créditos** del menú principal reconoce a los creadores de los recursos de terceros. En [Licencias](Licencias/RECURSOS.md) puedes consultar las fuentes, los permisos verificados, los recursos con procedencia pendiente y las condiciones de cada licencia.

El juego se creó para una entrega escolar. El carácter académico y los créditos no conceden permisos adicionales sobre recursos de terceros. Si eres titular de algún recurso incluido y prefieres que se retire, abre un [issue en el repositorio](https://github.com/SebastianDeJesusHdz2/GameInJava/issues) e indica el archivo o la obra. Puedo retirar el recurso o dar de baja el repositorio si corresponde.

## Compilar desde el código

Abre el proyecto en un IDE con JDK 21, marca `src/` como carpeta de código y `Resource/` como carpeta de recursos. Ejecuta `MainPackage.Main`.

Para generar el ejecutable portable en Windows, desde PowerShell ejecuta:

```powershell
./packaging/Build-Windows.ps1 -JdkPath 'C:/ruta/al/jdk-21'
```
