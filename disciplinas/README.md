# API de Gerenciamento de Disciplinas

Este é um projeto Spring Boot simples para gerenciar disciplinas acadêmicas com persistência em memória.

## Funcionalidades

- ✅ Listar todas as disciplinas (GET)
- ✅ Buscar disciplina por ID (GET)
- ✅ Buscar disciplina por código (GET)
- ✅ Criar nova disciplina (POST)
- ✅ Deletar disciplina (DELETE)
- ✅ Contar total de disciplinas (GET)

## Como executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior

### Executando a aplicação

1. Navegue até o diretório do projeto:
```bash
cd disciplinas
```

2. Execute a aplicação:
```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## Endpoints da API

### Base URL: `http://localhost:8080/api/disciplinas`

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/` | Lista todas as disciplinas |
| GET | `/{id}` | Busca disciplina por ID |
| GET | `/codigo/{codigo}` | Busca disciplina por código |
| GET | `/count` | Retorna o total de disciplinas |
| POST | `/` | Cria uma nova disciplina |
| DELETE | `/{id}` | Remove uma disciplina |

## Exemplos de uso

### Criar uma disciplina
```bash
curl -X POST http://localhost:8080/api/disciplinas \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Programação Java",
    "codigo": "PROG001",
    "cargaHoraria": 60,
    "descricao": "Disciplina de programação orientada a objetos com Java"
  }'
```

### Listar todas as disciplinas
```bash
curl http://localhost:8080/api/disciplinas
```

### Buscar disciplina por ID
```bash
curl http://localhost:8080/api/disciplinas/1
```

### Deletar disciplina
```bash
curl -X DELETE http://localhost:8080/api/disciplinas/1
```

## Estrutura do projeto

```
src/
├── main/
│   ├── java/com/exemplo/disciplinas/
│   │   ├── DisciplinasApplication.java
│   │   ├── controller/
│   │   │   └── DisciplinaController.java
│   │   ├── model/
│   │   │   └── Disciplina.java
│   │   └── repository/
│   │       └── DisciplinaRepository.java
│   └── resources/
│       └── application.properties
└── test/
```

## Modelo de dados

A entidade `Disciplina` possui os seguintes campos:

- `id`: Identificador único (gerado automaticamente)
- `nome`: Nome da disciplina (obrigatório)
- `codigo`: Código da disciplina (único)
- `cargaHoraria`: Carga horária em horas
- `descricao`: Descrição da disciplina

## Observações

- Os dados são persistidos em memória, ou seja, serão perdidos quando a aplicação for reiniciada
- O ID é gerado automaticamente de forma sequencial
- O código da disciplina deve ser único
- A aplicação inclui validações básicas para campos obrigatórios
