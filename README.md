# 🎓 Sistema de Gerenciamento de Disciplinas e Estudantes

Sistema de microservices desenvolvido em Spring Boot com banco de dados H2, containerizado com Docker.

## 🏗️ **Arquitetura**

O sistema é composto por dois microservices **100% independentes**:

- **📚 Serviço de Disciplinas** (Porta 8080) - Totalmente independente
- **👨‍🎓 Serviço de Estudantes** (Porta 8081) - Totalmente independente

## 🚀 **Execução Rápida com Docker**

### **1. Iniciar todos os serviços**
```bash
# Windows
docker-scripts.bat start

# Linux/Mac
./docker-scripts.sh start
```

### **2. Acessar os serviços**
- **Disciplinas**: http://localhost:8080/api/disciplinas
- **Estudantes**: http://localhost:8081/api/estudantes
- **Matrículas**: http://localhost:8081/api/matriculas

### **3. Parar os serviços**
```bash
# Windows
docker-scripts.bat stop

# Linux/Mac
./docker-scripts.sh stop
```

## 📋 **Funcionalidades**

### **Serviço de Disciplinas**
- ✅ CRUD completo de disciplinas
- ✅ Busca por código, nome e horário
- ✅ Validação de horários (A-G)
- ✅ Banco H2 persistente

### **Serviço de Estudantes**
- ✅ CRUD completo de estudantes
- ✅ CRUD completo de matrículas
- ✅ Busca por nome e matrícula
- ✅ Validação de matrículas únicas
- ✅ Consulta de disciplinas via proxy

### **Integração entre Serviços**
- ✅ Comunicação via REST
- ✅ Validação de disciplinas existentes
- ✅ Proxy reverso com Nginx

## 🗄️ **Bancos de Dados**

### **H2 Console**
- **Disciplinas**: http://localhost:8080/h2-console
- **Estudantes**: http://localhost:8081/h2-console
- **Credenciais**: `sa` / `password`

### **Dados Iniciais**
- 14 disciplinas cadastradas
- 10 estudantes cadastrados
- 20 matrículas distribuídas

## 🔧 **Desenvolvimento Local**

### **Pré-requisitos**
- Java 17+
- Maven 3.6+
- Docker Desktop

### **Executar sem Docker**
```bash
# Terminal 1 - Disciplinas
cd disciplinas
mvn spring-boot:run

# Terminal 2 - Estudantes
cd estudantes
mvn spring-boot:run
```

## 📚 **Documentação**

- [🐳 Docker Setup](DOCKER_SETUP.md) - Configuração completa do Docker
- [🗄️ Database Setup](DATABASE_SETUP.md) - Configuração dos bancos H2
- [🔗 Endpoints Disciplinas](estudantes/ENDPOINTS_DISCIPLINAS.md) - Documentação das APIs

## 🧪 **Testando as APIs**

### **Disciplinas**
```bash
# Listar todas
curl http://localhost:8080/api/disciplinas

# Buscar por código
curl http://localhost:8080/api/disciplinas/codigo/PROG001

# Contar disciplinas
curl http://localhost:8080/api/disciplinas/count
```

### **Estudantes**
```bash
# Listar todos
curl http://localhost:8081/api/estudantes

# Buscar por matrícula
curl http://localhost:8081/api/estudantes/matricula/2024001

# Listar matrículas
curl http://localhost:8081/api/matriculas
```

### **Consulta de Disciplinas via Estudantes**
```bash
# Listar disciplinas
curl http://localhost:8081/api/estudantes/disciplinas

# Buscar disciplina específica
curl http://localhost:8081/api/estudantes/disciplinas/1
```

## 🛠️ **Comandos Úteis**

### **Docker**
```bash
# Ver logs
docker-scripts.bat logs

# Status dos containers
docker-scripts.bat status

# Testar APIs
docker-scripts.bat test

# Limpar tudo
docker-scripts.bat clean
```

### **Desenvolvimento**
```bash
# Compilar projetos
mvn clean compile

# Executar testes
mvn test

# Gerar JAR
mvn clean package
```

## 📊 **Estrutura do Projeto**

```
exercicioArqui/
├── 📁 disciplinas/           # Serviço de Disciplinas
│   ├── 📄 Dockerfile
│   ├── 📄 pom.xml
│   └── 📁 src/main/java/
├── 📁 estudantes/            # Serviço de Estudantes
│   ├── 📄 Dockerfile
│   ├── 📄 pom.xml
│   └── 📁 src/main/java/
├── 📄 docker-compose.yml     # Orquestração Docker
├── 📄 nginx.conf            # Configuração do Proxy
├── 📄 docker-scripts.bat    # Scripts de gerenciamento
└── 📄 README.md             # Este arquivo
```

## 🎯 **Endpoints Principais**

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/disciplinas` | Listar disciplinas |
| GET | `/api/disciplinas/{id}` | Buscar disciplina por ID |
| POST | `/api/disciplinas` | Criar disciplina |
| GET | `/api/estudantes` | Listar estudantes |
| GET | `/api/estudantes/{id}` | Buscar estudante por ID |
| POST | `/api/estudantes` | Criar estudante |
| GET | `/api/matriculas` | Listar matrículas |
| POST | `/api/matriculas` | Criar matrícula |
| GET | `/api/estudantes/disciplinas` | Consultar disciplinas via estudantes |

## 🔍 **Monitoramento**

### **Health Checks**
- Disciplinas: `GET /api/disciplinas/count`
- Estudantes: `GET /api/estudantes/count`

### **Logs**
```bash
# Logs em tempo real
docker-compose logs -f

# Logs específicos
docker-compose logs disciplinas-service
docker-compose logs estudantes-service
```

## 🚀 **Deploy em Produção**

Para deploy em produção, considere:

1. **Variáveis de Ambiente**: Configurar URLs e credenciais
2. **Banco de Dados**: Migrar para PostgreSQL/MySQL
3. **Segurança**: Adicionar autenticação/autorização
4. **Monitoramento**: Implementar métricas e alertas
5. **CI/CD**: Configurar pipeline de deploy

## 🤝 **Contribuição**

1. Fork o projeto
2. Crie uma branch para sua feature
3. Commit suas mudanças
4. Push para a branch
5. Abra um Pull Request

## 📄 **Licença**

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

---

**Desenvolvido com ❤️ usando Spring Boot, H2 e Docker**
