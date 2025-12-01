FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/*.jar app.jar

ENV JAVA_OPTS="-Xms1g -Xmx2g -XX:MaxDirectMemorySize=2g -Dspring.profiles.active=prod"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]