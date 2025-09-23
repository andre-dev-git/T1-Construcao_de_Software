#!/bin/bash

# Script para gerenciar os containers Docker dos microservices

case "$1" in
    "start")
        echo "🚀 Iniciando microservices..."
        docker-compose up -d --build
        echo "✅ Serviços iniciados!"
        echo "🌐 Acesse: http://localhost:8080 e http://localhost:8081"
        ;;
    "start-nocache")
        echo "🚀 Iniciando microservices sem cache..."
        docker-compose build --no-cache
        docker-compose up -d
        echo "✅ Serviços iniciados sem cache!"
        echo "🌐 Acesse: http://localhost:8080 e http://localhost:8081"
        ;;
    "stop")
        echo "🛑 Parando microservices..."
        docker-compose down
        echo "✅ Serviços parados!"
        ;;
    "restart")
        echo "🔄 Reiniciando microservices..."
        docker-compose down
        docker-compose up -d --build
        echo "✅ Serviços reiniciados!"
        ;;
    "logs")
        echo "📋 Exibindo logs dos serviços..."
        docker-compose logs -f
        ;;
    "status")
        echo "📊 Status dos containers:"
        docker-compose ps
        ;;
    "clean")
        echo "🧹 Limpando containers e volumes..."
        docker-compose down -v
        docker system prune -f
        echo "✅ Limpeza concluída!"
        ;;
    "test")
        echo "🧪 Testando APIs..."
        echo "Testando serviço de disciplinas..."
        curl -s http://localhost:8080/api/disciplinas/count
        echo ""
        echo "Testando serviço de estudantes..."
        curl -s http://localhost:8081/api/estudantes/count
        echo ""
        ;;
    "h2")
        echo "🗄️ Acessando consoles H2..."
        echo "Disciplinas: http://localhost:8080/h2-console"
        echo "Estudantes: http://localhost:8081/h2-console"
        ;;
    *)
        echo "🐳 Gerenciador de Microservices Docker"
        echo ""
        echo "Uso: $0 {start|start-nocache|stop|restart|logs|status|clean|test|h2}"
        echo ""
        echo "Comandos:"
        echo "  start        - Inicia todos os serviços"
        echo "  start-nocache- Inicia sem usar cache"
        echo "  stop         - Para todos os serviços"
        echo "  restart      - Reinicia todos os serviços"
        echo "  logs         - Exibe logs em tempo real"
        echo "  status       - Mostra status dos containers"
        echo "  clean        - Remove containers e volumes"
        echo "  test         - Testa as APIs"
        echo "  h2           - Mostra URLs dos consoles H2"
        echo ""
        ;;
esac
