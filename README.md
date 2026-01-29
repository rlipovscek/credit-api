# Credit API – Desafio Técnico

## Visão Geral
Este projeto consiste em uma **API REST** desenvolvida em **Spring Boot** para consulta de **créditos constituídos**.
A API permite buscar créditos pelo **número da NFS-e** ou pelo **número do crédito**, retornando informações fiscais e financeiras.

O objetivo é demonstrar boas práticas de desenvolvimento, organização de código e uso de tecnologias atuais.

Para acesso ao front do projeto acesse: [credit-app](https://github.com/rlipovscek/credit-app)

---

## Executando o projeto

### 1. Subir dependências (PostgreSQL + Kafka)

O projeto utiliza **PostgreSQL** e **Kafka** via Docker.
Para iniciar os serviços necessários, execute:

A comunicação entre os containers é feito pela rece **credito-net** então devemos cria-la

```bash
docker network create credito-net
```

Então subimos a infra e o projeto para acesso via docker

```bash
docker compose up -d
```

Isso irá subir:

* Banco de dados PostgreSQL
* Broker Kafka
* Kafka UI (para inspeção de mensagens)
* Aplicação JAVA
* Rede para comunicação entre os containers

---

### 2. Iniciar a aplicação Spring Boot

Com os serviços já em execução, inicie a aplicação utilizando o profile **dev**:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

A aplicação estará disponível em:

```
http://localhost:8080/api
```

---

### 3. Consultar os logs enviados ao Kafka

Os logs da aplicação são publicados automaticamente no Kafka.

Para visualizá-los:

1. Acesse o **Kafka UI**:

   ```
   http://localhost:8085
   ```
2. Selecione o cluster **local**
3. Vá em **Topics**
4. Selecione o tópico:

   ```
   app.logs
   ```
5. Clique em **Messages** para visualizar os eventos de log publicados


---
## Documentação

O acesso a documentação do projeto está disponível em

   ```
   http://localhost:8080/api/swagger-ui/index.html
   ```

Para a consulta por nota fiscal devemos usar o curl:

   ```
   curl --location 'http://localhost:8080/api/creditos/7891011' \
--header 'accept: application/json'
   ```

Para consulta por número do creduto devemos usar a cunsulta peo curl:

   ```
   curl --location 'http://localhost:8080/api/creditos/credito/123456' \
--header 'accept: application/json'
   ```

---

## Objetivo do Desafio
- Desenvolver uma API REST para consulta de créditos constituídos
- Implementar os endpoints solicitados
- Utilizar boas práticas de arquitetura e código limpo
- Disponibilizar testes automatizados
- Permitir execução via Docker
- (Opcional) Publicar eventos de auditoria via mensageria

---

## Tecnologias Utilizadas

### Back-end
- Java 21 (LTS)
- Spring Boot 3.5.x
- Spring Web
- Spring Data JPA (Hibernate)
- Spring Validation
- Maven

### Banco de Dados
- PostgreSQL

### Mensageria (Desafio adicional)
- Apache Kafka

### Testes
- JUnit 5
- Mockito

### Infraestrutura
- Docker
- Docker Compose

---

## Arquitetura
A aplicação segue uma **arquitetura em camadas**, inspirada em princípios de Clean Architecture:

![img_1.png](img_1.png)

- **Controller**: exposição da API REST
- **Service**: regras de negócio e casos de uso
- **Repository**: acesso a dados
- **Domain**: entidades de negócio
- **Infrastructure**: integrações externas (banco, mensageria)
---
