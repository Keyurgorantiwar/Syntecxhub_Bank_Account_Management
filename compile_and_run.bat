@echo off
echo ===================================================
echo   Compiling Bank Account Management System...
echo ===================================================
if not exist bin mkdir bin
javac -d bin src/com/bank/*.java
if %errorlevel% neq 0 (
    echo [Error] Compilation failed!
    pause
    exit /b %errorlevel%
)
echo [Success] Compilation completed.
echo Launching Bank Account Management System...
echo ===================================================
java -cp bin com.bank.Main
pause
