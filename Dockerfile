FROM gradle:9.9.3-jdk21-noble AS build

WORKDIR /app

COPY . .

RUN gradle build -x test --no-daemon

FROM azul-zulu:21-jdk-debian13

WORKDIR /app

COPY --from=build /app/build/libs/*.jar /app/usuario.jar

EXPOSE 8080

CMD ["java", "-jar", "/app/usuario.jar"]


