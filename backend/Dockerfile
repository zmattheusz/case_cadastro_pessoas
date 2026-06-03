# ── Estágio 1: build ──────────────────────────────────────────────────────────
# Usa uma imagem com Maven + Java 21. Compila o projeto e gera o .jar.
FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Copia só o pom.xml primeiro e baixa as dependências.
# Docker cacheia essa camada — se o pom.xml não mudar, não re-baixa tudo.
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Agora copia o código-fonte e compila (sem rodar testes aqui)
COPY src ./src
RUN mvn package -DskipTests -q

# ── Estágio 2: runtime ────────────────────────────────────────────────────────
# Imagem final muito menor — só o JRE (sem Maven, sem código-fonte)
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copia apenas o .jar gerado no estágio anterior
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
