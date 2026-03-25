# 💳 Pagamento Seguro API - Azure Cloud & Java 21

Esta é uma **API de Microsserviços de Pagamento** desenvolvida como projeto final para o bootcamp da **DIO**. O projeto foca-se em práticas modernas de desenvolvimento, utilizando **Java 21**, arquitetura de contentores e segurança avançada através de um **API Gateway na Azure**.

---

## 🚀 Tecnologias e Inovações

* **Java 21 (LTS):** Utilização de *Records* para representação de dados imutáveis (DTOs), garantindo um código mais limpo e performático.
* **Spring Boot 3.2.2:** Base do ecossistema para criação de APIs REST rápidas e robustas.
* **Docker:** Conteinerização da aplicação utilizando imagens leves (*Alpine*) para otimizar o deploy na nuvem.
* **SpringDoc OpenAPI (Swagger):** Documentação automática e interativa dos endpoints.
* **Microsoft Azure:**
    * **Azure Container Registry (ACR):** Armazenamento privado da imagem Docker.
    * **Azure Container Apps:** Hospedagem *Serverless* com escalabilidade automática.
    * **Azure API Management (APIM):** Camada de Gateway para governança, monitorização e segurança.

---

## 🏗️ Arquitetura na Nuvem

A solução foi desenhada para ser resiliente e segura, separando a infraestrutura de execução da camada de exposição pública.



1.  **Segurança em Camadas:** O Container App não é exposto diretamente ao utilizador final sem proteção.
2.  **API Gateway:** O Azure APIM atua como a "fachada" única, onde aplicamos políticas de controlo.
3.  **Imutabilidade:** O deploy é baseado em imagens Docker, garantindo que o ambiente de teste seja idêntico ao de produção.

---

## 🔗 Links de Acesso

Utiliza os links abaixo para validar e testar a implementação:

| Recurso | URL de Acesso |
| :--- | :--- |
| **Documentação (Swagger UI)** | [Explorar API no Swagger](https://api-pagamento-segura.grayhill-990de313.eastus.azurecontainerapps.io/swagger-ui/index.html) |
| **Gateway Seguro (Produção)** | [Aceder via Azure APIM](https://apim-nathan-dev-001.azure-api.net/pagamento/api/v1/pagamentos) |
| **Definição OpenAPI (JSON)** | [Ver v3/api-docs](https://api-pagamento-segura.grayhill-990de313.eastus.azurecontainerapps.io/v3/api-docs) |

---
