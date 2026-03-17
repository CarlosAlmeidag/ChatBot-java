# ChatBot em Java com Spring Boot e OpenAI

Este é o primeiro escopo de um projeto pessoal, na qual contrui um ChatBot web interativo construído com **Java**, **Spring Boot** e a **API da OpenAI (ChatGPT)**. Ele permite que o usuário converse com a inteligência artificial através de uma interface web simples e responsiva rodando no navegador.

## Tecnologias Utilizadas

* **Backend:** Java 21, Spring Boot (Web)
* **Frontend:** HTML5, CSS3, JavaScript puro (Vanilla JS)
* **Integração:** API da OpenAI (`gpt-3.5-turbo`) via requisições HTTP nativas do Java.
* **Gerenciamento de Dependências:** Maven

## Estrutura do Projeto

* `Main.java`: Ponto de entrada da aplicação Spring Boot.
* `ChatController.java`: Controlador REST que recebe as requisições do frontend e repassa para o serviço da IA.
* `OpenAi.java`: Classe de serviço (Service) responsável por montar a requisição HTTP, injetar a chave de autenticação e se comunicar com a API da OpenAI.
* `src/main/resources/static/index.html`: Interface visual do chat, que se comunica com o backend via requisições assíncronas (`fetch`).

##  Como rodar o projeto localmente

### Pré-requisitos
* Java JDK 21 ou superior instalado.
* Maven instalado (ou rodar via IDE como IntelliJ/Eclipse).
* Uma chave de API válida da OpenAI.

### Passo 1: Clonar o repositório
```bash
git clone https://github.com/CarlosAlmeidag/Chatbot-em-Java
