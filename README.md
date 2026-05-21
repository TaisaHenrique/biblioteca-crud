# Sistema Biblioteca CRUD

Este é um projeto em Java com Maven que implementa o modelo de um sistema de biblioteca, possuindo conexão com banco de dados MySQL e integração com a API do ViaCEP.

## 🛠️ Tecnologias Utilizadas
- **Java 11**
- **Maven** (Gerenciamento de dependências e build)
- **MySQL 8** (Banco de Dados via Docker)
- **JDBC** (Conexão com o banco)
- **ViaCEP API** (Busca de endereços)

---

## 🚀 Como Configurar e Rodar o Projeto

Siga os passos abaixo para testar a aplicação na sua máquina.

### 1. Subir o Banco de Dados (Docker)
O projeto já conta com um arquivo `docker-compose.yml` pré-configurado. Isso significa que você não precisa instalar o MySQL na sua máquina, apenas ter o Docker instalado.

Para iniciar o banco de dados e criar o banco `biblioteca` automaticamente, abra o terminal na pasta do projeto e rode:
```bash
docker-compose up -d
```

*(Para parar o banco de dados posteriormente, use `docker-compose down`)*

### 2. Configurar Variáveis de Ambiente
Certifique-se de que o arquivo `.env` na raiz do projeto possui as credenciais corretas. O padrão para o Docker é:
```env
DB_URL=jdbc:mysql://localhost:3306/biblioteca
DB_USER=root
DB_PASSWORD=sua_senha
```

### 3. Compilar o Projeto
Antes de rodar pela primeira vez (ou se você modificar algum código), compile o projeto com o Maven para baixar as dependências e gerar as classes:
```bash
mvn clean compile
```

### 4. Executar a Aplicação
Para iniciar o projeto e rodar a classe principal (`Main.java`), utilize o comando abaixo:
```bash
mvn exec:java
```

Você verá a saída no terminal testando a comunicação com o Banco de Dados e a busca na API do ViaCEP!

---

## 📚 Principais Comandos (Resumo)

| Comando | O que ele faz? |
|---------|---------------|
| `docker-compose up -d` | Inicia o MySQL em segundo plano (cria o banco de dados). |
| `docker-compose down` | Para e remove o contêiner do MySQL. |
| `mvn clean compile` | Limpa o build antigo e compila o código Java novamente. |
| `mvn exec:java` | Executa o programa (roda a classe `Main.java`). |