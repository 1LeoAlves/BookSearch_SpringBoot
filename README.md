# 📚 LiterAlura - Catálogo de Livros

O **LiterAlura** é um catálogo de livros desenvolvido em **Java** com **Spring Boot**, utilizando um banco de dados **PostgreSQL**.  
O principal objetivo é consumir dados da **API Gutendex** — que disponibiliza informações de mais de **70 mil livros gratuitos** — e persistir esses dados em um banco relacional, tornando possível realizar buscas e consultas personalizadas.

---

## 🚀 Tecnologias Utilizadas
- **Java**
- **Spring Boot**
- **PostgreSQL**
- **Gutendex API** (dados de livros)

---

## ⚙️ Como Executar o Projeto

### 1. Clonar o Repositório
```bash
git clone https://github.com/seu-usuario/literalura.git
cd literalura
```

## 2. Configurar o Banco de Dados PostgreSQL

Crie um banco de dados no PostgreSQL.

Configure as credenciais no arquivo application.properties ou application.yml:
spring.datasource.url=jdbc:postgresql://localhost:5432/nome_do_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update

## 3. Executar a Aplicação

Execute pela própia IDE e teste pelo terminal.

✨ Funcionalidades Implementadas

🔍 Buscar livro pelo título (via API Gutendex)

📖 Listar livros registrados no banco de dados

👩‍💻 Listar autores

📅 Listar autores por ano específico

🌍 Listar livros em determinado idioma

## 📬 Contato

- GitHub: 1LeoAlves
- E-mail: leonrd2703@gmail.com
