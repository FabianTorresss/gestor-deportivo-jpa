# 1. Usamos una imagen oficial de Java 17 (ajusta si usas Java 21)
FROM eclipse-temurin:17-jdk-alpine

# 2. Exponemos el puerto que configuraste
EXPOSE 8117

# 3. Copiamos el archivo .jar que generaste al compilar
# OJO: Verifica que este nombre coincida con el archivo dentro de tu carpeta "target"
COPY target/QUIZ-1.jar app.jar

# 4. Le decimos al servidor cómo arrancar la aplicación
ENTRYPOINT ["java", "-jar", "/app.jar"]