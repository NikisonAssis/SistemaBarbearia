# Sistema de Gestão de Usuários (Spring Boot)

Projeto em desenvolvimento focado em gestão de Clientes e Administradores utilizando herança e boas práticas de orientação a objetos.

## 🚀 Tecnologias
- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- Lombok

## 🏗️ Estrutura do Projeto
O projeto utiliza a estratégia de herança **JOINED** do JPA para distinguir:
- **Pessoa**: Classe base com dados comuns (CPF, Email, etc).
- **Cliente**: Especialização para usuários finais.
- **Adm**: Especialização para usuários com privilégios administrativos.
