# API em Spring

Esta é a documentação para a API de gerenciamento de Clientes e Donos de um Restaurante desenvolvida em Spring. 
A API permite realizar operações de CRUD e autenticação de usuários.

| Método  | Endpoint               | Descrição                          |
|---------|------------------------|------------------------------------|
| **GET** | `/usuarios/{id}`       | Busca um usuário pelo ID           |
| **PUT** | `/usuarios/{id}`       | Atualiza um usuário existente       |
| **DELETE** | `/usuarios/{id}`    | Remove um usuário pelo ID           |
| **PUT** | `/usuarios/{id}/senha` | Atualiza a senha de um usuário      |
| **GET** | `/usuarios`            | Lista todos os usuários             |
| **POST** | `/usuarios`           | Cria um novo usuário                |
| **POST** | `/usuarios/login`     | Realiza login de um usuário         |

| Método  | Endpoint                  | Descrição                          |
|---------|---------------------------|------------------------------------|
| **GET** | `/tipos-usuario/{id}`     | Busca um tipo de usuário pelo ID   |
| **PUT** | `/tipos-usuario/{id}`     | Atualiza um tipo de usuário existente |
| **DELETE** | `/tipos-usuario/{id}`  | Remove um tipo de usuário pelo ID  |
| **GET** | `/tipos-usuario`          | Lista todos os tipos de usuários   |
| **POST** | `/tipos-usuario`         | Cria um novo tipo de usuário       |

| Método  | Endpoint                  | Descrição                          |
|---------|---------------------------|------------------------------------|
| **GET** | `/restaurantes/{id}`       | Busca um restaurante pelo ID       |
| **PUT** | `/restaurantes/{id}`       | Atualiza um restaurante existente  |
| **DELETE** | `/restaurantes/{id}`    | Remove um restaurante pelo ID      |
| **GET** | `/restaurantes`           | Lista todos os restaurantes        |
| **POST** | `/restaurantes`          | Cria um novo restaurante           |

| Método  | Endpoint                     | Descrição                          |
|---------|-------------------------------|------------------------------------|
| **GET** | `/itens-do-cardapio/{id}`    | Busca um item do cardápio pelo ID  |
| **PUT** | `/itens-do-cardapio/{id}`    | Atualiza um item do cardápio existente |
| **DELETE** | `/itens-do-cardapio/{id}` | Remove um item do cardápio pelo ID |
| **GET** | `/itens-do-cardapio`         | Lista todos os itens do cardápio   |
| **POST** | `/itens-do-cardapio`        | Cria um novo item do cardápio      |

## Tecnologias Utilizadas

- **Spring Boot**: Framework principal para desenvolvimento da API.
- **Spring Data JPA**: Para persistência de dados.
- **Spring Security**: Para autenticação e autorização.
- **Postgres**: Banco de dados relacional para produção e testes.
- **Docker**: Para containerização do projeto.

## Como Executar o Projeto

1. Certifique-se de que o Docker e o Docker Compose estão instalados.
2. No diretório do projeto, execute o comando:
    ```bash
    docker-compose up --build
    ```
3. Acesse a API em `http://localhost:8080`.

## Documentação da API

A documentação interativa da API está disponível no Swagger. Acesse em:  
`http://localhost:8080/swagger-ui/index.html`
