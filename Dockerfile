# ---------- Build stage ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace/app

# Copia apenas o pom para resolver dependências em cache
COPY pom.xml .
RUN mvn -B -q -DskipTests dependency:go-offline

# Copia o código-fonte
COPY src ./src

# build com Maven da imagem
RUN mvn -B -q -DskipTests package

# ---------- Runtime stage ----------
FROM eclipse-temurin:21-jre-alpine
# cria usuário não-root
RUN addgroup -S spring && adduser -S spring -G spring
WORKDIR /app

# copia o JAR gerado do estágio de build
COPY --from=build /workspace/app/target/*.jar /app/app.jar

# porta exposta pela aplicação
EXPOSE 8080

# flags de JVM opcionais (GC, memória, etc.)
ENV JAVA_OPTS=""

USER spring

# inicia a aplicação
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]



