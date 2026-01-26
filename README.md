# Credit API – Desafio Técnico

## Visão Geral
Este projeto consiste em uma **API REST** desenvolvida em **Spring Boot** para consulta de **créditos constituídos**.  
A API permite buscar créditos pelo **número da NFS-e** ou pelo **número do crédito**, retornando informações fiscais e financeiras.

O objetivo é demonstrar boas práticas de desenvolvimento, organização de código e uso de tecnologias atuais.

---
## Rodar o projeto
Primeiro devemos iniciar o docker com a base de dados:

``
docker compose up -d
``

Então iniciamos a aplicação manualmente

`` mvn spring-boot:run -Dspring-boot.run.profiles=dev
``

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

Essa separação facilita manutenção, testes e evolução do sistema.

---
