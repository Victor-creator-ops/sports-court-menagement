#!/bin/bash

echo "=================================================="
echo "  SISTEMA DE GESTÃO DE LOCAÇÃO DE QUADRAS"
echo "=================================================="
echo ""

# Criar diretório de build se não existir
mkdir -p build

echo "🔨 Compilando classes Java..."
find src -name "*.java" > sources.txt

# Compilar com encoding UTF-8
javac -d build -encoding UTF-8 @sources.txt

if [ $? -eq 0 ]; then
    echo "✅ Compilação bem-sucedida!"
    echo ""
    echo "🚀 Iniciando aplicação..."
    echo "=================================================="
    java -cp build main.java.com.complexoesportivo.MainApplication
else
    echo "❌ Falha na compilação! Verifique os erros acima."
    exit 1
fi

# Limpeza
rm -f sources.txt