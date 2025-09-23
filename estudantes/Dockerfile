# Dockerfile para o serviço de estudantes
FROM eclipse-temurin:17-jdk-alpine

# Definir diretório de trabalho
WORKDIR /app

# Copiar arquivos de dependências
COPY pom.xml .
COPY src ./src

# Instalar Maven
RUN apk update && \
    apk add --no-cache maven && \
    rm -rf /var/cache/apk/*

# Compilar a aplicação
RUN mvn clean package -DskipTests

# Expor a porta
EXPOSE 8081

# Comando para executar a aplicação
CMD ["java", "-jar", "target/estudantes-0.0.1-SNAPSHOT.jar"]
