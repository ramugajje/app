FROM ramugajje/app:latest
COPY target/app.jar app.jar
CMD java -jar app.jar
EXPOSE 8080
