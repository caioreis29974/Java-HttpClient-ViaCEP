<h1>🌐 Java-HttpClient-ViaCEP</h1>
<p>
 Este repositório contém um projeto de demonstração simples em Java, focado no consumo da API pública <a href="https://viacep.com.br/">ViaCEP</a> utilizando o cliente HTTP padrão da linguagem.
</p>

<p>
O objetivo principal é demonstrar a correta implementação de requisições HTTP GET síncronas usando o `java.net.http.HttpClient` (disponível a partir do Java 11) e o tratamento básico de exceções.
</p>

---

## 🛠️ Tecnologias e Recursos

* **Linguagem:** Java (Requer versão 11 ou superior).
* **Cliente HTTP:** `java.net.http.HttpClient` (API nativa).
* **API Consumida:** ViaCEP.
* **Ambiente:** Aplicação de Linha de Comando (CLI).

## ✨ Funcionalidades

O programa solicita ao usuário que digite um número de CEP (Código de Endereçamento Postal), constrói a URL de consulta e exibe o Status Code da resposta, juntamente com o corpo JSON completo retornado pela API.

## 🚀 Como Executar

Para rodar o projeto, você precisa ter o JDK 11+ instalado e configurado no seu sistema.

### 1. Compilação

Navegue até o diretório raiz do projeto (`ApiConsumer.java`) e compile o arquivo:

```bash
javac ApiConsumer.java
```

### 2. Execução

Execute a classe principal. O programa pedirá para você digitar o CEP:

``` bash
 java ApiConsumer
```

Exemplo de Saída:

``` bash 
Digite o cep para busca: 01001000
Status Code: 200
Response: 
{
  "cep": "01001-000",
  "logradouro": "Praça da Sé",
  "complemento": "lado ímpar",
  "bairro": "Sé",
  "localidade": "São Paulo",
  "uf": "SP",
  "ibge": "3550308",
  "gia": "1004",
  "ddd": "11",
  "siafi": "7107"
}
```

---

## ⚠️ Tratamento de Erros

O código inclui um bloco try-catch para lidar com exceções comuns de rede e I/O (Input/Output) que podem ocorrer durante a tentativa de conexão HTTP.

## 📄 Licença

Este projeto está sob a  <a href="LICENSE">MIT License.</a>
