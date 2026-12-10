# syntax=docker/dockerfile:1
#
# Docker para o projeto Supermercado (Jakarta EE 10, Servlet 6.0, JSP/JSTL, JDBC MySQL)
# MANTÉM Apache Tomcat 10.1 + Java 17. NÃO modifica nenhuma parte do projeto; só gera e copia o WAR.
#
# Build:
#   docker build -t supermercado .
# Run (DB REMOTA; não usar localhost de dentro do container):
#   docker run -p 8080:8080 \
#     -e DB_URL='jdbc:mysql://<HOST>:<PORT>/supermercado_isa_yuri?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo' \
#     -e DB_USER='<USER>' -e DB_PASSWORD='<PASS>' -e DB_DRIVER='com.mysql.cj.jdbc.Driver' \
#     supermercado
# App: http://localhost:8080/   (ROOT.war = contexto raiz; no Render usa a variavel $PORT)

# ---------- Stage 1: build ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src

# cache de dependências
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline || true

# copiar o projeto (NÃO altera nada; só lê)
COPY src ./src

# gerar WAR. (Se o pom tiver maven-antrun p/ C:\glassfish7 no .zip original,
#  no container Linux ele só cria um dir 'C:' e NÃO quebra; no Dockerfile não removemos nada do projeto.)
RUN mvn -q clean package -DskipTests

# ---------- Stage 2: runtime ----------
FROM tomcat:10.1-jdk17
# Apache Tomcat 10.1 + Java 17 oficiais; CMD herdado (catalina.sh run). NÃO modifica a app.

# (opcional) remover apps default do Tomcat; não toca no seu projeto
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar como ROOT.war: contexto raiz "/" (URL publica do Render sem /Supermercado).
# O WAR montado pelo Maven ja traz o JSTL (org.glassfish.web) em WEB-INF/lib;
# sem ele as paginas com <c:...> dao 500 "JSTL uri cannot be resolved" no Tomcat.
COPY --from=build /src/target/Supermercado.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

# Render: o servico deve escutar em $PORT (padrao 10000). Troca a porta do Connector
# no start; localmente sem $PORT mantem 8080.
CMD sed -i "s/port=\"8080\"/port=\"${PORT:-8080}\"/" /usr/local/tomcat/conf/server.xml && exec catalina.sh run
