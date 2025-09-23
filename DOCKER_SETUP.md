# 🐳 Configuração Docker para Microservices

Este documento explica como executar os serviços de disciplinas e estudantes usando Docker e Docker Compose.

## 📋 **Pré-requisitos**

- Docker Desktop instalado
- Docker Compose instalado
- Portas 80, 8080 e 8081 disponíveis

## 🚀 **Como Executar**

### **1. Construir e Executar Todos os Serviços**
```bash
# Na raiz do projeto
docker-compose up --build
```

### **2. Executar em Background**
```bash
docker-compose up -d --build
```

### **3. Parar os Serviços**
```bash
docker-compose down
```

### **4. Parar e Remover Volumes**
```bash
docker-compose down -v
```

## 🏗️ **Arquitetura dos Serviços**

```
┌─────────────────┐    ┌─────────────────┐
│   Disciplinas   │    │   Estudantes    │
│   (Porta 8080)  │    │   (Porta 8081)  │
│   Independente  │    │   Independente  │
└─────────────────┘    └─────────────────┘
```

**Cada serviço é 100% independente e pode ser executado separadamente!**

## 🌐 **URLs de Acesso**

### **Serviços Independentes**
- **Disciplinas**: http://localhost:8080/api/disciplinas
- **Estudantes**: http://localhost:8081/api/estudantes
- **Matrículas**: http://localhost:8081/api/matriculas
- **Console H2 Disciplinas**: http://localhost:8080/h2-console
- **Console H2 Estudantes**: http://localhost:8081/h2-console

## 🗄️ **Bancos de Dados**

### **Configuração H2**
- **Tipo**: Arquivo persistente
- **Localização**: `/app/data/` dentro dos containers
- **Volumes**: Dados persistidos em volumes Docker

### **Credenciais H2**
- **Usuário**: `sa`
- **Senha**: `password`
- **JDBC URL Disciplinas**: `jdbc:h2:file:/app/data/disciplinasdb`
- **JDBC URL Estudantes**: `jdbc:h2:file:/app/data/estudantesdb`

## 📊 **Volumes Docker**

```yaml
volumes:
  disciplinas-data:    # Dados do banco de disciplinas
  estudantes-data:     # Dados do banco de estudantes
```

## 🔧 **Comandos Úteis**

### **Ver Logs dos Serviços**
```bash
# Todos os serviços
docker-compose logs

# Serviço específico
docker-compose logs disciplinas-service
docker-compose logs estudantes-service
docker-compose logs nginx-proxy
```

### **Executar Comandos Dentro dos Containers**
```bash
# Acessar container de disciplinas
docker-compose exec disciplinas-service bash

# Acessar container de estudantes
docker-compose exec estudantes-service bash
```

### **Verificar Status dos Serviços**
```bash
docker-compose ps
```

### **Reconstruir um Serviço Específico**
```bash
docker-compose up --build disciplinas-service
```

## 🧪 **Testando os Serviços**

### **1. Verificar Saúde dos Serviços**
```bash
# Disciplinas
curl http://localhost:8080/api/disciplinas/count

# Estudantes
curl http://localhost:8081/api/estudantes/count
```

### **2. Testar APIs**
```bash
# Listar disciplinas
curl http://localhost:8080/api/disciplinas

# Listar estudantes
curl http://localhost:8081/api/estudantes

# Listar matrículas
curl http://localhost:8081/api/matriculas

# Consultar disciplinas via estudantes
curl http://localhost:8081/api/estudantes/disciplinas
```

### **3. Acessar Consoles H2**
- **Disciplinas**: http://localhost:8080/h2-console
- **Estudantes**: http://localhost:8081/h2-console

## 🔍 **Monitoramento e Debug**

### **Health Checks**
Os serviços possuem health checks configurados:
- **Disciplinas**: Verifica `/api/disciplinas/count`
- **Estudantes**: Verifica `/api/estudantes/count`

### **Logs em Tempo Real**
```bash
docker-compose logs -f
```

### **Verificar Recursos**
```bash
docker stats
```

## 🛠️ **Desenvolvimento**

### **Modo Desenvolvimento**
Para desenvolvimento local sem Docker:
```bash
# Terminal 1 - Disciplinas
cd disciplinas
mvn spring-boot:run

# Terminal 2 - Estudantes
cd estudantes
mvn spring-boot:run
```

### **Rebuild Após Mudanças**
```bash
# Rebuild completo
docker-compose down
docker-compose up --build

# Rebuild específico
docker-compose build disciplinas-service
docker-compose up disciplinas-service
```

## 📁 **Estrutura de Arquivos**

```
exercicioArqui/
├── docker-compose.yml
├── nginx.conf
├── DOCKER_SETUP.md
├── disciplinas/
│   ├── Dockerfile
│   ├── .dockerignore
│   └── src/main/resources/
│       ├── application.properties
│       ├── application-docker.properties
│       └── data.sql
└── estudantes/
    ├── Dockerfile
    ├── .dockerignore
    └── src/main/resources/
        ├── application.properties
        ├── application-docker.properties
        └── data.sql
```

## ⚠️ **Troubleshooting**

### **Problema: Porta já em uso**
```bash
# Verificar processos usando as portas
netstat -tulpn | grep :80
netstat -tulpn | grep :8080
netstat -tulpn | grep :8081

# Parar serviços conflitantes
docker-compose down
```

### **Problema: Containers não iniciam**
```bash
# Verificar logs
docker-compose logs

# Verificar se as imagens foram construídas
docker images

# Rebuild forçado
docker-compose build --no-cache
```

### **Problema: Dados não persistem**
```bash
# Verificar volumes
docker volume ls

# Remover volumes e recriar
docker-compose down -v
docker-compose up --build
```

## 🎯 **Próximos Passos**

1. **Produção**: Configurar variáveis de ambiente
2. **Monitoramento**: Adicionar Prometheus/Grafana
3. **Logs**: Configurar ELK Stack
4. **Segurança**: Adicionar autenticação/autorização
5. **CI/CD**: Configurar pipeline de deploy

Os serviços estão prontos para execução em Docker! 🎉
