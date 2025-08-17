# API em Spring

Esta é a documentação para a API de gerenciamento de usuários desenvolvida em Spring. A API permite realizar operações de CRUD e autenticação de usuários.

## Endpoints

| Método  | Endpoint               | Descrição                          |
|---------|------------------------|------------------------------------|
| **GET** | `/usuarios/{id}`       | Busca um usuário pelo ID           |
| **PUT** | `/usuarios/{id}`       | Atualiza um usuário existente       |
| **DELETE** | `/usuarios/{id}`    | Remove um usuário pelo ID           |
| **PUT** | `/usuarios/{id}/senha` | Atualiza a senha de um usuário      |
| **GET** | `/usuarios`            | Lista todos os usuários             |
| **POST** | `/usuarios`           | Cria um novo usuário                |
| **POST** | `/usuarios/login`     | Realiza login de um usuário         |

## Tecnologias Utilizadas

- **Spring Boot**: Framework principal para desenvolvimento da API.
- **Spring Data JPA**: Para persistência de dados.
- **Spring Security**: Para autenticação e autorização.
- **H2 Database**: Banco de dados em memória para testes.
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
