# Java incluido en el ejecutable

El ejecutable integra un runtime generado con jlink a partir de Eclipse Temurin OpenJDK 21 para Windows x64. Durante la compilación, el script conserva los avisos de los módulos incluidos en `runtime/legal/` y copia la identificación de la versión en `runtime/release`.

Eclipse Temurin OpenJDK se distribuye bajo GPL v2 con la excepción Classpath, con avisos adicionales para algunos componentes. El archivo `runtime/release` registra la versión exacta. Las publicaciones oficiales de Temurin contienen los binarios y el código fuente de cada versión. [Publicaciones y código fuente de Temurin 21](https://github.com/adoptium/temurin21-binaries/releases) · [GPL v2 con la excepción Classpath](https://openjdk.org/legal/gplv2+ce.html)
