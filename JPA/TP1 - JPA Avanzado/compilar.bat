@echo off
echo Compilando proyecto JPA con Maven...
call mvn clean compile
if %errorlevel% equ 0 (
    echo.
    echo Compilacion exitosa!
    echo.
    echo Ejecutando programa...
    call mvn exec:java -Dexec.mainClass="Main"
) else (
    echo.
    echo Error en la compilacion. Verifica que Maven este instalado y configurado correctamente.
    pause
)

