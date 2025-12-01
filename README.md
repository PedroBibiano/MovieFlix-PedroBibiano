# 🎬 MovieFlix API

Uma API RESTful para gerenciamento de **filmes**, **categorias** e **plataformas de streaming**. Desenvolvida com **Spring Boot** e documentada com **Swagger (OpenAPI 3)**.

> 🎓 Projeto desenvolvido com base no material do curso **[Java10x](https://java10x.com.br)**.

---

## 📋 Funcionalidades

- ✅ Cadastro e listagem de **filmes**
- ✅ Gerenciamento de **categorias**
- ✅ Gerenciamento de **plataformas de streaming**
- ✅ Busca por ID e por categoria
- ✅ Autenticação de usuários (registro e login)
- ✅ Integração com **Swagger** para documentação interativa

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Security**
- **Swagger / OpenAPI 3**
- **JPA / Hibernate**
- **PostgreSQL (ou outro banco configurável)**

---

## 📦 Instalação e Execução

### 1. Clone o repositório

```bash
git clone https://github.com/PedroBibiano/movieflix.git
cd movieflix
```

### 2. Configure o arquivo `.env`

Crie um arquivo `.env` na raiz do projeto com as seguintes variáveis:

```env
# Configurações do banco de dados
DB_HOST=localhost
DB_PORT=5432
DB_NAME=movieflix
DB_USER=seu_usuario
DB_PASSWORD=sua_senha

# Segurança
JWT_SECRET=sua_chave_secreta_super_segura
JWT_EXPIRATION=86400000

# Porta da aplicação (opcional)
SERVER_PORT=8080
```

> ⚠️ **Importante:** Nunca commite o arquivo `.env` em repositórios públicos. Adicione-o ao `.gitignore`.

---

## 📚 Documentação da API (Swagger)

A documentação interativa está disponível em:

```
http://localhost:8080/swagger-ui.html
```

### Como usar o Swagger

1. Inicie a aplicação.
2. Acesse o link acima.
3. Use os endpoints disponíveis para:
    - Registrar e logar usuários
    - Gerenciar filmes, categorias e streamings
4. Clique em **"Try it out"** para testar os endpoints diretamente pela interface.

> 🔐 Alguns endpoints exigem autenticação. Após fazer login, copie o token JWT e clique em **Authorize** no Swagger para inseri-lo.

---

## 🔐 Autenticação

A API utiliza **JWT (JSON Web Token)**.

### Exemplo de uso:

1. **Registrar usuário**:
    - `POST /auth/register`
    - Body: `{ "email": "user@example.com", "password": "123456" }`

2. **Fazer login**:
    - `POST /auth/login`
    - Body: `{ "email": "user@example.com", "password": "123456" }`

3. **Usar o token**:
    - Copie o token retornado no login.
    - No Swagger, clique em **Authorize** e insira:
      ```
      Bearer <seu_token_aqui>
      ```

---

## 🧪 Endpoints Principais

### 🎥 Filmes

| Método | Endpoint                  | Descrição                         |
|--------|---------------------------|----------------------------------|
| GET    | `/movies`                 | Listar todos os filmes           |
| POST   | `/movies`                 | Cadastrar novo filme             |
| GET    | `/movies/{id}`            | Buscar filme por ID              |
| GET    | `/movies?category={id}`   | Buscar filmes por categoria      |
| DELETE | `/movies/{id}`            | Deletar filme                    |

### 📂 Categorias

| Método | Endpoint                  | Descrição                         |
|--------|---------------------------|----------------------------------|
| GET    | `/categories`             | Listar categorias                |
| POST   | `/categories`             | Cadastrar nova categoria         |
| DELETE | `/categories/{id}`        | Deletar categoria                |

### 📡 Streamings

| Método | Endpoint                  | Descrição                         |
|--------|---------------------------|----------------------------------|
| GET    | `/streamings`             | Listar todas as plataformas      |
| POST   | `/streamings`             | Cadastrar nova plataforma        |
| GET    | `/streamings/{id}`        | Buscar plataforma por ID         |
| DELETE | `/streamings/{id}`        | Deletar plataforma por ID        |

---

## 📄 Licença

Este projeto está licenciado sob a **MIT License**:

```text
MIT License

Copyright (c) 2025 Pedro Bibiano

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 👨‍💻 Autor

Desenvolvido por **Pedro Bibiano** –  
[LinkedIn](https://www.linkedin.com/in/pedro-emanuel-a-bibiano-095506229/) | [GitHub](https://github.com/PedroBibiano)

---

