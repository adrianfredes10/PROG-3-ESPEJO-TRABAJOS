#!/bin/bash

echo "Compilando proyecto JPA con Maven..."
mvn clean compile

if [ $? -eq 0 ]; then
    echo ""
    echo "Compilacion exitosa!"
    echo ""
    echo "Ejecutando programa..."
    mvn exec:java -Dexec.mainClass="Main"
else
    echo ""
    echo "Error en la compilacion. Verifica que Maven este instalado y configurado correctamente."
fi

