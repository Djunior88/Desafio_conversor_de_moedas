# 💱 Conversor de Moedas em Java

Projeto desenvolvido em **Java** que consome uma API de taxas de câmbio para realizar conversões de moedas em tempo real diretamente pelo **terminal (console)**.

Este projeto foi desenvolvido como desafio de programação com o objetivo de praticar:

* Consumo de APIs
* Requisições HTTP em Java
* Manipulação de JSON
* Estruturação de código
* Interação com o usuário via terminal

---

# 📌 Funcionalidades

O programa permite realizar conversões entre moedas utilizando dados atualizados de uma API.

Conversões disponíveis:

* USD → BRL
* BRL → USD
* USD → ARS
* ARS → USD
* USD → COP
* COP → USD

O usuário escolhe a conversão através de um **menu interativo no console**.

---

# 🖥️ Exemplo de execução

<img src="img/menu.png" width="600">

Exemplo no terminal:

```
=== CONVERSOR DE MOEDAS ===

1 - USD -> BRL
2 - BRL -> USD
3 - USD -> ARS
4 - ARS -> USD
5 - USD -> COP
6 - COP -> USD
7 - Sair

Escolha uma opção: 1
Digite o valor: 10

Valor convertido: 51.20 BRL
```

---

# 🚀 Tecnologias utilizadas

* Java 17
* HTTP Client (Java)
* Gson
* API ExchangeRate
* JSON

---

# 🌐 API utilizada

Este projeto utiliza a API:

https://www.exchangerate-api.com/

Ela fornece taxas de câmbio atualizadas para diversas moedas.

Exemplo de requisição utilizada:

```
https://v6.exchangerate-api.com/v6/SUA_CHAVE/pair/USD/BRL
```

---

# 📂 Estrutura do projeto

```
ConversorMoedas
│
├── src
│   ├── Main.java
│   └── ConversorMoeda.java
│
├── img
│   └── menu.png
│
└── README.md
```

---

# ⚙️ Como executar o projeto

### 1️⃣ Clonar o repositório

```
git clone https://github.com/seu-usuario/conversor-moedas
```

---

### 2️⃣ Abrir o projeto em uma IDE Java

Você pode usar:

* IntelliJ IDEA
* Eclipse
* VS Code

---

### 3️⃣ Adicionar a biblioteca Gson

Baixe a biblioteca no Maven Central:

https://mvnrepository.com/artifact/com.google.code.gson/gson

Ou adicione como dependência no projeto.

---

### 4️⃣ Inserir sua chave da API

Na classe `ConversorMoeda`, substitua:

```
private String chaveApi = "SUA_CHAVE_AQUI";
```

Pela sua chave da API.

---

### 5️⃣ Executar o programa

Execute a classe:

```
Main.java
```

---

# 📚 Aprendizados

Durante o desenvolvimento deste projeto foram praticados conceitos importantes como:

* Programação orientada a objetos
* Consumo de APIs REST
* Manipulação de JSON com Gson
* Requisições HTTP em Java
* Interação com o usuário no console

---


