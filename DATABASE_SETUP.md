# Configuração dos Bancos de Dados H2

Este documento explica como os bancos de dados H2 foram configurados nos serviços de disciplinas e estudantes.

## 🗄️ **Bancos de Dados Configurados**

### **Serviço de Disciplinas**
- **Banco**: `disciplinasdb` (em memória)
- **Porta**: 8080
- **Console H2**: http://localhost:8080/h2-console
- **Credenciais**: 
  - JDBC URL: `jdbc:h2:mem:disciplinasdb`
  - Username: `sa`
  - Password: `password`

### **Serviço de Estudantes**
- **Banco**: `estudantesdb` (em memória)
- **Porta**: 8081
- **Console H2**: http://localhost:8081/h2-console
- **Credenciais**:
  - JDBC URL: `jdbc:h2:mem:estudantesdb`
  - Username: `sa`
  - Password: `password`

## 📊 **Estrutura das Tabelas**

### **Tabela: disciplinas**
```sql
CREATE TABLE disciplinas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    horario VARCHAR(1) NOT NULL
);
```

### **Tabela: estudantes**
```sql
CREATE TABLE estudantes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    numero_matricula VARCHAR(20) NOT NULL UNIQUE
);
```

### **Tabela: matriculas**
```sql
CREATE TABLE matriculas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_matricula VARCHAR(20) NOT NULL,
    codigo_disciplina VARCHAR(20) NOT NULL,
    horario VARCHAR(1) NOT NULL
);
```

## 🚀 **Como Executar**

### **1. Compilar os Projetos**
```bash
# No diretório disciplinas
cd disciplinas
mvn clean compile

# No diretório estudantes
cd estudantes
mvn clean compile
```

### **2. Executar os Serviços**
```bash
# Terminal 1 - Serviço de Disciplinas
cd disciplinas
mvn spring-boot:run

# Terminal 2 - Serviço de Estudantes
cd estudantes
mvn spring-boot:run
```

### **3. Verificar os Bancos**
- **Disciplinas**: http://localhost:8080/h2-console
- **Estudantes**: http://localhost:8081/h2-console

## 📝 **Dados Iniciais**

### **Disciplinas Cadastradas**
- PROG001 - Programação I (Horários: A, C)
- PROG002 - Programação II (Horário: B)
- BD001 - Banco de Dados (Horários: A, D)
- WEB001 - Desenvolvimento Web (Horários: B, E)
- ALG001 - Algoritmos e Estruturas de Dados (Horários: C, F)
- SO001 - Sistemas Operacionais (Horários: D, G)
- RED001 - Redes de Computadores (Horário: E)
- IA001 - Inteligência Artificial (Horário: F)
- SEG001 - Segurança da Informação (Horário: G)

### **Estudantes Cadastrados**
- João Silva (2024001)
- Maria Santos (2024002)
- Pedro Oliveira (2024003)
- Ana Costa (2024004)
- Carlos Ferreira (2024005)
- Lucia Almeida (2024006)
- Roberto Lima (2024007)
- Fernanda Rocha (2024008)
- Diego Souza (2024009)
- Camila Pereira (2024010)

### **Matrículas Iniciais**
Cada estudante está matriculado em 2 disciplinas diferentes, totalizando 20 matrículas.

## 🔧 **Configurações Importantes**

### **application.properties - Disciplinas**
```properties
# Banco H2
spring.datasource.url=jdbc:h2:mem:disciplinasdb
spring.datasource.username=sa
spring.datasource.password=password

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# Console H2
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### **application.properties - Estudantes**
```properties
# Banco H2
spring.datasource.url=jdbc:h2:mem:estudantesdb
spring.datasource.username=sa
spring.datasource.password=password

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# Console H2
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## 🎯 **Funcionalidades Disponíveis**

### **Endpoints de Disciplinas** (http://localhost:8080/api/disciplinas)
- `GET /` - Listar todas as disciplinas
- `GET /{id}` - Buscar disciplina por ID
- `GET /codigo/{codigo}` - Buscar por código
- `GET /codigo/{codigo}/horario/{horario}` - Buscar por código e horário
- `GET /nome/{nome}` - Buscar por nome
- `POST /` - Criar nova disciplina
- `DELETE /{id}` - Deletar disciplina
- `GET /count` - Contar disciplinas

### **Endpoints de Estudantes** (http://localhost:8081/api/estudantes)
- `GET /` - Listar todos os estudantes
- `GET /{id}` - Buscar estudante por ID
- `GET /matricula/{numeroMatricula}` - Buscar por matrícula
- `GET /nome/{nome}` - Buscar por nome
- `POST /` - Cadastrar novo estudante
- `DELETE /{id}` - Deletar estudante
- `GET /count` - Contar estudantes

### **Endpoints de Matrículas** (http://localhost:8081/api/matriculas)
- `GET /` - Listar todas as matrículas
- `GET /{id}` - Buscar matrícula por ID
- `GET /estudante/{numeroMatricula}` - Buscar matrículas do estudante
- `GET /disciplina/{codigoDisciplina}` - Buscar matrículas da disciplina
- `POST /` - Criar nova matrícula
- `DELETE /{id}` - Deletar matrícula

### **Endpoints de Consulta de Disciplinas via Estudantes**
- `GET /api/estudantes/disciplinas` - Listar todas as disciplinas
- `GET /api/estudantes/disciplinas/{id}` - Buscar disciplina por ID
- `GET /api/estudantes/disciplinas/codigo/{codigo}` - Buscar por código
- `GET /api/estudantes/disciplinas/codigo/{codigo}/horario/{horario}` - Buscar por código e horário
- `GET /api/estudantes/disciplinas/nome/{nome}` - Buscar por nome
- `GET /api/estudantes/disciplinas/count` - Contar disciplinas

## ⚠️ **Observações Importantes**

1. **Bancos em Memória**: Os dados são perdidos quando os serviços são reiniciados
2. **Dados Iniciais**: São carregados automaticamente via `data.sql`
3. **Console H2**: Disponível apenas em desenvolvimento
4. **Portas**: Disciplinas (8080), Estudantes (8081)
5. **CORS**: Configurado para aceitar requisições de qualquer origem

## 🧪 **Testando os Bancos**

### **Via Console H2**
1. Acesse http://localhost:8080/h2-console (disciplinas)
2. Acesse http://localhost:8081/h2-console (estudantes)
3. Execute queries SQL diretamente

### **Via API**
```bash
# Listar disciplinas
curl http://localhost:8080/api/disciplinas

# Listar estudantes
curl http://localhost:8081/api/estudantes

# Listar matrículas
curl http://localhost:8081/api/matriculas
```

Os bancos de dados estão prontos para uso! 🎉
