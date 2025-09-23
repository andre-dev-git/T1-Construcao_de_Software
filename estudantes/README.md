# API de Gerenciamento de Estudantes e Matrículas

Este é um projeto Spring Boot para gerenciar estudantes e suas matrículas em disciplinas, com comunicação com o serviço de disciplinas.

## Funcionalidades

### Estudantes
- ✅ Cadastrar estudante (nome e número de matrícula)
- ✅ Consultar estudante pelo número de matrícula
- ✅ Consultar estudantes por nome (pode retornar múltiplos)
- ✅ Listar todos os estudantes
- ✅ Deletar estudante

### Matrículas
- ✅ Matricular estudante na disciplina
- ✅ Escolher disciplina e horário
- ✅ Efetuar matrícula
- ✅ Listar matrículas por estudante
- ✅ Listar matrículas por disciplina
- ✅ Cancelar matrícula

## Como executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior
- Serviço de disciplinas rodando na porta 8080

### Executando a aplicação

1. Navegue até o diretório do projeto:
```bash
cd estudantes
```

2. Execute a aplicação:
```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8081`

## Endpoints da API

### Base URL: `http://localhost:8081`

### Estudantes (`/api/estudantes`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/` | Lista todos os estudantes |
| GET | `/{id}` | Busca estudante por ID |
| GET | `/matricula/{numeroMatricula}` | Busca estudante por número de matrícula |
| GET | `/nome/{nome}` | Busca estudantes por nome (pode retornar múltiplos) |
| GET | `/count` | Retorna o total de estudantes |
| POST | `/` | Cadastra um novo estudante |
| DELETE | `/{id}` | Remove um estudante |

### Matrículas (`/api/matriculas`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/` | Lista todas as matrículas |
| GET | `/{id}` | Busca matrícula por ID |
| GET | `/estudante/{numeroMatricula}` | Lista matrículas de um estudante |
| GET | `/disciplina/{codigoDisciplina}` | Lista matrículas de uma disciplina |
| GET | `/count` | Retorna o total de matrículas |
| POST | `/` | Efetua uma nova matrícula |
| DELETE | `/{id}` | Cancela uma matrícula |

## Exemplos de uso

### Cadastrar estudante
```bash
curl -X POST http://localhost:8081/api/estudantes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "numeroMatricula": "2024001"
  }'
```

### Buscar estudante por matrícula
```bash
curl http://localhost:8081/api/estudantes/matricula/2024001
```

### Buscar estudantes por nome
```bash
curl http://localhost:8081/api/estudantes/nome/João
```

### Efetuar matrícula
```bash
curl -X POST http://localhost:8081/api/matriculas \
  -H "Content-Type: application/json" \
  -d '{
    "numeroMatricula": "2024001",
    "codigoDisciplina": "ARQ001",
    "horario": "A"
  }'
```

### Listar matrículas de um estudante
```bash
curl http://localhost:8081/api/matriculas/estudante/2024001
```

## Estrutura do projeto

```
src/
├── main/
│   ├── java/com/exemplo/estudantes/
│   │   ├── EstudantesApplication.java
│   │   ├── config/
│   │   │   └── RestTemplateConfig.java
│   │   ├── controller/
│   │   │   ├── EstudanteController.java
│   │   │   └── MatriculaController.java
│   │   ├── model/
│   │   │   ├── Estudante.java
│   │   │   └── Matricula.java
│   │   ├── repository/
│   │   │   ├── EstudanteRepository.java
│   │   │   └── MatriculaRepository.java
│   │   └── service/
│   │       └── DisciplinaService.java
│   └── resources/
│       └── application.properties
└── test/
```

## Modelo de dados

### Estudante
- `id`: Identificador único (gerado automaticamente)
- `nome`: Nome do estudante (obrigatório)
- `numeroMatricula`: Número de matrícula (obrigatório, único)

### Matrícula
- `id`: Identificador único (gerado automaticamente)
- `numeroMatricula`: Número de matrícula do estudante (obrigatório)
- `codigoDisciplina`: Código da disciplina (obrigatório)
- `horario`: Horário da disciplina A-G (obrigatório)

## Comunicação entre serviços

O serviço de estudantes se comunica com o serviço de disciplinas para:
- Validar se uma disciplina existe antes de efetuar a matrícula
- Verificar se o horário é válido para a disciplina
- Buscar informações sobre disciplinas

## Observações

- Os dados são persistidos em memória, ou seja, serão perdidos quando a aplicação for reiniciada
- O serviço de disciplinas deve estar rodando na porta 8080
- O número de matrícula deve ser único
- Não é possível matricular o mesmo estudante na mesma disciplina e horário duas vezes
- Os horários válidos são: A, B, C, D, E, F, G
