# 🔄 Serviços 100% Independentes

Este documento explica como os serviços foram configurados para serem **completamente independentes** e **separados**.

## 🎯 **Princípio da Independência**

Cada serviço pode ser:
- ✅ **Executado isoladamente**
- ✅ **Desenvolvido separadamente**
- ✅ **Deployado independentemente**
- ✅ **Escalado individualmente**
- ✅ **Testado de forma isolada**

## 🏗️ **Arquitetura Atual**

```
┌─────────────────────────────────────┐
│           Disciplinas Service       │
│         (Porta 8080)                │
│                                     │
│  • Banco H2 próprio                 │
│  • API REST completa                │
│  • Health checks                    │
│  • Volume persistente               │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│           Estudantes Service        │
│         (Porta 8081)                │
│                                     │
│  • Banco H2 próprio                 │
│  • API REST completa                │
│  • Health checks                    │
│  • Volume persistente               │
│  • Comunicação opcional com         │
│    Disciplinas (via REST)           │
└─────────────────────────────────────┘
```

## 🚀 **Execução Independente**

### **Executar Apenas Disciplinas**
```bash
# Via Docker Compose
docker-compose up disciplinas-service

# Via Docker direto
cd disciplinas
docker build -t disciplinas-service .
docker run -p 8080:8080 -v disciplinas-data:/app/data disciplinas-service
```

### **Executar Apenas Estudantes**
```bash
# Via Docker Compose
docker-compose up estudantes-service

# Via Docker direto
cd estudantes
docker build -t estudantes-service .
docker run -p 8081:8081 -v estudantes-data:/app/data estudantes-service
```

### **Executar Ambos (Independentes)**
```bash
# Ambos executam em paralelo, sem dependências
docker-compose up
```

## 🔧 **Configurações de Independência**

### **Docker Compose**
```yaml
services:
  disciplinas-service:
    # Sem depends_on
    # Sem networks compartilhadas
    # Volume próprio
    # Porta própria
    
  estudantes-service:
    # Sem depends_on
    # Sem networks compartilhadas
    # Volume próprio
    # Porta própria
```

### **Comunicação entre Serviços**
- **Disciplinas**: Não depende de nenhum outro serviço
- **Estudantes**: Pode comunicar com Disciplinas via REST (opcional)
- **URL de Comunicação**: `http://localhost:8080` (configurável)

## 🗄️ **Bancos de Dados Separados**

### **Disciplinas**
- **Banco**: `disciplinasdb`
- **Volume**: `disciplinas-data`
- **Localização**: `/app/data/disciplinasdb`
- **Console**: http://localhost:8080/h2-console

### **Estudantes**
- **Banco**: `estudantesdb`
- **Volume**: `estudantes-data`
- **Localização**: `/app/data/estudantesdb`
- **Console**: http://localhost:8081/h2-console

## 🧪 **Testes Independentes**

### **Testar Apenas Disciplinas**
```bash
# Verificar se está rodando
curl http://localhost:8080/api/disciplinas/count

# Testar APIs
curl http://localhost:8080/api/disciplinas
curl http://localhost:8080/api/disciplinas/1
```

### **Testar Apenas Estudantes**
```bash
# Verificar se está rodando
curl http://localhost:8081/api/estudantes/count

# Testar APIs
curl http://localhost:8081/api/estudantes
curl http://localhost:8081/api/matriculas
```

### **Testar Comunicação entre Serviços**
```bash
# Estudantes consultando Disciplinas
curl http://localhost:8081/api/estudantes/disciplinas
```

## 🔄 **Ciclo de Desenvolvimento Independente**

### **Desenvolvimento de Disciplinas**
```bash
# 1. Parar apenas estudantes
docker-compose stop estudantes-service

# 2. Desenvolver disciplinas
cd disciplinas
# Fazer mudanças no código

# 3. Rebuild apenas disciplinas
docker-compose build disciplinas-service
docker-compose up disciplinas-service

# 4. Testar
curl http://localhost:8080/api/disciplinas
```

### **Desenvolvimento de Estudantes**
```bash
# 1. Parar apenas disciplinas
docker-compose stop disciplinas-service

# 2. Desenvolver estudantes
cd estudantes
# Fazer mudanças no código

# 3. Rebuild apenas estudantes
docker-compose build estudantes-service
docker-compose up estudantes-service

# 4. Testar
curl http://localhost:8081/api/estudantes
```

## 📊 **Monitoramento Independente**

### **Logs Separados**
```bash
# Logs apenas de disciplinas
docker-compose logs disciplinas-service

# Logs apenas de estudantes
docker-compose logs estudantes-service

# Logs de ambos
docker-compose logs
```

### **Status Individual**
```bash
# Status de disciplinas
docker-compose ps disciplinas-service

# Status de estudantes
docker-compose ps estudantes-service
```

### **Health Checks Independentes**
- **Disciplinas**: `GET /api/disciplinas/count`
- **Estudantes**: `GET /api/estudantes/count`

## 🚀 **Deploy Independente**

### **Deploy de Disciplinas**
```bash
# Build da imagem
docker build -t disciplinas-service:latest ./disciplinas

# Deploy
docker run -d -p 8080:8080 --name disciplinas disciplinas-service:latest
```

### **Deploy de Estudantes**
```bash
# Build da imagem
docker build -t estudantes-service:latest ./estudantes

# Deploy
docker run -d -p 8081:8081 --name estudantes estudantes-service:latest
```

## 🔧 **Configurações de Ambiente**

### **Variáveis de Ambiente**
```bash
# Disciplinas
SPRING_PROFILES_ACTIVE=docker

# Estudantes
SPRING_PROFILES_ACTIVE=docker
DISCIPLINAS_SERVICE_URL=http://localhost:8080
```

### **Portas**
- **Disciplinas**: 8080
- **Estudantes**: 8081
- **Sem conflitos de porta**

## 🎯 **Vantagens da Independência**

### **Desenvolvimento**
- ✅ **Equipes separadas** podem trabalhar independentemente
- ✅ **Testes isolados** para cada serviço
- ✅ **Deploy independente** sem afetar outros serviços

### **Operação**
- ✅ **Escalabilidade individual** de cada serviço
- ✅ **Manutenção isolada** sem downtime geral
- ✅ **Monitoramento específico** por serviço

### **Resiliência**
- ✅ **Falha isolada** - um serviço pode falhar sem afetar outros
- ✅ **Recovery independente** de cada serviço
- ✅ **Rollback individual** de mudanças

## 🛠️ **Comandos Úteis**

### **Gerenciar Serviços Individualmente**
```bash
# Iniciar apenas disciplinas
docker-compose up disciplinas-service

# Parar apenas estudantes
docker-compose stop estudantes-service

# Rebuild apenas disciplinas
docker-compose build disciplinas-service

# Logs apenas de estudantes
docker-compose logs -f estudantes-service
```

### **Verificar Independência**
```bash
# Verificar se disciplinas funciona sozinho
docker-compose up disciplinas-service
curl http://localhost:8080/api/disciplinas/count

# Verificar se estudantes funciona sozinho
docker-compose up estudantes-service
curl http://localhost:8081/api/estudantes/count
```

## 🎉 **Resultado**

Agora você tem **dois microservices completamente independentes** que podem ser:
- Desenvolvidos separadamente
- Testados isoladamente
- Deployados independentemente
- Escalados individualmente
- Monitorados separadamente

**Cada serviço é uma aplicação completa e funcional por si só!** 🚀
