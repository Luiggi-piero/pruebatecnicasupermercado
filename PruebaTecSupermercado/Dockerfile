# Indicamos que es lo que tiene que hacer docker dentro de su contenedor

# Imagen base, version de java development kit, slim: la version pequen/menos tamanio
FROM openjdk:17-jdk-slim

# Argumento
# - Utilizamos un archivo .jar
# - Toma en cuenta el ejecutable(jar) que se creara en la carpeta target
# - Nombre del ejecutable: pruebaTecSupermercado
# - Version: 0.0.1
ARG JAR_FILE=target/PruebaTecSupermercado-0.0.1.jar

# - Hacemos una copia del jar generado anteriormente
# - Nombre de la copia: app_pruebatecsuper.jar
COPY ${JAR_FILE} app_pruebatecsuper.jar

# - Expuesto en el puerto 8080
# - Expone la app en ese puerto
EXPOSE 8080

# - Punto de entrada: Usamos java jar y el archivo jar en cuestion
ENTRYPOINT ["java", "-jar", "app_pruebatecsuper.jar"]