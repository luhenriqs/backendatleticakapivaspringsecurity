⚽ Backend - Sistema de Gerenciamento de Escolinha de Futebol

Este projeto consiste em uma API RESTful desenvolvida com Spring Boot para o gerenciamento administrativo e pedagógico de uma escolinha de futebol. O sistema permite o controle de alunos, matrículas, turmas, professores e aulas, com acesso seguro via autenticação JWT.

📋 1. Descrição do Domínio e Justificativa das Entidades

O domínio do problema foca na administração de uma instituição de ensino esportivo. As entidades foram modeladas para refletir os processos de negócio essenciais:

Funcionario (/auth, /funcionarios):

Justificativa: Representa os usuários do sistema (administradores, secretários). É a entidade responsável pelo Login e segurança. Apenas funcionários autenticados podem gerenciar os dados sensíveis da escola.

Aluno (/alunos):

Justificativa: O cliente final da escola. Armazena dados pessoais e, crucialmente, dados do responsável legal, visto que muitos alunos são menores de idade.

Professor (/professores):

Justificativa: O funcionário responsável por ministrar as aulas. Necessário para vincular quem é o responsável pedagógico por cada turma.

Turma (/turmas):

Justificativa: Agrupamento lógico de alunos sob a tutela de um professor. Define o contexto (ex: "Sub-15 Manhã", "Futsal Iniciante").

Matricula (/matriculas):

Justificativa: Entidade associativa que liga o Aluno à Turma. Permite gerenciar o status do aluno (Ativo, Trancado) sem excluir o cadastro do aluno, mantendo histórico.

Aula (/aulas):

Justificativa: Representa a ocorrência real de um treino/evento vinculado a uma turma. Essencial para controle de frequência e calendário.

📊 2. Diagrama de Entidades (Lógico)

Abaixo está o diagrama representando os relacionamentos entre as classes do sistema.

classDiagram
class Funcionario {
+Long id
+String email
+String senha
+String role
}

    class Professor {
        +Long id
        +String nome
        +String cpf
    }

    class Turma {
        +Long id
        +String nome
        +String diasSemana
    }

    class Aluno {
        +Long id
        +String nome
        +String cpfResponsavel
    }

    class Matricula {
        +Long id
        +Date dataMatricula
        +String status
    }
    
    class Aula {
        +Long id
        +Date data
        +String conteudo
    }

    Professor "1" -- "N" Turma : ministra
    Turma "1" -- "N" Aula : possui
    Turma "1" -- "N" Matricula : contem
    Aluno "1" -- "N" Matricula : possui


🔗 3. Descrição das Relações e Operações

O sistema implementa uma arquitetura MVC com comunicação via JSON. As principais operações de negócio incluem:

Autenticação e Segurança:

O sistema utiliza Spring Security com JWT.

O usuário realiza login e recebe um Bearer Token.

Este token deve ser enviado no cabeçalho Authorization de todas as requisições subsequentes.

Gestão de Turmas e Professores:

Um Professor pode ter várias Turmas (1:N).

Ao deletar um professor, o sistema valida se existem turmas ativas para manter a integridade referencial.

Processo de Matrícula:

A Matrícula resolve a relação N:N entre Aluno e Turma.

Operações específicas permitem "Trancar" ou "Destrancar" uma matrícula via endpoint dedicado (PUT /api/matriculas/{id}/status).

Aulas:

Cada Aula pertence obrigatoriamente a uma Turma. Isso permite listar o cronograma específico de cada grupo.

💻 4. Exemplos de Uso (API)

A documentação completa e interativa está disponível via Swagger UI após rodar o projeto:

URL: http://localhost:8080/swagger-ui.html

Abaixo, exemplos de como consumir a API manualmente.

A. Realizar Login (Obter Token)

É necessário logar para receber a credencial de acesso.

Requisição:

POST /auth/login
Content-Type: application/json

{
"email": "admin@escolinha.com",
"senha": "123456"
}


Resposta (Sucesso 200):

{
"token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWI...",
"nome": "Administrador",
"id": 1
}


B. Cadastrar um Aluno (Rota Protegida)

Requer o cabeçalho Authorization.

Requisição:

POST /api/alunos
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1Ni...

{
"nome": "Neymar Jr",
"dataNascimento": "2010-02-05",
"nomeResponsavel": "Pai do Neymar",
"cpfResponsavel": "123.456.789-00",
"emailResponsavel": "pai@neymar.com",
"telefoneResponsavel": "11999999999"
}


C. Listar Turmas

Requisição:

GET /api/turmas
Authorization: Bearer eyJhbGciOiJIUzI1Ni...


🛠️ Tecnologias Utilizadas

Java 17

Spring Boot 3 (Web, Data JPA, Security, Validation)

H2 Database (Banco de dados em memória para desenvolvimento)

JWT (Jjwt) para autenticação Stateless

SpringDoc OpenAPI (Swagger) para documentação

JUnit 5 & Mockito para testes automatizados

▶️ Como Rodar

Clone o repositório.

Abra o projeto no IntelliJ IDEA ou Eclipse.

Execute a classe principal FutebolBackendApplication.

O usuário Admin será criado automaticamente:

Email: admin@escolinha.com

Senha: 123456