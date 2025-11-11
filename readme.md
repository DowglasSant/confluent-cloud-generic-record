# 🧩 Base Project — Kafka + Confluent Cloud + Avro (GenericRecord)

Este projeto serve como **código base** para trabalhar com **mensagens Avro** em tópicos do **Confluent Cloud**, utilizando **Kafka Consumer** com `GenericRecord` e conversão para DTOs com **MapStruct**.

---

## 🚀 Objetivo

O propósito deste projeto é demonstrar uma estrutura simples e funcional para:

- Consumir mensagens em **Avro** de um tópico Kafka hospedado no **Confluent Cloud**.
- Decodificar os dados utilizando **GenericRecord**.
- Converter o payload recebido (`after`) para um DTO Java com o **MapStruct**.
- Ignorar mensagens de snapshot (operação `"r"`) geradas pelo **Debezium**.

---

## ⚙️ Stack principal

| Tecnologia | Função |
|-------------|--------|
| **Spring Boot** | Base do projeto e gerenciamento de beans |
| **Spring Kafka** | Consumo das mensagens do Confluent Cloud |
| **Apache Avro** | Serialização e schema dos eventos |
| **Confluent Schema Registry** | Registro e versionamento dos schemas Avro |
| **Debezium** | Geração de eventos CDC (Change Data Capture) |
| **MapStruct** | Conversão do `GenericRecord` para DTO Java |
| **Lombok** | Redução de boilerplate em DTOs e mapeadores |
