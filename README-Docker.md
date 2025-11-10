# Guia rápido: Dockerizar e executar o projeto Spring Boot

Este repositório contém um serviço Spring Boot (Java 21, Spring Boot 3.5.x) com endpoints REST para operações aritméticas.
A seguir, o passo a passo de build e execução em Docker.

## 1) Pré‑requisitos
- Docker 24+
- (Opcional) Java/Maven local apenas para rodar testes antes, mas **não é necessário** para o build da imagem

## 2) Estrutura recomendada
Coloque este `Dockerfile` e o `.dockerignore` na raiz do projeto (mesmo nível do `pom.xml`).

## 3) Build da imagem
```bash
docker build -t seuuser/firstperformancetest:latest .
```

## 4) Executar o container
```bash
docker run -d --name calc-api -p 8080:8080 seuuser/firstperformancetest:latest
```

## 5) Testes rápidos
Swagger/OpenAPI (springdoc): http://localhost:8080/swagger-ui/index.html  
OpenAPI JSON: http://localhost:8080/v3/api-docs

Exemplos via curl (JSON):
```bash
curl -s -X POST http://localhost:8080/api/v1/add       -H "Content-Type: application/json"       -d '{"a": 2, "b": 3}'

curl -s -X POST http://localhost:8080/api/v1/subtract       -H "Content-Type: application/json"       -d '{"a": 10, "b": 4}'

curl -s -X POST http://localhost:8080/api/v1/multiply       -H "Content-Type: application/json"       -d '{"a": 6, "b": 7}'

curl -s -X POST http://localhost:8080/api/v1/divide       -H "Content-Type: application/json"       -d '{"a": 10, "b": 2}'

curl -s -X POST http://localhost:8080/api/v1/pow       -H "Content-Type: application/json"       -d '{"a": 2, "b": 8}'
```

> Observação: As propriedades em `application.properties` permitem ajustar escala, arredondamento e política de divisão por zero via envs
(`APP_CALCULATOR_SCALE`, etc., usando a conversão padrão do Spring Boot). Se quiser passar por variável:
```bash
docker run -d --name calc-api -p 8080:8080       -e APP_CALCULATOR_SCALE=4       -e APP_CALCULATOR_ROUNDING_MODE=HALF_UP       -e APP_CALCULATOR_FAIL_ON_DIVIDE_BY_ZERO=true       seuuser/firstperformancetest:latest
```

## 6) Dicas de produção
- Adotar `USER` não‑root (já configurado).
- Variáveis sensíveis via `-e` ou `--env-file` (não commitar no git).
- `HEALTHCHECK` pode ser adicionado se o projeto tiver Actuator.
- Fazer scan de imagem (trivy/grype) e atualização regular do JRE base.
