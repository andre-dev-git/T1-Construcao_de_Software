# Endpoints para Consulta de Disciplinas no Serviço de Estudantes

Este documento descreve os novos endpoints implementados no serviço de estudantes para permitir consultas diretas às disciplinas.

## Base URL
```
http://localhost:8081/api/estudantes/disciplinas
```

## Endpoints Disponíveis

### 1. Listar Todas as Disciplinas
**GET** `/api/estudantes/disciplinas`

Retorna uma lista com todas as disciplinas cadastradas.

**Resposta de Sucesso (200):**
```json
[
  {
    "id": 1,
    "nome": "Programação I",
    "codigo": "PROG001",
    "horario": "A"
  },
  {
    "id": 2,
    "nome": "Banco de Dados",
    "codigo": "BD001",
    "horario": "B"
  }
]
```

**Resposta de Erro (503):**
- Serviço de disciplinas indisponível

---

### 2. Buscar Disciplina por ID
**GET** `/api/estudantes/disciplinas/{id}`

Retorna uma disciplina específica pelo seu ID.

**Parâmetros:**
- `id` (Long): ID da disciplina

**Resposta de Sucesso (200):**
```json
{
  "id": 1,
  "nome": "Programação I",
  "codigo": "PROG001",
  "horario": "A"
}
```

**Respostas de Erro:**
- 404: Disciplina não encontrada
- 503: Serviço de disciplinas indisponível

---

### 3. Buscar Disciplinas por Código
**GET** `/api/estudantes/disciplinas/codigo/{codigo}`

Retorna todas as disciplinas com o código especificado (pode haver múltiplas se tiverem horários diferentes).

**Parâmetros:**
- `codigo` (String): Código da disciplina

**Resposta de Sucesso (200):**
```json
[
  {
    "id": 1,
    "nome": "Programação I",
    "codigo": "PROG001",
    "horario": "A"
  },
  {
    "id": 3,
    "nome": "Programação I",
    "codigo": "PROG001",
    "horario": "C"
  }
]
```

**Respostas de Erro:**
- 404: Nenhuma disciplina encontrada com este código
- 503: Serviço de disciplinas indisponível

---

### 4. Buscar Disciplina por Código e Horário
**GET** `/api/estudantes/disciplinas/codigo/{codigo}/horario/{horario}`

Retorna uma disciplina específica pela combinação de código e horário.

**Parâmetros:**
- `codigo` (String): Código da disciplina
- `horario` (String): Horário da disciplina (A, B, C, D, E, F, G)

**Resposta de Sucesso (200):**
```json
{
  "id": 1,
  "nome": "Programação I",
  "codigo": "PROG001",
  "horario": "A"
}
```

**Respostas de Erro:**
- 404: Disciplina não encontrada com esta combinação
- 503: Serviço de disciplinas indisponível

---

### 5. Buscar Disciplinas por Nome
**GET** `/api/estudantes/disciplinas/nome/{nome}`

Retorna todas as disciplinas que contenham o nome especificado.

**Parâmetros:**
- `nome` (String): Nome ou parte do nome da disciplina

**Resposta de Sucesso (200):**
```json
[
  {
    "id": 1,
    "nome": "Programação I",
    "codigo": "PROG001",
    "horario": "A"
  },
  {
    "id": 4,
    "nome": "Programação II",
    "codigo": "PROG002",
    "horario": "B"
  }
]
```

**Respostas de Erro:**
- 404: Nenhuma disciplina encontrada com este nome
- 503: Serviço de disciplinas indisponível

---

### 6. Contar Total de Disciplinas
**GET** `/api/estudantes/disciplinas/count`

Retorna o número total de disciplinas cadastradas.

**Resposta de Sucesso (200):**
```json
15
```

**Resposta de Erro (503):**
- Serviço de disciplinas indisponível

---

## Exemplos de Uso

### Usando cURL

```bash
# Listar todas as disciplinas
curl -X GET http://localhost:8081/api/estudantes/disciplinas

# Buscar disciplina por ID
curl -X GET http://localhost:8081/api/estudantes/disciplinas/1

# Buscar disciplinas por código
curl -X GET http://localhost:8081/api/estudantes/disciplinas/codigo/PROG001

# Buscar disciplina por código e horário
curl -X GET http://localhost:8081/api/estudantes/disciplinas/codigo/PROG001/horario/A

# Buscar disciplinas por nome
curl -X GET http://localhost:8081/api/estudantes/disciplinas/nome/Programação

# Contar disciplinas
curl -X GET http://localhost:8081/api/estudantes/disciplinas/count
```

### Usando JavaScript (Fetch API)

```javascript
// Listar todas as disciplinas
fetch('http://localhost:8081/api/estudantes/disciplinas')
  .then(response => response.json())
  .then(data => console.log(data));

// Buscar disciplina por ID
fetch('http://localhost:8081/api/estudantes/disciplinas/1')
  .then(response => response.json())
  .then(data => console.log(data));
```

## Observações Importantes

1. **Dependência do Serviço de Disciplinas**: Todos estes endpoints dependem do serviço de disciplinas estar rodando na porta 8080.

2. **Tratamento de Erros**: Se o serviço de disciplinas estiver indisponível, todos os endpoints retornarão status 503 (Service Unavailable).

3. **CORS**: Os endpoints estão configurados para aceitar requisições de qualquer origem (`@CrossOrigin(origins = "*")`).

4. **Formato de Resposta**: Todas as respostas seguem o formato JSON padrão do Spring Boot.

5. **Validação de Horários**: O serviço de disciplinas valida que os horários sejam válidos (A, B, C, D, E, F, G).
