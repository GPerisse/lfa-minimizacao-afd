@echo off
cd /d "%~dp0"

rem Cria a pasta de saida e compila sozinho na primeira vez.
if not exist out mkdir out
if not exist out\Minimiza.class call :compilar

:menu
cls
echo ================================================
echo   Minimizacao de AFD - demonstracao
echo ================================================
echo.
echo   1 - Compilar o projeto
echo   2 - Minimizar o exemplo da Aula 07 (passo a passo)
echo   3 - Minimizar um AFD com inalcancaveis e funcao parcial
echo   4 - Bateria de testes (10 casos)
echo   5 - Teste com 500 AFDs aleatorios
echo   6 - Teste de entradas invalidas
echo   7 - Minimizar outro XML (digitar o caminho)
echo   0 - Sair
echo.
set "opcao="
set /p "opcao=Escolha uma opcao: "
if "%opcao%"=="1" call :compilar
if "%opcao%"=="2" call :minimiza test/minimizacao/aula07.XML saida_aula07
if "%opcao%"=="3" call :minimiza test/minimizacao/inalcancaveis.XML saida_inalcancaveis
if "%opcao%"=="4" call :executar TesteBateria
if "%opcao%"=="5" call :executar TesteAleatorio
if "%opcao%"=="6" call :executar TesteEntradasInvalidas
if "%opcao%"=="7" call :outro
if "%opcao%"=="0" exit /b
goto menu

:compilar
echo.
echo Compilando...
javac -nowarn -encoding ISO-8859-1 -d out src\afds\*.java test\*.java
if errorlevel 1 (
    echo.
    echo ERRO NA COMPILACAO. Veja as mensagens acima.
) else (
    echo Compilado com sucesso.
)
echo.
pause
exit /b

:minimiza
echo.
java -cp out Minimiza %1 %2 | more
echo.
pause
exit /b

:executar
echo.
java -cp out %1
echo.
pause
exit /b

:outro
set "arquivo="
set /p "arquivo=Caminho do XML (ex: test/minimizacao/vazia.XML): "
call :minimiza "%arquivo%" saida_outro
exit /b